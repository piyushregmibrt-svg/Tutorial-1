/*
File Name: Lab1.java
Student Name: Piyush Regmi
Student ID: 162875
Purpose: Demonstrates basic Java programming tasks including variable swapping,
         user input handling, loops, arrays, and summing values, following style conventions.
Date: 11 March 2026
*/

import java.util.Scanner;

public class Lab1 {

    // Task 1: Swap two string variables
    public static String[] swapStrings(String str1, String str2) {
        String temp = str1; 
        str1 = str2;         
        str2 = temp;         
        return new String[]{str1, str2}; 
    }

    // Task 2: Display numbers between two integers
    public static void displayNumbersBetween(int num1, int num2) {
        int start = Math.min(num1, num2); 
        int end = Math.max(num1, num2);  
        System.out.println("Numbers between " + start + " and " + end + ":");
        for (int i = start; i <= end; i++) {
            System.out.println(i);
        }
    }

    // Task 3: Sum up to 10 non-negative float values
    public static void sumFloatValues(Scanner sc) {
        final int MAX = 10;       
        final double STOP = -1.0; 
        double[] numbers = new double[MAX]; 
        int count = 0;             
        double sum = 0.0;          
        System.out.println("Enter up to 10 non-negative float values (-1.0 to stop):");
        while (count < MAX) {
            System.out.print("Enter value #" + (count + 1) + ": ");
            double entry = sc.nextDouble();
            if (entry == STOP) { 
                break;
            } else if (entry >= 0) { 
                numbers[count] = entry;
                sum += numbers[count];
                count++;
            } else { 
                System.out.println("Invalid input. Enter non-negative number or -1.0 to stop.");
            }
        }

        System.out.println("Sum of entered values: " + sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String stringA = "A";         
        String stringDollar = "$";    
        String[] swapped = swapStrings(stringA, stringDollar);
        stringA = swapped[0];
        stringDollar = swapped[1];
        System.out.println("After swapping:");
        System.out.println("stringA = " + stringA);
        System.out.println("stringDollar = " + stringDollar);
        System.out.print("Enter the first integer: ");
        int x = sc.nextInt();
        System.out.print("Enter the second integer: ");
        int y = sc.nextInt();
        displayNumbersBetween(x, y);
        sumFloatValues(sc);
        sc.close(); 
    }
}
