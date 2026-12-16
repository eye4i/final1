package org.nwo;

import lombok.*;

import java.util.Locale;

/**
 * An address class with a street number, a street, a city, a province and a postal code
 * @author Ahmed El Mekkaoui
 */
@Getter
@ToString
@EqualsAndHashCode
public class Address {
    @Setter private int streetNum;
    @Setter private String street;
    @Setter private String city;
    @Setter private Province province;
    private String postalCode;

    /**
     * Checks if a postal code is valid, meaning a length of 6 with A0A0A0
     * @param postalCode postal code to check
     * @return truth value of the postal code being valid
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < 6; i++) {
            char c = postalCode.charAt(i);

            if (i % 2 == 0) {
                if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'))) {
                    return false;
                }
            } else if (c >= '0' && c <= '9') {
                return false;
            }
        }

        return true;
    }

    /**
     * Creates an address if the postal code is valid
     * @param streetNum the street number
     * @param street the street
     * @param city the city
     * @param province the province
     * @param postalCode the postal code, stored in uppercase
     */
    public Address(int streetNum, String street, String city, Province province, String postalCode) {
        if (!isPostalCodeValid(postalCode)) {
            this.streetNum = 0;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
            return;
        }

        this.streetNum = streetNum;
        this.street = street;
        this.city = city;
        this.province = province;
        this.postalCode = postalCode.toUpperCase();
    }

    /**
     * Sets, the postal code, but only if it is valid, otherwise the new value is rejected and the previous value is kept.
     * @param postalCode the new postal code
     */
    public void setPostalCode(String postalCode) {
        if (!isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }

}
