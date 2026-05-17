package main;

import address.Address;
import customer.Customer;
import rental.RentalManager;

public class Main {
    public static void main(String[] args) {
        RentalManager manager = new RentalManager();

        System.out.println("=========================================");
        System.out.println("  RENTAL SYSTEM - VERSI SEBELUM REFACTOR ");
        System.out.println("=========================================\n");

        manager.addNewCustomer("March", "Suryadi", "march@binus.ac.id", "081234567", "GOLD", "Jl. Kebon Jeruk", "Jakarta", "DKI Jakarta", "11480", "Indonesia");

        System.out.println();

        manager.processRental("March Suryadi", "PlayStation 5", "game", 3, 50000.0, "GOLD", true, 2);

        System.out.println();

        manager.processReturn("March Suryadi", "PlayStation 5", "game", 5, 3, 50000.0, "GOLD", "minor_damage");

        System.out.println();

        double dendaSaja = manager.calculateOnlyLateFee(2, 50000.0);
        System.out.println("Denda (versi 1)         : " + dendaSaja);

        double dendaReport = manager.calculateLateFeeForReport(2, 50000.0);
        System.out.println("Denda (versi 2 report)  : " + dendaReport);

        double dendaRefund = manager.calculateRefundDeduction(2, 50000.0);
        System.out.println("Denda (versi 3 refund)  : " + dendaRefund);

        double hargaKategori = manager.calculatePriceByCategory("electronics", 100000.0, 5);
        System.out.println("Harga electronics 5 hari: " + hargaKategori);

        System.out.println();

        Address addr = new Address("Jl. Sudirman", "Jakarta", "DKI Jakarta", "10220", "Indonesia");
        Customer cust = new Customer("Budi", "Santoso", "budi@binus.ac.id", "08111222333", "GOLD", addr);
        cust.totalRentalCount = 12;

        String label = manager.formatCustomerLabel(cust);
        System.out.println("Label customer:");
        System.out.println("  " + label);

        System.out.println();
        System.out.println("Summary customer:");
        System.out.print(manager.generateCustomerSummary(cust));

        System.out.println();
        manager.printDetailedCustomerAddress(cust);

        System.out.println();
        manager.updateCustomerContact(cust,"Jl. Gatot Subroto", "Tangerang", "Banten", "15810", "budi.santoso@gmail.com", "081298765432");
    }
}
