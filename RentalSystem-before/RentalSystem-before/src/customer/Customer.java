package customer;

import address.Address;

// SMELL: Data Class - field publik semua, behavior minim.
public class Customer {
    public String firstName;
    public String lastName;
    public String email;              // SMELL: Primitive Obsession (harusnya value object Email)
    public String phone;              // SMELL: Primitive Obsession (harusnya value object Phone)
    public String memberStatus;       // SMELL: Primitive Obsession (harusnya enum MemberStatus)
    public String registrationDate;   // SMELL: Primitive Obsession (harusnya LocalDate)
    public int totalRentalCount;
    public Address address;

    public Customer(String firstName, String lastName, String email, String phone, String memberStatus, Address address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.memberStatus = memberStatus;
        this.address = address;
        this.registrationDate = "2024-01-01";
        this.totalRentalCount = 0;
    }

    // SMELL: Dead Code - constructor overload ini tidak pernah dipanggil.
    public Customer(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.memberStatus = "REGULAR";
        this.registrationDate = "2024-01-01";
        this.totalRentalCount = 0;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    // SMELL: Dead Code - method legacy, tidak ada yang panggil.
    public String oldFormatName() {
        return lastName.toUpperCase() + ", " + firstName;
    }

    // SMELL: Dead Code - method legacy, tidak ada yang panggil.
    public String oldGetGreeting() {
        return "Halo, " + firstName + "!";
    }

    // SMELL: Dead Code - method legacy, tidak ada yang panggil.
    public String legacyEmailValidator() {
        if (email == null) return "INVALID";
        if (!email.contains("@")) return "INVALID";
        return "OK";
    }
}
