package com.csc320.ct5;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
/**
* WeeklyTemperatures - A program to store and retrieve daily average
* temperatures for one week using two parallel ArrayLists.
*/
public class WeeklyTemperatures {
   // Constants
   private static final int    NUM_DAYS = 7;
   private static final double MIN_TEMP = -20.0;  // °F
   private static final double MAX_TEMP = 120.0;  // °F
   /**
    * Main method which executes the weekly temperature program
    */
   public static void main(String[] args) {
       ArrayList<String> days = new ArrayList<>();
       ArrayList<Double> temperatures = new ArrayList<>();


       String[] dayNames = {
           "Monday", "Tuesday", "Wednesday",
           "Thursday", "Friday", "Saturday", "Sunday"
       };


       // Populate both ArrayLists using a for-loop
       Random random = new Random();
       for (int i = 0; i < NUM_DAYS; i++) {
           days.add(dayNames[i]);
           double raw = MIN_TEMP + random.nextDouble() * (MAX_TEMP - MIN_TEMP);
           temperatures.add(Math.round(raw * 10.0) / 10.0);
       }
       Scanner scanner = new Scanner(System.in);
       String input = "";


       System.out.println("Enter a day of the week (e.g., Monday) for a daily average temperature.");
       System.out.println("Enter 'week' to view a list of average temperatures for every day of the week.");
       System.out.println("Enter 'quit' to exit the program.");
       System.out.println("======================================");


       // Main interaction loop — continues until user types 'quit'
       while (!input.equalsIgnoreCase("quit")) {
           System.out.print("\nEnter a day of the week, 'week' or 'quit': ");
           input = scanner.nextLine().trim();
           if (input.equalsIgnoreCase("quit")) {
               System.out.println("Exiting program. Goodbye!");
               break;
           }


           // Full week report branch
           if (input.equalsIgnoreCase("week")) {
               System.out.println("--- Weekly Temperature Report ---");
               System.out.printf("%-12s | %s%n", "Day", "Avg Temp (°F)");
               System.out.println("-------------+--------------");
               double weeklySum = 0;


               // For-loop iterates through all 7 days
               for (int i = 0; i < days.size(); i++) {
                   System.out.printf("%-12s | %.1f °F%n",
                           days.get(i), temperatures.get(i));
                   weeklySum += temperatures.get(i);
               }


               // Calculate weekly average
               double weeklyAverage = weeklySum / NUM_DAYS;
               System.out.println("-------------+--------------");
               System.out.printf("Weekly Average : %.1f °F%n", weeklyAverage);
           } else {
               // Single-day lookup
               boolean found = false;
               for (int i = 0; i < days.size(); i++) {
                   if (days.get(i).equalsIgnoreCase(input)) {
                       System.out.printf("Day: %-12s | Avg Temp: %.1f °F%n",
                               days.get(i), temperatures.get(i));
                       found = true;
                       break;
                   }
               }
               // Handle unrecognized input
               if (!found) {
                   System.out.println("Command not found. Please enter a valid day, 'week', or 'quit'.");
               }
           }
       }
       // Close scanner to release system resources
       scanner.close();
   }
}
