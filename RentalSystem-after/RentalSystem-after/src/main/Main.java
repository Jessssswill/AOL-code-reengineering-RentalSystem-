package main;

import java.time.LocalDate;

import address.Address;
import customer.Customer;
import customer.MemberStatus;
import rental.ItemCategory;
import rental.ItemCondition;
import rental.RentalManager;
import rental.RentalRequest;
import rental.ReturnRequest;

public class Main {
    public static void main(String[] args) {
        RentalManager manager = new RentalManager();

        System.out.println("=========================================");
        System.out.println("  RENTAL SYSTEM - VERSI SETELAH REFACTOR ");
        System.out.println("=========================================\n");

        // Bandingkan: dulu addNewCustomer butuh 10 parameter String
        Address marchAddr = new Address("Jl. Kebon Jeruk", "Jakarta", "DKI Jakarta", "11480", "Indonesia");
        Customer march = new Customer("March", "Suryadi", "march@binus.ac.id", "081234567", MemberStatus.GOLD, marchAddr, LocalDate.of(2024, 1, 1));
        manager.addNewCustomer(march);

        System.out.println();

        // Bandingkan: dulu processRental butuh 8 parameter; sekarang 1 object
        RentalRequest rental = new RentalRequest(march, "PlayStation 5", ItemCategory.GAME, 3, 50000.0, 2);
        manager.processRental(rental);

        System.out.println();

        ReturnRequest ret = new ReturnRequest(march, "PlayStation 5", ItemCategory.GAME, 5, 3, 50000.0, ItemCondition.MINOR_DAMAGE);
        manager.processReturn(ret);

        System.out.println();

        // Bandingkan: dulu ada 3 method duplikat (calculateOnlyLateFee, calculateLateFeeForReport, calculateRefundDeduction).
        // Sekarang cukup 1 method.
        System.out.println("Denda telat (2 hari, 50000/hari): " + manager.calculateLateFee(2, 50000.0));

        // Bandingkan: dulu switch statement; sekarang polymorphism via enum
        System.out.println("Harga electronics 5 hari: " + manager.calculatePriceByCategory(ItemCategory.ELECTRONICS, 100000.0, 5));

        System.out.println();

        // Bandingkan: dulu formatCustomerLabel & generateCustomerSummary
        // ada di RentalManager (Feature Envy). Sekarang method-nya dimiliki Customer sendiri.
        Address budiAddr = new Address("Jl. Sudirman", "Jakarta", "DKI Jakarta", "10220", "Indonesia");
        Customer budi = new Customer("Budi", "Santoso", "budi@binus.ac.id", "08111222333", MemberStatus.GOLD, budiAddr, LocalDate.of(2023, 6, 15));
        budi.setTotalRentalCount(12);

        System.out.println("Label customer:");
        System.out.println("  " + budi.formatLabel());

        System.out.println();
        System.out.println("Summary customer:");
        System.out.print(budi.getSummary());

        System.out.println();

        // Bandingkan: dulu printDetailedCustomerAddress akses c.address.*
        // langsung (Inappropriate Intimacy). Sekarang Customer & Address yang punya tanggung jawab itu.
        System.out.println("Shipping to: " + budi.getShippingLabel());
        budi.getAddress().normalize();
        System.out.println("Normalized : " + budi.getShippingLabel());

        System.out.println();

        // Bandingkan: dulu updateCustomerContact butuh 7 parameter dan
        // nulis langsung field internal. Sekarang Hide Delegate via method changeContact().
        Address newAddr = new Address("Jl. Gatot Subroto", "Tangerang", "Banten", "15810", "Indonesia");
        budi.changeContact("budi.santoso@gmail.com", "081298765432", newAddr);
        System.out.println("Kontak " + budi.getFullName() + " sudah diupdate.");
        System.out.println("Alamat baru: " + budi.getShippingLabel());
    }
}
