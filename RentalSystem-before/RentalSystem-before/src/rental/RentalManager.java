package rental;

import java.util.ArrayList;
import java.util.List;

import customer.Customer;

public class RentalManager {

    // SMELL: Dead Code - field-field berikut tidak pernah dibaca/ditulis.
    private List<String> items = new ArrayList<>();
    private int oldCounter = 0;
    private String lastSessionId = "";
    private double lastTransactionAmount = 0.0;

    // SMELL: Long Parameter List (10 parameter)
    // SMELL: Primitive Obsession (semua String, harusnya object Customer + Address)
    public void addNewCustomer(String firstName, String lastName, String email, String phone, String memberStatus, String street, String city, String province, String zipCode, String country) {
        System.out.println("Customer " + firstName + " " + lastName + " added.");
        System.out.println("Status: " + memberStatus);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Alamat: " + street + ", " + city + ", " + province + " " + zipCode + ", " + country);
    }

    // SMELL: Long Parameter List (8 parameter)
    // SMELL: Primitive Obsession (itemType & memberStatus String)
    // SMELL: Long Method (banyak tanggung jawab dalam 1 method)
    public void processRental(String customerName, String itemName, String itemType, int duration, double pricePerDay, String memberStatus, boolean isLate, int lateDays) {
        if (customerName == null || itemName == null) {
            System.out.println("Invalid Data");
            return;
        }

        double total = duration * pricePerDay;

        // SMELL: Switch Statement (member status pakai string)
        switch (memberStatus.toLowerCase()) {
            case "regular":
                break;
            case "silver":
                total = total - (total * 0.05);
                break;
            case "gold":
                total = total - (total * 0.10);
                break;
            case "platinum":
                total = total - (total * 0.15);
                break;
            default:
                break;
        }

        // SMELL: Duplicate Code - rumus denda telat sama dengan 4 method lain
        double penalty = 0;
        if (isLate) {
            penalty = lateDays * (pricePerDay * 0.5);
        }

        double finalPrice = total + penalty;

        System.out.println("=== RENTAL RECEIPT ===");
        System.out.println("Customer: " + customerName);
        System.out.println("Item: " + itemName + " (" + itemType + ")");
        System.out.println("Duration: " + duration + " hari");
        System.out.println("Member: " + memberStatus);
        System.out.println("Penalty: " + penalty);
        System.out.println("Total: " + finalPrice);
        System.out.println("======================");
    }

    // SMELL: Long Parameter List (8 parameter)
    // SMELL: Primitive Obsession (memberStatus & condition String)
    public void processReturn(String customerName, String itemName, String itemType, int actualDuration, int plannedDuration, double pricePerDay, String memberStatus, String condition) {
        if (customerName == null || itemName == null) {
            System.out.println("Invalid Data");
            return;
        }

        int lateDays = actualDuration - plannedDuration;
        if (lateDays < 0) lateDays = 0;

        // SMELL: Duplicate Code - rumus denda telat (sama dengan processRental dll)
        double penalty = 0;
        if (lateDays > 0) {
            penalty = lateDays * (pricePerDay * 0.5);
        }

        // SMELL: Switch Statement (kondisi barang pakai string)
        double conditionFee = 0;
        switch (condition.toLowerCase()) {
            case "good":
                conditionFee = 0;
                break;
            case "minor_damage":
                conditionFee = pricePerDay * 2;
                break;
            case "major_damage":
                conditionFee = pricePerDay * 5;
                break;
            case "lost":
                conditionFee = pricePerDay * 30;
                break;
            default:
                conditionFee = 0;
                break;
        }

        double totalCharge = penalty + conditionFee;

        System.out.println("=== RETURN RECEIPT ===");
        System.out.println("Customer: " + customerName);
        System.out.println("Item: " + itemName + " (" + itemType + ")");
        System.out.println("Planned duration: " + plannedDuration);
        System.out.println("Actual duration: " + actualDuration);
        System.out.println("Late days: " + lateDays);
        System.out.println("Penalty: " + penalty);
        System.out.println("Condition (" + condition + ") fee: " + conditionFee);
        System.out.println("Member: " + memberStatus);
        System.out.println("Total charge: " + totalCharge);
        System.out.println("======================");
    }

    // SMELL: Duplicate Code - rumus identik dengan 4 method lain
    public double calculateOnlyLateFee(int days, double price) {
        return days * (price * 0.5);
    }

    // SMELL: Duplicate Code - sama persis dengan calculateOnlyLateFee, copy-paste
    public double calculateLateFeeForReport(int lateDays, double pricePerDay) {
        return lateDays * (pricePerDay * 0.5);
    }

    // SMELL: Duplicate Code - lagi-lagi rumus yang sama, beda nama doang
    public double calculateRefundDeduction(int lateDays, double pricePerDay) {
        return lateDays * (pricePerDay * 0.5);
    }

    // SMELL: Switch Statement (kategori pakai string, melanggar Open/Closed)
    // SMELL: Primitive Obsession (kategori barang harusnya enum)
    public double calculatePriceByCategory(String type, double basePrice, int days) {
        double finalPrice = 0;
        switch (type.toLowerCase()) {
            case "electronics":
                finalPrice = (basePrice * days) + 20000;
                break;
            case "book":
                finalPrice = (basePrice * days) * 0.8;
                break;
            case "game":
                finalPrice = (basePrice * days) + (days * 5000);
                break;
            case "movie":
                finalPrice = (basePrice * days) * 0.9;
                break;
            default:
                finalPrice = basePrice * days;
                break;
        }
        return finalPrice;
    }

    // SMELL: Feature Envy - method ini "iri" sama data Customer, lebih cocok jadi method Customer
    public String formatCustomerLabel(Customer c) {
        String label = c.firstName + " " + c.lastName;
        label = label + " <" + c.email + ">";
        label = label + " - " + c.phone;
        label = label + " [" + c.memberStatus + "]";

        if (c.email.endsWith("@binus.ac.id")) {
            label = label + " *STUDENT*";
        }
        if (c.memberStatus.equalsIgnoreCase("GOLD")
                || c.memberStatus.equalsIgnoreCase("PLATINUM")) {
            label = label + " *VIP*";
        }
        return label;
    }

    // SMELL: Feature Envy - mayoritas data dari Customer, logic loyalty pun milik Customer
    public String generateCustomerSummary(Customer c) {
        String summary = "";
        summary += "Nama lengkap : " + c.firstName + " " + c.lastName + "\n";
        summary += "Kontak       : " + c.email + " / " + c.phone + "\n";
        summary += "Status       : " + c.memberStatus + "\n";
        summary += "Registered   : " + c.registrationDate + "\n";
        summary += "Total rental : " + c.totalRentalCount + "\n";

        boolean loyaltyEligible = false;
        if (c.totalRentalCount > 10 && c.memberStatus.equalsIgnoreCase("GOLD")) {
            loyaltyEligible = true;
        }
        if (c.memberStatus.equalsIgnoreCase("PLATINUM")) {
            loyaltyEligible = true;
        }
        if (c.email.endsWith("@binus.ac.id") && c.totalRentalCount > 3) {
            loyaltyEligible = true;
        }

        summary += "Loyalty disc : " + loyaltyEligible + "\n";
        return summary;
    }

    // SMELL: Inappropriate Intimacy - akses langsung c.address.* dan modifikasi state internal Address
    public void printDetailedCustomerAddress(Customer c) {
        System.out.println("Shipping to: " + c.address.street + ", " + c.address.city + ", " + c.address.province + " " + c.address.zipCode + ", " + c.address.country);
        c.address.city = c.address.city.toUpperCase();
        c.address.province = c.address.province.toUpperCase();
    }

    // SMELL: Inappropriate Intimacy - menulis langsung field internal Address & Customer dari luar
    // SMELL: Long Parameter List (7 parameter)
    public void updateCustomerContact(Customer c, String newStreet, String newCity, String newProvince, String newZip, String newEmail, String newPhone) {
        c.address.street = newStreet;
        c.address.city = newCity;
        c.address.province = newProvince;
        c.address.zipCode = newZip;
        c.email = newEmail;
        c.phone = newPhone;
        System.out.println("Kontak " + c.firstName + " " + c.lastName + " sudah diupdate.");
        System.out.println("Alamat baru: " + c.address.street + ", " + c.address.city + ", " + c.address.province + " " + c.address.zipCode);
    }

    // SMELL: Dead Code - method ini tidak pernah dipanggil.
    @SuppressWarnings("unused")
    private double oldCalculateDiscount(double price) {
        return price * 0.95;
    }

    // SMELL: Dead Code - method ini tidak pernah dipanggil.
    @SuppressWarnings("unused")
    private String oldGetRentalSummary(String customer, int days) {
        return "Rental summary for " + customer + " (" + days + " days)";
    }

    // SMELL: Dead Code - method ini tidak pernah dipanggil.
    @SuppressWarnings("unused")
    private void resetCounter() {
        oldCounter = 0;
    }
}
