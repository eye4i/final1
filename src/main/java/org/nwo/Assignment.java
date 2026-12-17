package org.nwo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import lombok.*;

/**
 * An assignment class with an auto-generated id, a name, a weight and the scores of the students
 * @author Ahmed El Mekkaoui
 */
@Getter
@Setter
public class Assignment {
    @Getter private static int nextId = 1;

    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    /**
     * Creates an assignment with an empty list of scores
     * @param assignmentName the assignment name
     * @param weight the weight of the assignment, in percent
     */
    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average score of the assignment, ignoring the students without a score
     * @return the average of the non-null scores, or 0 when no student has a score
     */
    public double calcAssignmentAvg() {
        int sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return (double) sum / count;
    }

    /**
     * Reads the lowest score of a bucket and the first score of the next bucket
     * @param bucket the random number from 0 to 10
     * @return an array where idx 0 is the lowest score and idx 1 is the exclusive upper bound
     */
    private static int[] scoreRange(int bucket) {
        switch (bucket) {
            case 0:
                return new int[]{0, 60};
            case 1:
            case 2:
                return new int[]{60, 70};
            case 3:
            case 4:
                return new int[]{70, 80};
            case 5:
            case 6:
            case 7:
            case 8:
                return new int[]{80, 90};
            case 9:
            case 10:
                return new int[]{90, 101};
            default:
                return new int[]{0, 60};
        }
    }

    /**
     * Generates a random score for every student of the assignment
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int[] range = scoreRange(random.nextInt(11));
            scores.set(i, range[0] + random.nextInt(range[1] - range[0]));
        }
    }

    /**
     * Converts an assignment to a string with the id, the name and the weight
     * @return the string of the assignment
     */
    @Override
    public String toString() {
        return String.format(
                "Assignment(assignmentId=%s, assignmentName=%s, weight=%.1f)",
                assignmentId, assignmentName, weight);
    }
}
