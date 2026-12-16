package org.nwo;

import lombok.*;

/**
 * An address class with a street number, a street, a city, a province and a postal code
 * @author Ahmed El Mekkaoui
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Address {
    private int streetNum;
    private String street;
    private String city;
    private Province province;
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
}
