import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] dataPoints;
        int target = 0;
        boolean foundTarget = false;
        boolean done = false;
        int total = 0;
        dataPoints = new int[100];
        Random rand = new Random();
        Scanner in = new Scanner(System.in);
        dataPoints = new int[]{SafeInput.getRangedInt(in, "Enter a number between 1 and 100 ", 1, 100)};
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.printf("val1 | val2 | val3 | ");
        }
        int sum = 0;
        int average = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum = sum + dataPoints[i];
            average = sum / 3;
            System.out.println("The sum of the random array dataPoints is: " + sum);
            System.out.println("The average of the random array dataPoints is: " + average);
        }

        System.out.println("What number are you looking for");
        target = in.nextInt();
        in.nextLine();
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == target) {
                foundTarget = true;
                System.out.println("Found " + target + " at position " + i);
                break;
            }
        }
        if (!foundTarget) {
            System.out.println(target + " was not found");
        }
        do {
            System.out.println("What number are you looking for");
            target = in.nextInt();
            in.nextLine();

            for (int i = 0; i < dataPoints.length; i++) {
                if (dataPoints[i] == target) {
                    foundTarget = true;
                    System.out.println("Found " + target + " at position " + i + ". It took you " + total + " times to enter a number");
                    break;
                }

                if (!foundTarget) {
                    System.out.println(target + " was not found" + dataPoints);
                }
            }
            total = total + 1;
        } while (!done);


        int min = dataPoints[0];
        int max = dataPoints[0];
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > min) {
                max = dataPoints[i];
            }
            System.out.println("The minimum is " + min + " and max is " + max);
        }
    }
    public static int[] getAverage(int[] values)
    {
        int[] dataPoints = new int[0];
        boolean done=false;
        int target = 0;
        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));
        return dataPoints;
    }
}