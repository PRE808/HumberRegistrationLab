/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package humber.registration.lab;

import java.util.*;

/**
 *
 * @author priya
 */
public class Lab08PartA {
    
    public static void main(String[] args) {
        
        // Create Scanner and List to store student IDs
        Scanner scanner = new Scanner(System.in);
        List<Integer> studentIds = new ArrayList<>();
        
        // Prompt user to enter 10 student IDs
        System.out.println("Enter 10 student IDs:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter ID #" + (i + 1) + ": ");
            int id = scanner.nextInt();   // primitive int
            studentIds.add(id);           // autoboxing happens automatically
        }
        
        // Compute the sum of all IDs
        int sum = 0;
        for (Integer id : studentIds) {
            sum += id;   // unboxing Integer -> int
        }
        System.out.println("Sum of student IDs: " + sum);
        
        // Compare two Integer objects with value 128
        Integer a = 128;
        Integer b = 128;
        System.out.println("\nComparing 128:");
        System.out.println("Using == : " + (a == b));
        System.out.println("Using .equals(): " + a.equals(b));
        
        // Compare two Integer objects with value 42
        Integer x = 42;
        Integer y = 42;
        System.out.println("\nComparing 42:");
        System.out.println("Using == : " + (x == y));
        System.out.println("Using .equals(): " + x.equals(y));
        
        // Close Scanner
        scanner.close();
    }
}
