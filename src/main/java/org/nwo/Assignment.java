package org.nwo;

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
        if (bucket <= 0) {
            return new int[]{0, 60};
        }

        if (bucket <= 2) {
            return new int[]{60, 70};
        }

        if (bucket <= 4) {
            return new int[]{70, 80};
        }

        if (bucket <= 8) {
            return new int[]{80, 90};
        }

        return new int[]{90, 101};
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
}
