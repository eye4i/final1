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
    private static String departmentId(Department department) {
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
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);

        if (!student.getRegisteredCourses().contains(this)) {
            student.getRegisteredCourses().add(this);
        }

        return true;
    }

    /**
     * Calculates the weighted average of every registered student, a missing score counts as 0
     * @return the average of every student, in the order of the registered students
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < averages.length; i++) {
            double total = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    total = total + score * assignment.getWeight() / 100.0;
                }
            }

            averages[i] = (int) Math.round(total);
        }

        return averages;
    }

    /**
     * Adds an assignment and a null score for every registered student
     * @param assignmentName the assignment name
     * @param weight the weight of the assignment, in percent
     * @return always true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }

    /**
     * Generates a random score for every assignment and recalculates the final scores
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        for (int i = 0; i < finalScores.size() && i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    /**
     * Displays the scores of the course in a table, with the assignment averages and the final score of every student
     */
    public void displayScores() {
        String table = String.format("Course: %s(%s)\n", courseName, courseId);

        table += String.format("%22s", "");

        for (Assignment assignment : assignments) {
            table += String.format("%15s", assignment.getAssignmentName());
        }

        table += String.format("%15s\n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            Student student = registeredStudents.get(i);

            table += String.format("%22s", student.getStudentName());

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);

                table += String.format("%15s", score == null ? "-" : score.toString());
            }

            Integer finalScore = i < finalScores.size() ? finalScores.get(i) : null;

            table += String.format("%15s\n", finalScore == null ? "-" : finalScore.toString());
        }

        table += String.format("%22s", "Average");

        for (Assignment assignment : assignments) {
            table += String.format("%15.0f", assignment.calcAssignmentAvg());
        }

        System.out.print(table);
    }

    /**
     * Converts a course to a simple string with the id, the name, the credits and the department name
     * @return the simple string of the course
     */
    public String toSimplifiedString() {
        String name = null;

        if (department != null) {
            name = department.getDepartmentName();
        }

        return String.format(
                "Course(courseId=%s, courseName=%s, credits=%.1f, departmentName=%s)",
                courseId, courseName, credits, name);
    }

    @Override
    public String toString() {
        String assignmentList = "";

        for (int i = 0; i < assignments.size(); i++) {
            Assignment assignment = assignments.get(i);

            if (!assignmentList.isEmpty()) {
                assignmentList += ", ";
            }

            assignmentList += assignment;
        }

        String studentList = "";

        for (int i = 0; i < registeredStudents.size(); i++) {
            Student student = registeredStudents.get(i);

            if (!studentList.isEmpty()) {
                studentList += ", ";
            }

            studentList += student.toSimplifiedString();
        }

        return String.format(
                "Course(courseId=%s, courseName=%s, credits=%.1f, departmentName=%s, "
                        + "assignments=[%s], registeredStudents=[%s])\nAssignment weights valid: %s",
                courseId, courseName, credits,
                department == null ? null : department.getDepartmentName(), assignmentList, studentList,
                isAssignmentWeightValid());
    }
}
