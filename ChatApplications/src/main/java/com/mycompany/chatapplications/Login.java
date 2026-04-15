/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapplications;

  /**
 * Login.java
 * 
 * This class handles everything related to user accounts:
 * - Validating input (username, password, phone number)
 * - Registering users (storing their details)
 * - Logging them in (checking credentials)
 * 
 * @author Shamene Banze
 * @studentNumber ST10490052
 */
public class Login {
    
     // Variables to store user details after successful registration
    private String storedUsername;
    private String storedPassword;
    private String storedFirstName;
    private String storedLastName;
    private String storedPhoneNumber;

    /**
     * Constructor - runs when a new Login object is created
     * Sets all stored values to empty strings to avoid null errors
     */
    public Login() {
        this.storedUsername = "";
        this.storedPassword = "";
        this.storedFirstName = "";
        this.storedLastName = "";
        this.storedPhoneNumber = "";
    }

    /**
     * Validates username format
     * Rules: must contain underscore "_" AND be 5 characters or less
     * Example valid: "kyl_1"
     * Example invalid: "kyle" (no underscore), "kyle_12345" (too long)
     * 
     * @param username - the username to check
     * @return true if valid, false if invalid
     */
    public boolean checkUserName(String username) {
        // If nothing was entered, it's invalid
        if (username == null) {
            return false;
        }
        // Both conditions must be true: has underscore AND length <= 5
        return username.contains("_") && username.length() <= 5;
    }

    /**
     * Validates password strength
     * Rules:
     * 1. At least 8 characters long
     * 2. Contains at least one capital letter (A-Z)
     * 3. Contains at least one number (0-9)
     * 4. Contains at least one special character (! @ # $ % etc.)
     * 
     * @param password - the password to check
     * @return true if meets all requirements, false if not
     */
    public boolean checkPasswordComplexity(String password) {
        // Fail immediately if password is null or too short
        if (password == null || password.length() < 8) {
            return false;
        }

        // Track what we've found in the password
        boolean hasCapitalLetter = false;   // Found a capital letter?
        boolean hasNumberDigit = false;     // Found a number?
        boolean hasSpecialChar = false;     // Found a special character?

        // Loop through each character in the password one by one
        for (int i = 0; i < password.length(); i++) {
            char currentChar = password.charAt(i);

            // Check if current character is a capital letter
            if (Character.isUpperCase(currentChar)) {
                hasCapitalLetter = true;
            } 
            // Check if current character is a number
            else if (Character.isDigit(currentChar)) {
                hasNumberDigit = true;
            } 
            // Check if current character is special (not letter AND not number)
            else if (!Character.isLetterOrDigit(currentChar)) {
                hasSpecialChar = true;
            }
        }

        // Password is valid ONLY if ALL three requirements are met
        return hasCapitalLetter && hasNumberDigit && hasSpecialChar;
    }

    /**
     * Validates South African phone number using regular expression (regex)
     * Valid format: starts with +27, then exactly 9 more digits
     * Example valid: "+27831234567"
     * Example invalid: "0831234567" (missing +27)
     * 
     * Regex pattern breakdown:
     * ^         - Start of string
     * \\+27     - Must have +27
     * \\d{9}    - Exactly 9 digits
     * $         - End of string
     * 
     * Attribution: Standard SA phone number regex pattern - researched online
     * 
     * @param phoneNumber - the phone number to check
     * @return true if valid format, false if not
     */
    public boolean checkCellPhoneNumber(String phoneNumber) {
        // Nothing entered is automatically invalid
        if (phoneNumber == null) {
            return false;
        }
        // Check if phone number matches the required pattern
        return phoneNumber.matches("^\\+27\\d{9}$");
    }

    /**
     * Registers a new user - validates all fields and stores if valid
     * Checks in order: username, then password, then phone number
     * Returns success message only if ALL fields are valid
     * Returns specific error message if any field is invalid
     * 
     * @param username - user's chosen username
     * @param password - user's chosen password
     * @param firstName - user's first name
     * @param lastName - user's last name
     * @param phoneNumber - user's phone number
     * @return success message or specific error message
     */
    public String registerUser(String username, String password,
                               String firstName, String lastName, String phoneNumber) {

        // Check 1: Is username valid?
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }

        // Check 2: Is password strong enough?
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }

        // Check 3: Is phone number valid?
        if (!checkCellPhoneNumber(phoneNumber)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        // If all checks passed, save the user's details
        this.storedUsername = username;
        this.storedPassword = password;
        this.storedFirstName = firstName;
        this.storedLastName = lastName;
        this.storedPhoneNumber = phoneNumber;

        // Return success message with all three confirmations
        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.";
    }

    /**
     * Verifies login credentials against stored registration data
     * Both username AND password must match exactly
     * 
     * @param username - username entered during login
     * @param password - password entered during login
     * @return true if both match, false if either is wrong
     */
    public boolean loginUser(String username, String password) {
        // Compare entered values with stored values (both must match)
        return this.storedUsername.equals(username) && 
               this.storedPassword.equals(password);
    }

    /**
     * Returns appropriate message based on login result
     * Success: personalized welcome message with user's name
     * Failure: generic error message
     * 
     * @param isLoggedIn - true if login successful, false if failed
     * @return welcome message or error message
     */
    public String returnLoginStatus(boolean isLoggedIn) {
        if (isLoggedIn) {
            // Success! Use stored first and last names
            return "Welcome " + storedFirstName + ", " + storedLastName +
                   " it is great to see you again.";
        } else {
            // Failed login
            return "Username or password incorrect, please try again.";
        }
    }

    // ================================================================
    // GETTER METHODS - used by JUnit tests to verify stored values
    // These only return values, they don't modify anything
    // ================================================================
    
    public String getStoredUsername() { 
        return storedUsername; 
    }
    
    public String getStoredPassword() { 
        return storedPassword; 
    }
    
    public String getStoredFirstName() { 
        return storedFirstName; 
    }
    
    public String getStoredLastName() { 
        return storedLastName; 
    }
    
    public String getStoredPhoneNumber() { 
        return storedPhoneNumber; 
    }
}

