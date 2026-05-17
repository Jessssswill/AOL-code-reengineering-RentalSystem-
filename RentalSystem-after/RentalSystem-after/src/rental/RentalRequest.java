package rental;

import customer.Customer;

// REFACTORED:
//  - Introduce Parameter Object: parameter processRental(8 param) dibungkus jadi 1 object yang merepresentasikan "1 transaksi rental"
public class RentalRequest {
    private final Customer customer;
    private final String itemName;
    private final ItemCategory itemCategory;
    private final int duration;
    private final double pricePerDay;
    private final int lateDays;

    public RentalRequest(Customer customer, String itemName, ItemCategory itemCategory, int duration, double pricePerDay, int lateDays) {
        this.customer = customer;
        this.itemName = itemName;
        this.itemCategory = itemCategory;
        this.duration = duration;
        this.pricePerDay = pricePerDay;
        this.lateDays = lateDays;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getItemName() {
        return itemName;
    }

    public ItemCategory getItemCategory() {
        return itemCategory;
    }

    public int getDuration() {
        return duration;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public int getLateDays() {
        return lateDays;
    }

    public boolean isLate() {
        return lateDays > 0;
    }
}
