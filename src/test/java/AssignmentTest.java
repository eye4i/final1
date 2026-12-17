import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.nwo.Assignment;

/**
 * An AssignmentTest class that tests the Assignment class
 * @author Ahmed El Mekkaoui
 */
public class AssignmentTest {

    // Test 1: Assignment constructor

    @Test
    void testAssignment_Constructor() {
        int firstId = Assignment.getNextId();

        Assignment assignment = new Assignment("Assignment 1", 40);

        Assertions.assertEquals(String.format("A%02d", firstId), assignment.getAssignmentId());
        Assertions.assertEquals("Assignment 1", assignment.getAssignmentName());
        Assertions.assertEquals(40, assignment.getWeight());
        Assertions.assertTrue(assignment.getScores().isEmpty());
        Assertions.assertEquals(firstId + 1, Assignment.getNextId());

        Assignment lower = new Assignment("my quiz", 10);
        Assertions.assertEquals("my quiz", lower.getAssignmentName());
    }

    // Test 2: calcAssignmentAvg

    @Test
    void testCalcAssignmentAvg() {
        Assignment empty = new Assignment("a", 10);
        Assertions.assertEquals(0, empty.calcAssignmentAvg());

        Assignment assignment = new Assignment("b", 10);
        assignment.getScores().add(null);
        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);
        assignment.getScores().add(null);
        assignment.getScores().add(70);

        Assertions.assertEquals(85, assignment.calcAssignmentAvg());
    }

    // Test 3: generateRandomScore

    @Test
    void testGenerateRandomScore() {
        Assignment assignment = new Assignment("a", 10);

        assignment.generateRandomScore();
        Assertions.assertTrue(assignment.getScores().isEmpty());

        for (int i = 0; i < 2000; i++) {
            assignment.getScores().add(0);
        }

        assignment.generateRandomScore();

        boolean[] buckets = new boolean[5];

        Assertions.assertEquals(2000, assignment.getScores().size());

        for (Integer score : assignment.getScores()) {
            Assertions.assertNotNull(score);
            Assertions.assertTrue(score >= 0 && score <= 100);

            if (score < 60) {
                buckets[0] = true;
            } else if (score < 70) {
                buckets[1] = true;
            } else if (score < 80) {
                buckets[2] = true;
            } else if (score < 90) {
                buckets[3] = true;
            } else {
                buckets[4] = true;
            }
        }

        for (boolean bucket : buckets) {
            Assertions.assertTrue(bucket);
        }
    }

    // Test 4: toString and setters

    @Test
    void testToString() {
        Assignment assignment = new Assignment("Assignment 1", 40);
        String expected = "Assignment(assignmentId=" + assignment.getAssignmentId()
                + ", assignmentName=Assignment 1, weight=40.0)";

        Assertions.assertEquals(expected, assignment.toString());
    }

    @Test
    void testSetters() {
        Assignment assignment = new Assignment("a", 10);
        List<Integer> scores = new ArrayList<>();

        assignment.setAssignmentId("A99");
        assignment.setAssignmentName("changed");
        assignment.setWeight(50);
        assignment.setScores(scores);

        Assertions.assertEquals("A99", assignment.getAssignmentId());
        Assertions.assertEquals("changed", assignment.getAssignmentName());
        Assertions.assertEquals(50, assignment.getWeight());
        Assertions.assertEquals(scores, assignment.getScores());
    }
}
