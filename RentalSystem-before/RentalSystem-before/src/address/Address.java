package address;

// SMELL: Data Class - hanya kumpulan field publik tanpa behavior.
public class Address {
    public String street;
    public String city;
    public String province;
    public String zipCode;
    public String country;
    public String additionalInfo;

    public Address(String street, String city, String province, String zipCode, String country) {
        this.street = street;
        this.city = city;
        this.province = province;
        this.zipCode = zipCode;
        this.country = country;
        this.additionalInfo = "";
    }

    // SMELL: Dead Code - constructor overload ini tidak pernah dipanggil.
    public Address(String street, String city, String province, String zipCode, String country, String additionalInfo) {
        this.street = street;
        this.city = city;
        this.province = province;
        this.zipCode = zipCode;
        this.country = country;
        this.additionalInfo = additionalInfo;
    }
}
