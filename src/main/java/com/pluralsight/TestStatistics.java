package com.pluralsight;

public class TestStatistics {
    static void main() {

        int[] testScores = {75, 82, 93, 55, 94, 77, 81, 97, 62, 99};
        int sum = 0;
        int highest = testScores[0];
        int lowest = testScores[0];

        for (int i = 0; i < testScores.length; i++) {

            sum = sum + testScores[i];

            if (testScores[i] > highest) {
                highest = testScores[i];
            }
            if (testScores[i] < lowest) {
                lowest = testScores[i];
            }
        }

            double average = (double) sum / testScores.length;
            System.out.println("This is the average score:" + average);
            System.out.println("This is the highest score:" + highest);
            System.out.println("This is the lowest score:" + lowest);



    }}
