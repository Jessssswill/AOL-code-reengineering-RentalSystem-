package customer;

import java.time.LocalDate;

import address.Address;

// REFACTORED:
//  - Encapsulate Field: field private + getter
//  - Replace Type Code with Enum: memberStatus pakai MemberStatus enum
//  - Replace Primitive with Object: registrationDate pakai LocalDate
//  - Move Method: formatLabel & getSummary pindah ke sini (sebelumnya di RentalManager - Feature Envy)
//  - Remove Dead Code: constructor overload & method legacy dihapus
public class Customer {
    private static final String STUDENT_EMAIL_DOMAIN = "@binus.ac.id";
    private static final int LOYALTY_RENTAL_THRESHOLD = 10;
    private static final int STUDENT_LOYALTY_THRESHOLD = 3;

    private final String firstName;
    private final String lastName;
    private String email;
    private String phone;
    private MemberStatus memberStatus;
    private final LocalDate registrationDate;
    private int totalRentalCount;
    private Address address;

    public Customer(String firstName, String lastName, String email, String phone, MemberStatus memberStatus, Address address, LocalDate registrationDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.memberStatus = memberStatus;
        this.address = address;
        this.registrationDate = registrationDate;
        this.totalRentalCount = 0;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public MemberStatus getMemberStatus() {
        return memberStatus;
    }

    public Address getAddress() {
        return address;
    }

    public void setTotalRentalCount(int count) {
        this.totalRentalCount = count;
    }

    // Move Method: dulu di RentalManager (Feature Envy)
    public String formatLabel() {
        String label = getFullName() + " <" + email + "> - " + phone + " [" + memberStatus + "]";
        if (isStudent()) {
            label += " *STUDENT*";
        }
        if (memberStatus.isVip()) {
            label += " *VIP*";
        }
        return label;
    }

    // Move Method: dulu di RentalManager (Feature Envy)
    public String getSummary() {
        return "Nama lengkap : " + getFullName() + "\n"
             + "Kontak       : " + email + " / " + phone + "\n"
             + "Status       : " + memberStatus + "\n"
             + "Registered   : " + registrationDate + "\n"
             + "Total rental : " + totalRentalCount + "\n"
             + "Loyalty disc : " + isLoyaltyEligible() + "\n";
    }

    private boolean isStudent() {
        return email != null && email.endsWith(STUDENT_EMAIL_DOMAIN);
    }

    public boolean isLoyaltyEligible() {
        if (memberStatus == MemberStatus.PLATINUM) {
            return true;
        }
        if (memberStatus == MemberStatus.GOLD && totalRentalCount > LOYALTY_RENTAL_THRESHOLD) {
            return true;
        }
        if (isStudent() && totalRentalCount > STUDENT_LOYALTY_THRESHOLD) {
            return true;
        }
        return false;
    }

    // Hide Delegate: client cukup panggil customer.changeContact(...)
    // tanpa perlu tahu struktur internal Address
    public void changeContact(String email, String phone, Address newAddress) {
        this.email = email;
        this.phone = phone;
        this.address = newAddress;
    }

    public String getShippingLabel() {
        return address.formatShippingLabel();
    }
}
