import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.nwo.Address;
import org.nwo.Assignment;
import org.nwo.Course;
import org.nwo.Department;
import org.nwo.Gender;
import org.nwo.Province;
import org.nwo.Student;

/**
 * A CourseTest class that tests the Course class
 * @author Ahmed El Mekkaoui
 */
public class CourseTest {

    private Address address = new Address(1, "main", "ottawa", Province.ON, "K1A0B1");
    private Department department = new Department("Computer Science");

    // Test 1: Course constructor and course ids

    @Test
    void testCourse_Constructor() {
        int courseNo = Course.getNextId();
        Department other = new Department("Math");

        Course course = new Course("programming 1", 3, department);

        Assertions.assertEquals(String.format("C-%s-%02d", department.getDepartmentId(), courseNo),
                course.getCourseId());
        Assertions.assertEquals("Programming 1", course.getCourseName());
        Assertions.assertEquals(3, course.getCredits());
        Assertions.assertEquals(department, course.getDepartment());
        Assertions.assertTrue(course.getAssignments().isEmpty());
        Assertions.assertTrue(course.getRegisteredStudents().isEmpty());
        Assertions.assertTrue(course.getFinalScores().isEmpty());
        Assertions.assertEquals(courseNo + 1, Course.getNextId());

        Course course2 = new Course("data structures", 4, department);
        Course course3 = new Course("algebra", 3, other);

        Assertions.assertEquals(String.format("C-%s-%02d", department.getDepartmentId(), courseNo + 1),
                course2.getCourseId());
        Assertions.assertEquals(String.format("C-%s-%02d", other.getDepartmentId(), courseNo + 2),
                course3.getCourseId());
    }

    @Test
    void testCourse_NullDepartment() {
        int courseNo = Course.getNextId();

        Course course = new Course("a", 3, null);
        String expectedId = String.format("C-D00-%02d", courseNo);

        Assertions.assertEquals(expectedId, course.getCourseId());
        Assertions.assertNull(course.getDepartment());
        Assertions.assertEquals("Course(courseId=" + expectedId
                + ", courseName=A, credits=3.0, departmentName=null)", course.toSimplifiedString());
    }

    // Test 2: setCourseName

    @Test
    void testSetCourseName() {
        Course course = new Course("a", 3, department);

        course.setCourseName("data structures");
        Assertions.assertEquals("Data Structures", course.getCourseName());

        course.setCourseName("  ");
        Assertions.assertEquals("", course.getCourseName());

        course.setCourseName(null);
        Assertions.assertNull(course.getCourseName());
    }

    // Test 3: isAssignmentWeightValid

    @Test
    void testIsAssignmentWeightValid() {
        Course course = new Course("c", 3, department);
        Assertions.assertFalse(course.isAssignmentWeightValid());

        course.addAssignment("a", 40);
        Assertions.assertFalse(course.isAssignmentWeightValid());

        course.addAssignment("b", 60);
        Assertions.assertTrue(course.isAssignmentWeightValid());

        Course fractional = new Course("c", 3, department);
        fractional.addAssignment("a", 33.3);
        fractional.addAssignment("b", 33.3);
        fractional.addAssignment("c", 33.4);
        Assertions.assertTrue(fractional.isAssignmentWeightValid());
    }

    // Test 4: addAssignment

    @Test
    void testAddAssignment() {
        Course course = new Course("c", 3, department);
        Student student = new Student("Peter Shor", Gender.MALE, address, department);

        course.registerStudent(student);

        Assertions.assertTrue(course.addAssignment("my quiz", 100));
        Assertions.assertEquals(1, course.getAssignments().size());
        Assertions.assertEquals("my quiz", course.getAssignments().get(0).getAssignmentName());
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertNull(course.getAssignments().get(0).getScores().get(0));
    }

    // Test 5: registerStudent

    @Test
    void testRegisterStudent() {
        Course course = new Course("c", 3, department);
        Student student = new Student("Ada Lovelace", Gender.FEMALE, address, department);

        course.addAssignment("a", 50);
        course.addAssignment("b", 50);

        Assertions.assertTrue(course.registerStudent(student));
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
        Assertions.assertEquals(1, course.getFinalScores().size());
        Assertions.assertNull(course.getFinalScores().get(0));
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertNull(course.getAssignments().get(0).getScores().get(0));
        Assertions.assertEquals(1, course.getAssignments().get(1).getScores().size());
        Assertions.assertTrue(student.getRegisteredCourses().contains(course));

        Assertions.assertFalse(course.registerStudent(student));
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
    }

    // Test 6: calcStudentsAverage

    @Test
    void testCalcStudentsAverage() {
        Course course = new Course("c", 3, department);

        Assertions.assertEquals(0, course.calcStudentsAverage().length);

        course.addAssignment("a", 40);
        course.addAssignment("b", 60);
        course.registerStudent(new Student("bennett foddy", Gender.MALE, address, department));

        Assertions.assertEquals(0, course.calcStudentsAverage()[0]);

        course.getAssignments().get(0).getScores().set(0, 90);
        Assertions.assertEquals(36, course.calcStudentsAverage()[0]);

        course.getAssignments().get(1).getScores().set(0, 90);
        Assertions.assertEquals(90, course.calcStudentsAverage()[0]);

        Course rounding = new Course("c", 3, department);
        rounding.addAssignment("a", 50);
        rounding.addAssignment("b", 50);
        rounding.registerStudent(new Student("a", Gender.MALE, address, department));
        rounding.getAssignments().get(0).getScores().set(0, 70);
        rounding.getAssignments().get(1).getScores().set(0, 71);
        Assertions.assertEquals(71, rounding.calcStudentsAverage()[0]);
    }

    // Test 7: generateScores

    @Test
    void testGenerateScores() {
        Course course = new Course("c", 3, department);

        course.addAssignment("a", 50);
        course.addAssignment("b", 50);
        course.registerStudent(new Student("a", Gender.MALE, address, department));
        course.registerStudent(new Student("b", Gender.FEMALE, address, department));

        course.generateScores();

        for (Assignment assignment : course.getAssignments()) {
            Assertions.assertEquals(2, assignment.getScores().size());

            for (Integer score : assignment.getScores()) {
                Assertions.assertNotNull(score);
                Assertions.assertTrue(score >= 0 && score <= 100);
            }
        }

        int[] averages = course.calcStudentsAverage();

        Assertions.assertEquals(averages[0], course.getFinalScores().get(0).intValue());
        Assertions.assertEquals(averages[1], course.getFinalScores().get(1).intValue());
    }

    // Test 8: displayScores

    @Test
    void testDisplayScores_UngradedTable() {
        Course course = new Course("programming 1", 3, department);

        course.addAssignment("assignment01", 50);
        course.addAssignment("assignment02", 50);
        course.registerStudent(new Student("Peter Shor", Gender.MALE, address, department));

        String[] lines = capture(course).split("\n");

        Assertions.assertEquals(4, lines.length);
        Assertions.assertEquals("Course: Programming 1(" + course.getCourseId() + ")", lines[0]);
        Assertions.assertTrue(lines[1].contains("assignment01"));
        Assertions.assertTrue(lines[1].contains("assignment02"));
        Assertions.assertTrue(lines[1].contains("Final Score"));
        Assertions.assertEquals(67, lines[1].length());
        Assertions.assertEquals(67, lines[2].length());
        Assertions.assertEquals("-", lines[2].substring(22, 37).strip());
        Assertions.assertEquals("-", lines[2].substring(37, 52).strip());
        Assertions.assertEquals("-", lines[2].substring(52, 67).strip());
        Assertions.assertEquals("Average", lines[3].substring(15, 22).strip());
        Assertions.assertEquals("0", lines[3].substring(22, 37).strip());
        Assertions.assertEquals("0", lines[3].substring(37, 52).strip());
        Assertions.assertEquals(52, lines[3].length());
    }

    @Test
    void testDisplayScores_AfterGenerateScores() {
        Course course = new Course("programming 1", 3, department);

        course.addAssignment("assignment01", 50);
        course.addAssignment("assignment02", 50);
        course.registerStudent(new Student("Peter Shor", Gender.MALE, address, department));
        course.registerStudent(new Student("Ada Lovelace", Gender.FEMALE, address, department));
        course.generateScores();

        String[] lines = capture(course).split("\n");

        for (int i = 0; i < 2; i++) {
            Integer first = course.getAssignments().get(0).getScores().get(i);
            Integer second = course.getAssignments().get(1).getScores().get(i);
            Integer finalScore = course.getFinalScores().get(i);
            String row = lines[2 + i];

            Assertions.assertEquals(first.toString(), row.substring(22, 37).strip());
            Assertions.assertEquals(second.toString(), row.substring(37, 52).strip());
            Assertions.assertEquals(finalScore.toString(), row.substring(52, 67).strip());
        }
    }

    // Test 9: toSimplifiedString and toString

    @Test
    void testToSimplifiedString() {
        Course course = new Course("programming 1", 3, department);
        String expected = "Course(courseId=" + course.getCourseId() + ", courseName=Programming 1, credits=3.0, "
                + "departmentName=Computer Science)";

        Assertions.assertEquals(expected, course.toSimplifiedString());
    }

    @Test
    void testToString() {
        Course course = new Course("programming 1", 3, department);
        Student student = new Student("Peter Shor", Gender.MALE, address, department);

        course.addAssignment("my quiz", 100);
        course.registerStudent(student);

        String text = course.toString();

        Assertions.assertTrue(text.contains("Course(courseId=" + course.getCourseId()
                + ", courseName=Programming 1"));
        Assertions.assertTrue(text.contains("credits=3.0"));
        Assertions.assertTrue(text.contains("departmentName=Computer Science"));
        Assertions.assertTrue(text.contains("assignments=[Assignment(assignmentId="
                + course.getAssignments().get(0).getAssignmentId()
                + ", assignmentName=my quiz, weight=100.0)]"));
        Assertions.assertTrue(text.contains("registeredStudents=[" + student.toSimplifiedString() + "]"));
        Assertions.assertTrue(text.contains("\nAssignment weights valid: true"));

        Course invalid = new Course("c", 3, department);
        invalid.addAssignment("a", 30);

        Assertions.assertTrue(invalid.toString().contains("registeredStudents=[]"));
        Assertions.assertTrue(invalid.toString().contains("\nAssignment weights valid: false"));
    }

    // Test 10: setters and equals

    @Test
    void testSetters() {
        Course course = new Course("c", 3, department);
        Department other = new Department("Physics");
        List<Assignment> assignments = new ArrayList<>();
        List<Student> students = new ArrayList<>();
        List<Integer> finalScores = new ArrayList<>();

        course.setCourseName("physics 1");
        course.setCredits(4);
        course.setDepartment(other);
        course.setAssignments(assignments);
        course.setRegisteredStudents(students);
        course.setFinalScores(finalScores);

        Assertions.assertEquals("Physics 1", course.getCourseName());
        Assertions.assertEquals(4, course.getCredits());
        Assertions.assertEquals(other, course.getDepartment());
        Assertions.assertEquals(assignments, course.getAssignments());
        Assertions.assertEquals(students, course.getRegisteredStudents());
        Assertions.assertEquals(finalScores, course.getFinalScores());
    }

    @Test
    void testEquals() {
        Course course = new Course("c", 3, department);
        Course same = new Course("d", 3, new Department("Math"));
        Course other = new Course("c", 3, department);

        same.setCourseId(course.getCourseId());

        Assertions.assertEquals(course, same);
        Assertions.assertEquals(course.hashCode(), same.hashCode());
        Assertions.assertNotEquals(course, other);
        Assertions.assertNotEquals(null, course);
    }

    /**
     * Captures what displayScores prints
     * @param course the course to display
     * @return the text printed by the course
     */
    private String capture(Course course) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();

        System.setOut(new PrintStream(buffer));
        course.displayScores();
        System.setOut(original);

        return buffer.toString();
    }
}
