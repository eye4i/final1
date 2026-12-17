package org.nwo;

import java.util.ArrayList;
import java.util.List;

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
    @Setter private List<Course> registeredCourses;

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
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * Registers a course, adds the student to the course and adds a null score in every assignment
     * @param course the course to register
     * @return false if the course is already registered, true otherwise
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }

        return course.registerStudent(this);
    }

    /**
     * Drop a course, removes the student from the course and remove its score from every assignment
     * @param course the course to drop
     * @return false if the course is not registered, true otherwise
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        int index = course.getRegisteredStudents().indexOf(this);

        if (index < 0) {
            return false;
        }

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(index);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(index);
        }

        course.getFinalScores().remove(index);

        return true;
    }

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
    private String departmentName() {
        if (department == null) {
            return null;
        }

        return department.getDepartmentName();
    }

    @Override
    public String toString() {
        String courses = "";

        for (int i = 0; i < registeredCourses.size(); i++) {
            Course course = registeredCourses.get(i);

            if (!courses.isEmpty()) {
                courses += ", ";
            }

            courses += course.getCourseId() + " - " + course.getCourseName() + " - "
                    + (course.getDepartment() == null ? null : course.getDepartment().getDepartmentName());
        }

        return String.format(
                "Student(studentId=%s, studentName=%s, gender=%s, address=%s, department=%s, registeredCourses=[%s])",
                studentId, studentName, gender, address, departmentName(), courses);
    }
}
