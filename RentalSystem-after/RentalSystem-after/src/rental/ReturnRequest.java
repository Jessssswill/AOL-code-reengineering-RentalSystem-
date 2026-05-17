package rental;

import customer.Customer;

// REFACTORED:
//  - Introduce Parameter Object: parameter processReturn(8 param) dibungkus jadi 1 object yang merepresentasikan "1 transaksi return"
public class ReturnRequest {
    private final Customer customer;
    private final String itemName;
    private final ItemCategory itemCategory;
    private final int actualDuration;
    private final int plannedDuration;
    private final double pricePerDay;
    private final ItemCondition condition;

    public ReturnRequest(Customer customer, String itemName, ItemCategory itemCategory, int actualDuration, int plannedDuration, double pricePerDay, ItemCondition condition) {
        this.customer = customer;
        this.itemName = itemName;
        this.itemCategory = itemCategory;
        this.actualDuration = actualDuration;
        this.plannedDuration = plannedDuration;
        this.pricePerDay = pricePerDay;
        this.condition = condition;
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

    public int getActualDuration() {
        return actualDuration;
    }

    public int getPlannedDuration() {
        return plannedDuration;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public ItemCondition getCondition() {
        return condition;
    }

    public int getLateDays() {
        int diff = actualDuration - plannedDuration;
        return Math.max(0, diff);
    }
}
