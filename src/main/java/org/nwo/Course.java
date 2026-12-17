package org.nwo;

import lombok.*;
import org.nwo.util.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * A Course class with an auto-generated id, a name, credits, a department,
 * the assignments and the registered students
 * @author Ahmed El Mekkaoui
 */
@Getter
@EqualsAndHashCode(of = "courseId")
public class Course {
    @Getter private static int nextId = 1;

    @Setter private String courseId;
    private String courseName;
    @Setter private double credits;
    @Setter private Department department;
    @Setter private List<Assignment> assignments;
    @Setter private List<Student> registeredStudents;
    @Setter private List<Integer> finalScores;

    /**
     * Creates a course with empty lists of assignments, students and final scores
     * @param courseName the course name, stored in title case
     * @param credits the credits of the course
     * @param department the department of the course
     */
    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", departmentId(department), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * Reads the id of the department of a course, D00 when there is no department
     * @param department the department of the course
     * @return the id of the department
     */
    public static String departmentId(Department department) {
        if (department == null || department.getDepartmentId() == null) {
            return "D00";
        }

        return department.getDepartmentId();
    }

    /**
     * Sets the course name in title case
     * @param courseName the new course name
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * Checks if the sum of the weights of all the assignments is 100
     * @return true if the weights add up to 100
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return Math.abs(sum - 100) < 1e-9;
    }

    /**
     * Registers a student, adds a null score in every assignment and a null final score
     * @param student the student to register
     * @return false if the student is already registered, true otherwise
     */
    public boolean registerStudent(Student student) {}

    /**
     * Calculates the weighted average of every registered student, a missing score counts as 0
     * @return the average of every student, in the order of the registered students
     */
    public int[] calcStudentsAverage() {}

    /**
     * Adds an assignment and a null score for every registered student
     * @param assignmentName the assignment name
     * @param weight the weight of the assignment, in percent
     * @return always true
     */
    public boolean addAssignment(String assignmentName, double weight) {}

    /**
     * Generates a random score for every assignment and recalculates the final scores
     */
    public void generateScores() {}

    /**
     * Displays the scores of the course in a table, with the assignment averages and the final score of every student
     */
    public void displayScores() {}

    /**
     * Converts a course to a simple string with the id, the name, the credits and the department name
     * @return the simple string of the course
     */
    public String toSimplifiedString() {}

    @Override
    public String toString() {}
}
