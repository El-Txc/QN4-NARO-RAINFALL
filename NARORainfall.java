/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author EL-Tx
 */
import java.util.Random;

public class NARORainfall {

    public static void main(String[] args) {

        Random rand = new Random();

        int[] rainfall = new int[30];

        int total = 0;
        int wetDays = 0;

        // Generate 30 random daily rainfall readings (0–60 mm)
        for (int i = 0; i < rainfall.length; i++) {

            rainfall[i] = rand.nextInt(61); // Generates values from 0 to 60

            total += rainfall[i];

            if (rainfall[i] > 30) {
                wetDays++;
            }
        }

        double average = (double) total / rainfall.length;

        System.out.println("Total Monthly Rainfall = " + total + " mm");
        System.out.println("Average Monthly Rainfall = " + average + " mm");
        System.out.println("Number of Wet Days = " + wetDays);

        if (total <= 300) {
            System.out.println("Month Classification: Dry");
        } else if (total < 600) {
            System.out.println("Month Classification: Normal");
        } else {
            System.out.println("Month Classification: Flood-risk");
        }
    }
}
