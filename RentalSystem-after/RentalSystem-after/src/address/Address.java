package address;

// REFACTORED:
//  - Encapsulate Field: field jadi private + getter
//  - Move Method: behavior pemformatan & normalisasi address dipindah ke sini (sebelumnya RentalManager yang ngerjain - Inappropriate Intimacy)
//  - Address bukan lagi Data Class karena sekarang punya behavior sendiri
public class Address {
    private final String street;
    private String city;
    private String province;
    private final String zipCode;
    private final String country;
    private final String additionalInfo;

    public Address(String street, String city, String province, String zipCode, String country) {
        this(street, city, province, zipCode, country, "");
    }

    public Address(String street, String city, String province, String zipCode, String country, String additionalInfo) {
        this.street = street;
        this.city = city;
        this.province = province;
        this.zipCode = zipCode;
        this.country = country;
        this.additionalInfo = additionalInfo;
    }

    public String getCity() {
        return city;
    }

    public String getProvince() {
        return province;
    }

    // Formatting pindah ke sini (sebelumnya kepo dari luar)
    public String formatShippingLabel() {
        return street + ", " + city + ", " + province + " " + zipCode + ", " + country;
    }

    // Normalisasi state dilakukan oleh Address sendiri, bukan oleh class luar
    public void normalize() {
        this.city = city.toUpperCase();
        this.province = province.toUpperCase();
    }
}
