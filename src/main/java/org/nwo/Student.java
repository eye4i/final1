package org.nwo;

import lombok.*;
import org.nwo.util.Util;

/**
 * A student class with an auto-generated id, a name, a gender, an address, a department
 * and the list of the registered courses
 * @author Ahmed El Mekkaoui
 */
@Getter
@EqualsAndHashCode(of = "studentId")
public class Student {
    @Getter private static int nextId = 1;

    @Setter private String studentId;
    private String studentName;
    @Setter private Gender gender;
    @Setter private Address address;
    @Setter private Department department;
//    Course Array list private field

    /**
     * Creates a student with an empty list of courses
     * @param studentName the student name, stored in title case
     * @param gender the gender of the student
     * @param address the address of the student
     * @param department the department of the student
     */
    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%05d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        // init course aList here
    }

    // Course related classes here

    /**
     * Sets the student name in title case
     * @param studentName the new student name
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Converts a student to a simple string with the id, the name and the department name
     * @return the simple string of the student
     */
    public String toSimplifiedString() {
        return String.format(
                "Student(studentId=%s, studentName=%s, departmentName=%s)",
                studentId, studentName, departmentName());
    }

    /**
     * Reads the name of the department, null when the student has no department
     * @return the department name
     */
    public String departmentName() {
        if (department == null) {
            return null;
        }

        return department.getDepartmentName();
    }

    @Override
    public String toString() {
        String courses = "";

        return "placeholder"; // dependent on course class
    }
}
