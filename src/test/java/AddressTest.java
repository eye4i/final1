import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.nwo.Address;
import org.nwo.Gender;
import org.nwo.Province;

/**
 * An AddressTest class that tests the Address class and both enums
 * @author Ahmed El Mekkaoui
 */
public class AddressTest {

    // Test 1: isPostalCodeValid

    @Test
    void testIsPostalCodeValid_ValidCodes() {
        Assertions.assertTrue(Address.isPostalCodeValid("A1B2C3"));
        Assertions.assertTrue(Address.isPostalCodeValid("a1b2c3"));
    }

    @Test
    void testIsPostalCodeValid_TooShort() {
        Assertions.assertFalse(Address.isPostalCodeValid("A1B2C"));
        Assertions.assertFalse(Address.isPostalCodeValid(""));
    }

    @Test
    void testIsPostalCodeValid_TooLong() {
        Assertions.assertFalse(Address.isPostalCodeValid("A1B2C34"));
    }

    @Test
    void testIsPostalCodeValid_WrongCharacterPositions() {
        Assertions.assertFalse(Address.isPostalCodeValid("11B2C3"));
        Assertions.assertFalse(Address.isPostalCodeValid("AB2C3D"));
        Assertions.assertFalse(Address.isPostalCodeValid("A1B2C!"));
        Assertions.assertFalse(Address.isPostalCodeValid("1A2B3C"));
    }

    @Test
    void testIsPostalCodeValid_NullCode() {
        Assertions.assertFalse(Address.isPostalCodeValid(null));
    }

    // Test 2: Address constructor

    @Test
    void testAddress_ValidPostalCode() {
        Address address = new Address(1000, "main street", "Montreal", Province.QC, "h7W1a1");

        Assertions.assertEquals(1000, address.getStreetNo());
        Assertions.assertEquals("main street", address.getStreet());
        Assertions.assertEquals("Montreal", address.getCity());
        Assertions.assertEquals(Province.QC, address.getProvince());
        Assertions.assertEquals("H7W1A1", address.getPostalCode());
    }

    @Test
    void testAddress_InvalidPostalCode() {
        Address address = new Address(1000, "main street", "Montreal", Province.QC, "INVALID");

        Assertions.assertEquals(0, address.getStreetNo());
        Assertions.assertNull(address.getStreet());
        Assertions.assertNull(address.getCity());
        Assertions.assertNull(address.getProvince());
        Assertions.assertNull(address.getPostalCode());
    }

    // Test 3: setPostalCode

    @Test
    void testSetPostalCode_InvalidValueKeepsOldCode() {
        Address address = new Address(1, "a", "b", Province.QC, "A1B2C3");

        address.setPostalCode("ZZZ");

        Assertions.assertEquals("A1B2C3", address.getPostalCode());
    }

    @Test
    void testSetPostalCode_NullValueKeepsOldCode() {
        Address address = new Address(1, "a", "b", Province.QC, "A1B2C3");

        address.setPostalCode(null);

        Assertions.assertEquals("A1B2C3", address.getPostalCode());
    }

    @Test
    void testSetPostalCode_ValidValueIsUpperCase() {
        Address address = new Address(1, "a", "b", Province.QC, "A1B2C3");

        address.setPostalCode("x9y8z7");

        Assertions.assertEquals("X9Y8Z7", address.getPostalCode());
    }

    // Test 4: setters and getters

    @Test
    void testSetters_EveryField() {
        Address address = new Address(1, "a", "b", Province.QC, "A1B2C3");

        address.setStreetNo(7);
        address.setStreet("main");
        address.setCity("Montreal");
        address.setProvince(Province.BC);

        Assertions.assertEquals(7, address.getStreetNo());
        Assertions.assertEquals("main", address.getStreet());
        Assertions.assertEquals("Montreal", address.getCity());
        Assertions.assertEquals(Province.BC, address.getProvince());
    }

    // Test 5: equals and toString

    @Test
    void testEquals_SameValues() {
        Address address1 = new Address(1, "main", "Montreal", Province.QC, "A1B2C3");
        Address address2 = new Address(1, "main", "Montreal", Province.QC, "a1b2c3");

        Assertions.assertEquals(address1, address2);
    }

    @Test
    void testEquals_DifferentStreetNumber() {
        Address address1 = new Address(1, "main", "Montreal", Province.QC, "A1B2C3");
        Address address2 = new Address(2, "main", "Montreal", Province.QC, "A1B2C3");

        Assertions.assertNotEquals(address1, address2);
        Assertions.assertNotEquals(null, address1);
    }

    @Test
    void testToString_ContainsEveryField() {
        Address address = new Address(1, "main", "Montreal", Province.QC, "A1B2C3");
        String expected = "Address(streetNo=1, street=main, city=Montreal, province=QC, postalCode=A1B2C3)";

        Assertions.assertEquals(expected, address.toString());
    }

    // Test 6: Province and Gender enums

    @Test
    void testProvince_AllProvincesAndTerritories() {
        Province[] provinces = Province.values();

        Assertions.assertEquals(13, provinces.length);
        Assertions.assertEquals(Province.ON, Province.valueOf("ON"));
        Assertions.assertEquals(Province.QC, Province.valueOf("QC"));
        Assertions.assertEquals(Province.BC, Province.valueOf("BC"));
        Assertions.assertEquals("ON", Province.ON.toString());
    }

    @Test
    void testGender_TwoConstants() {
        Gender[] genders = Gender.values();

        Assertions.assertEquals(2, genders.length);
        Assertions.assertEquals(Gender.MALE, genders[0]);
        Assertions.assertEquals(Gender.FEMALE, genders[1]);
        Assertions.assertEquals(Gender.MALE, Gender.valueOf("MALE"));
        Assertions.assertEquals("FEMALE", Gender.FEMALE.name());
    }
}
