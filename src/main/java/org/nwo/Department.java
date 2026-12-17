package org.nwo;

import lombok.*;
import org.nwo.util.Util;

/**
 * A Department class with an auto-generated id and a name
 * @author Ahmed El Mekkaoui
 */
@Getter
@ToString
@EqualsAndHashCode(of = "departmentId")
public class Department {
    @Getter private static int nextId = 1;

    private final String departmentId;
    private String departmentName;

    /**
     * Checks if a department name is valid, meaning only letters and spaces
     * @param departmentName the department name to check
     * @return truth value of the name not being blank and only having letters and spaces
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            char c = departmentName.charAt(i);

            if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) && c != ' ') {
                return false;
            }
        }

        return true;
    }

    /**
     * Creates a department, but only if the name is valid, otherwise every field stays null
     * @param departmentName the department name, stored in title case
     */
    public Department(String departmentName) {
        if (!isDepartmentNameValid(departmentName)) {
            this.departmentId = null;
            this.departmentName = null;
            return;
        }

        this.departmentId = String.format("D%02d", nextId++);
        this.departmentName = Util.toTitleCase(departmentName);
    }

    /**
     * Sets the department name, but only if it is valid, otherwise the previous value is kept
     * @param departmentName the new department name, stored in title case
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }

}
