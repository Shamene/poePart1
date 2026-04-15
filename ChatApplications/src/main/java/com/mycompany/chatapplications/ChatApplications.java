/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatapplications;

import java.util.Scanner;

/**
 * Main program for Registration and Login System - Part 1
 * 
 * This program handles user registration and login.
 * No menu options - goes straight to registration, then login.
 * Both registration and login use do-while loops for retries.
 * 
 * @author Shamene Banze
 * @studentNumber ST10490052
 */
public class ChatApplications {
    
    // Main method - program starts here
    public static void main(String[] args) {
        
        // Create Scanner object to read what user types on keyboard
        Scanner keyboard = new Scanner(System.in);
        
        // Create Login object to handle all validation and storage
        Login authSystem = new Login();
        
        // Display welcome banner at the top
        System.out.println("==================================================");
        System.out.println("   WELCOME TO REGISTRATION & LOGIN SYSTEM");
        System.out.println("==================================================");
        
        // ================================================================
        // REGISTRATION SECTION - do-while loop repeats until ALL fields valid
        // ================================================================
        
        boolean isRegistered = false;      // Becomes true when registration complete
        String signupResult = "";          // Stores success or error message
        
        do {
            System.out.println("\n--- REGISTRATION ---");
            
            // Get username from user
            System.out.print("Enter username (must contain '_' and be 5 characters or less): ");
            String userName = keyboard.nextLine();
            
            // Get password from user
            System.out.print("Enter password (at least 8 characters, 1 capital, 1 number, 1 special): ");
            String passWord = keyboard.nextLine();
            
            // Get first name from user
            System.out.print("Enter first name: ");
            String firstName = keyboard.nextLine();
            
            // Get last name from user
            System.out.print("Enter last name: ");
            String lastName = keyboard.nextLine();
            
            // Get phone number from user
            System.out.print("Enter South African cell phone number (e.g., +27831234567): ");
            String phoneNum = keyboard.nextLine();
            
            // Call registerUser method to validate and save
            signupResult = authSystem.registerUser(userName, passWord, 
                                                    firstName, lastName, 
                                                    phoneNum);
            
            // Display the result (success or error message)
            System.out.println("\n" + signupResult);
            
            // Verify ALL three success messages are present
            if (signupResult.contains("Username successfully captured") &&
                signupResult.contains("Password successfully captured") &&
                signupResult.contains("Cell phone number successfully added")) {
                isRegistered = true;    // Exit the registration loop
            } else {
                System.out.println("\nRegistration failed. Please try again.\n");
            }
            
        } while (!isRegistered);   // Keep looping until registration succeeds
        
        // Registration complete message
        System.out.println("\nRegistration complete! Now please log in.\n");
        
        // ================================================================
        // LOGIN SECTION - do-while loop repeats until correct credentials
        // ================================================================
        
        boolean isLoggedIn = false;      // Becomes true when login successful
        
        do {
            System.out.println("--- LOGIN ---");
            
            // Get username for login
            System.out.print("Enter username: ");
            String loginUser = keyboard.nextLine();
            
            // Get password for login
            System.out.print("Enter password: ");
            String loginPass = keyboard.nextLine();
            
            // Check if credentials match stored values
            boolean authSuccess = authSystem.loginUser(loginUser, loginPass);
            
            // Get appropriate message based on login result
            String authMessage = authSystem.returnLoginStatus(authSuccess);
            System.out.println(authMessage);
            
            if (authSuccess) {
                isLoggedIn = true;     // Exit the login loop
                System.out.println("\nLogin successful! Thank you for using the system.");
            } else {
                System.out.println("Please try again.\n");
            }
            
        } while (!isLoggedIn);    // Keep looping until login succeeds
        
        // Thank you message at the end
        System.out.println("\n==================================================");
        System.out.println("      THANK YOU FOR USING OUR SYSTEM!");
        System.out.println("==================================================");
        
        // Close scanner to free up resources
        keyboard.close();
    }
}
