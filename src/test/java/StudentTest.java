import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.nwo.Address;
import org.nwo.Course;
import org.nwo.Department;
import org.nwo.Gender;
import org.nwo.Province;
import org.nwo.Student;

/**
 * A StudentTest class that tests the Student class
 * @author Ahmed El Mekkaoui
 */
public class StudentTest {

    private Address address = new Address(1, "main", "ottawa", Province.ON, "K1A0B1");

    // Test 1: Student constructor

    @Test
    void testStudent_Constructor() {
        int firstId = Student.getNextId();
        Department department = new Department("Computer Science");

        Student student = new Student("steve jobs", Gender.MALE, address, department);

        Assertions.assertEquals(String.format("S%05d", firstId), student.getStudentId());
        Assertions.assertEquals("Steve Jobs", student.getStudentName());
        Assertions.assertEquals(Gender.MALE, student.getGender());
        Assertions.assertEquals(address, student.getAddress());
        Assertions.assertEquals(department, student.getDepartment());
        Assertions.assertTrue(student.getRegisteredCourses().isEmpty());
        Assertions.assertEquals(firstId + 1, Student.getNextId());
    }

    // Test 2: registerCourse

    @Test
    void testRegisterCourse() {
        Department department = new Department("Computer Science");
        Course course = new Course("programming 1", 3, department);
        Student student = new Student("Peter Shor", Gender.MALE, address, department);
        Student sameId = new Student("Ada Lovelace", Gender.FEMALE, address, department);

        course.addAssignment("assignment01", 50);

        Assertions.assertTrue(student.registerCourse(course));
        Assertions.assertTrue(student.getRegisteredCourses().contains(course));
        Assertions.assertEquals(student, course.getRegisteredStudents().get(0));
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertNull(course.getAssignments().get(0).getScores().get(0));
        Assertions.assertEquals(1, course.getFinalScores().size());
        Assertions.assertNull(course.getFinalScores().get(0));

        Assertions.assertFalse(student.registerCourse(course));
        Assertions.assertEquals(1, student.getRegisteredCourses().size());

        sameId.setStudentId(student.getStudentId());
        Assertions.assertFalse(sameId.registerCourse(course));
    }

    // Test 3: dropCourse

    @Test
    void testDropCourse() {
        Department department = new Department("Computer Science");
        Course course = new Course("programming 1", 3, department);
        Student student1 = new Student("Peter Shor", Gender.MALE, address, department);
        Student student2 = new Student("Ada Lovelace", Gender.FEMALE, address, department);
        Student other = new Student("a", Gender.MALE, address, null);

        course.addAssignment("lab", 60);
        student1.registerCourse(course);
        student2.registerCourse(course);
        course.getAssignments().get(0).getScores().set(0, 70);
        course.getAssignments().get(0).getScores().set(1, 90);

        Assertions.assertTrue(student1.dropCourse(course));
        Assertions.assertFalse(student1.getRegisteredCourses().contains(course));
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
        Assertions.assertEquals(student2, course.getRegisteredStudents().get(0));
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertEquals(90, course.getAssignments().get(0).getScores().get(0));
        Assertions.assertEquals(1, course.getFinalScores().size());

        Assertions.assertFalse(other.dropCourse(course));
    }

    // Test 4: setters

    @Test
    void testSetters() {
        Department department = new Department("Math");
        Address other = new Address(9, "second", "toronto", Province.ON, "M1A1A1");
        List<Course> courses = new ArrayList<>();
        Student student = new Student("a", Gender.MALE, address, null);

        student.setStudentId("S99999");
        student.setStudentName("john doe");
        student.setGender(Gender.FEMALE);
        student.setAddress(other);
        student.setDepartment(department);
        student.setRegisteredCourses(courses);

        Assertions.assertEquals("S99999", student.getStudentId());
        Assertions.assertEquals("John Doe", student.getStudentName());
        Assertions.assertEquals(Gender.FEMALE, student.getGender());
        Assertions.assertEquals(other, student.getAddress());
        Assertions.assertEquals(department, student.getDepartment());
        Assertions.assertEquals(courses, student.getRegisteredCourses());

        student.setStudentName(null);
        Assertions.assertNull(student.getStudentName());
    }

    // Test 5: toSimplifiedString

    @Test
    void testToSimplifiedString() {
        Department department = new Department("Computer Science");
        Student student = new Student("Yi Wang", Gender.MALE, address, department);
        Student noDepartment = new Student("Yi Wang", Gender.MALE, address, null);

        Assertions.assertEquals("Student(studentId=" + student.getStudentId()
                + ", studentName=Yi Wang, departmentName=Computer Science)",
                student.toSimplifiedString());
        Assertions.assertEquals("Student(studentId=" + noDepartment.getStudentId()
                + ", studentName=Yi Wang, departmentName=null)",
                noDepartment.toSimplifiedString());
    }

    // Test 6: toString

    @Test
    void testToString() {
        Department department = new Department("Computer Science");
        Course course = new Course("programming 1", 3, department);
        Student student = new Student("Yi Wang", Gender.MALE, address, department);
        Student noCourses = new Student("Yi Wang", Gender.MALE, address, null);

        student.registerCourse(course);

        String text = student.toString();

        Assertions.assertTrue(text.contains("Student(studentId=" + student.getStudentId()
                + ", studentName=Yi Wang"));
        Assertions.assertTrue(text.contains("gender=MALE"));
        Assertions.assertTrue(text.contains("address=Address("));
        Assertions.assertTrue(text.contains("department=Computer Science"));
        Assertions.assertTrue(text.contains("registeredCourses=["));
        Assertions.assertTrue(text.contains(" - Programming 1 - Computer Science"));

        Assertions.assertTrue(noCourses.toString().contains("department=null"));
        Assertions.assertTrue(noCourses.toString().contains("registeredCourses=[]"));
    }

    // Test 7: equals

    @Test
    void testEquals() {
        Student student = new Student("a", Gender.MALE, address, null);
        Student other = new Student("a", Gender.MALE, address, null);

        Assertions.assertNotEquals(student, other);

        other.setStudentId(student.getStudentId());

        Assertions.assertEquals(student, other);
        Assertions.assertEquals(student.hashCode(), other.hashCode());
        Assertions.assertNotEquals(null, student);
    }
}
