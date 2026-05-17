package rental;

import customer.Customer;

// REFACTORED:
//  - Extract Method: rumus denda telat yang muncul 5x sekarang ada di satu method calculateLateFee()
//  - Move Method: formatCustomerLabel, generateCustomerSummary, printDetailedCustomerAddress, updateCustomerContact dipindah ke Customer/Address
//  - Introduce Parameter Object: processRental & processReturn sekarang terima RentalRequest / ReturnRequest
//  - Preserve Whole Object: addNewCustomer terima Customer langsung
//  - Replace Conditional with Polymorphism: switch statement dihapus, logic-nya pindah ke MemberStatus, ItemCategory, ItemCondition
//  - Remove Dead Code: semua field & method yang tidak terpakai dihapus
public class RentalManager {

    // Extract Method: rumus denda jadi 1 sumber kebenaran
    public double calculateLateFee(int lateDays, double pricePerDay) {
        return lateDays * (pricePerDay * 0.5);
    }

    // Preserve Whole Object: terima Customer langsung, bukan 10 String
    public void addNewCustomer(Customer customer) {
        System.out.println("Customer " + customer.getFullName() + " added.");
        System.out.println("Status : " + customer.getMemberStatus());
        System.out.println("Alamat : " + customer.getShippingLabel());
    }

    // Method sekarang fokus: orchestrate transaksi rental, bukan ngitung sendiri
    public void processRental(RentalRequest request) {
        if (request.getCustomer() == null || request.getItemName() == null) {
            System.out.println("Invalid Data");
            return;
        }

        double baseTotal = request.getDuration() * request.getPricePerDay();
        double discounted = request.getCustomer().getMemberStatus().applyDiscount(baseTotal);
        double penalty = request.isLate() ? calculateLateFee(request.getLateDays(), request.getPricePerDay()) : 0;
        double finalPrice = discounted + penalty;

        printRentalReceipt(request, penalty, finalPrice);
    }

    public void processReturn(ReturnRequest request) {
        if (request.getCustomer() == null || request.getItemName() == null) {
            System.out.println("Invalid Data");
            return;
        }

        int lateDays = request.getLateDays();
        double penalty = calculateLateFee(lateDays, request.getPricePerDay());
        double conditionFee = request.getCondition().calculateFee(request.getPricePerDay());
        double totalCharge = penalty + conditionFee;

        printReturnReceipt(request, lateDays, penalty, conditionFee, totalCharge);
    }

    public double calculatePriceByCategory(ItemCategory category, double basePrice, int days) {
        return category.calculatePrice(basePrice, days);
    }

    private void printRentalReceipt(RentalRequest r, double penalty, double finalPrice) {
        System.out.println("=== RENTAL RECEIPT ===");
        System.out.println("Customer: " + r.getCustomer().getFullName());
        System.out.println("Item    : " + r.getItemName() + " (" + r.getItemCategory() + ")");
        System.out.println("Duration: " + r.getDuration() + " hari");
        System.out.println("Member  : " + r.getCustomer().getMemberStatus());
        System.out.println("Penalty : " + penalty);
        System.out.println("Total   : " + finalPrice);
        System.out.println("======================");
    }

    private void printReturnReceipt(ReturnRequest r, int lateDays, double penalty, double conditionFee, double total) {
        System.out.println("=== RETURN RECEIPT ===");
        System.out.println("Customer        : " + r.getCustomer().getFullName());
        System.out.println("Item            : " + r.getItemName() + " (" + r.getItemCategory() + ")");
        System.out.println("Planned duration: " + r.getPlannedDuration());
        System.out.println("Actual duration : " + r.getActualDuration());
        System.out.println("Late days       : " + lateDays);
        System.out.println("Penalty         : " + penalty);
        System.out.println("Condition (" + r.getCondition() + ") fee: " + conditionFee);
        System.out.println("Member          : " + r.getCustomer().getMemberStatus());
        System.out.println("Total charge    : " + total);
        System.out.println("======================");
    }
}
