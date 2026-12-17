import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.nwo.Department;

/**
 * A DepartmentTest class that tests the Department class
 * @author Ahmed El Mekkaoui
 */
public class DepartmentTest {

    // Test 1: isDepartmentNameValid

    @Test
    void testIsDepartmentNameValid() {
        Assertions.assertTrue(Department.isDepartmentNameValid("Computer Science"));
        Assertions.assertTrue(Department.isDepartmentNameValid("Math"));
        Assertions.assertFalse(Department.isDepartmentNameValid("Math1"));
        Assertions.assertFalse(Department.isDepartmentNameValid("Math-Science"));
        Assertions.assertFalse(Department.isDepartmentNameValid(""));
        Assertions.assertFalse(Department.isDepartmentNameValid(null));
    }

    // Test 2: Department constructor and nextId

    @Test
    void testDepartment_Constructor() {
        int firstId = Department.getNextId();

        Department department1 = new Department("computer science");
        Department department2 = new Department("Math");

        Assertions.assertEquals(String.format("D%02d", firstId), department1.getDepartmentId());
        Assertions.assertEquals("Computer Science", department1.getDepartmentName());
        Assertions.assertEquals(String.format("D%02d", firstId + 1), department2.getDepartmentId());
        Assertions.assertEquals("Math", department2.getDepartmentName());
        Assertions.assertEquals(firstId + 2, Department.getNextId());
    }

    @Test
    void testDepartment_InvalidName() {
        int nextId = Department.getNextId();

        Department invalid = new Department("Math 101");

        Assertions.assertNull(invalid.getDepartmentId());
        Assertions.assertNull(invalid.getDepartmentName());
        Assertions.assertEquals(nextId, Department.getNextId());
    }

    // Test 3: setDepartmentName

    @Test
    void testSetDepartmentName() {
        Department department = new Department("Physics");

        department.setDepartmentName("computer ENGINEERING");
        Assertions.assertEquals("Computer Engineering", department.getDepartmentName());

        department.setDepartmentName("math 2");
        Assertions.assertEquals("Computer Engineering", department.getDepartmentName());

        department.setDepartmentName(null);
        Assertions.assertEquals("Computer Engineering", department.getDepartmentName());
    }

    // Test 4: equals and toString

    @Test
    void testEquals() {
        Department department1 = new Department("Physics");
        Department department2 = new Department("Physics");
        Department invalid1 = new Department("Math 101");
        Department invalid2 = new Department("Physics 202");

        Assertions.assertEquals(invalid1, invalid2);
        Assertions.assertEquals(invalid1.hashCode(), invalid2.hashCode());
        Assertions.assertNotEquals(department1, department2);
        Assertions.assertNotEquals(null, department1);
    }

    @Test
    void testToString() {
        Department department = new Department("Physics");
        String expected = "Department(departmentId=" + department.getDepartmentId()
                + ", departmentName=Physics)";

        Assertions.assertEquals(expected, department.toString());
    }
}
