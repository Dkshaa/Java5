import java.util.Arrays;

public class JavaPractice {
    public static void main(String[] args) {
        int[] scores = {85, 92, 78, 96, 88};

        System.out.println("Java Practice: Student Score Report");
        System.out.println("-----------------------------------");
        System.out.println("Scores: " + Arrays.toString(scores));
        System.out.println("Highest score: " + findHighest(scores));
        System.out.println("Lowest score: " + findLowest(scores));
        System.out.printf("Average score: %.2f%n", calculateAverage(scores));
        System.out.println("Passed students: " + countPassingScores(scores, 80));
        System.out.println("Grade summary: " + getClassSummary(calculateAverage(scores)));
    }

    private static int findHighest(int[] numbers) {
        int highest = numbers[0];
        for (int number : numbers) {
            if (number > highest) {
                highest = number;
            }
        }
        return highest;
    }

    private static int findLowest(int[] numbers) {
        int lowest = numbers[0];
        for (int number : numbers) {
            if (number < lowest) {
                lowest = number;
            }
        }
        return lowest;
    }

    private static double calculateAverage(int[] numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return (double) total / numbers.length;
    }

    private static int countPassingScores(int[] numbers, int passingScore) {
        int count = 0;
        for (int number : numbers) {
            if (number >= passingScore) {
                count++;
            }
        }
        return count;
    }

    private static String getClassSummary(double average) {
        if (average >= 90) {
            return "Excellent";
        }
        if (average >= 80) {
            return "Good";
        }
        if (average >= 70) {
            return "Needs practice";
        }
        return "Needs support";
    }
}

