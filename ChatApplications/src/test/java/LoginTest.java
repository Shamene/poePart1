/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lab_services_student
 */


import com.mycompany.chatapplications.Login;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {
    
    private Login authTester;

    @BeforeEach
    public void setUp() {
        authTester = new Login();
    }

    @Test
    public void testCheckUserName_Valid() {
        boolean outcome = authTester.checkUserName("kyl_1");
        assertTrue(outcome);
    }

    @Test
    public void testCheckUserName_Invalid() {
        boolean outcome = authTester.checkUserName("kyle!!!!!!!");
        assertFalse(outcome);
    }

    @Test
    public void testCheckPasswordComplexity_Valid() {
        boolean outcome = authTester.checkPasswordComplexity("Ch&&sec@ke99!");
        assertTrue(outcome);
    }

    @Test
    public void testCheckPasswordComplexity_Invalid() {
        boolean outcome = authTester.checkPasswordComplexity("password");
        assertFalse(outcome);
    }

    @Test
    public void testCheckCellPhoneNumber_Valid() {
        boolean outcome = authTester.checkCellPhoneNumber("+27838968976");
        assertTrue(outcome);
    }

    @Test
    public void testCheckCellPhoneNumber_Invalid() {
        boolean outcome = authTester.checkCellPhoneNumber("08966553");
        assertFalse(outcome);
    }

    @Test
    public void testRegisterUser_Valid() {
        String outcome = authTester.registerUser("kyl_1", "Ch&&sec@ke99!", 
                                                  "John", "Doe", "+27838968976");
        assertTrue(outcome.contains("Username successfully captured"));
        assertTrue(outcome.contains("Password successfully captured"));
        assertTrue(outcome.contains("Cell phone number successfully added"));
    }

    @Test
    public void testRegisterUser_InvalidUsername() {
        String outcome = authTester.registerUser("kyle!!!!!!!", "Ch&&sec@ke99!", 
                                                  "John", "Doe", "+27838968976");
        assertEquals("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.", 
                     outcome);
    }

    @Test
    public void testRegisterUser_InvalidPassword() {
        String outcome = authTester.registerUser("kyl_1", "password", 
                                                  "John", "Doe", "+27838968976");
        assertEquals("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.", 
                     outcome);
    }

    @Test
    public void testRegisterUser_InvalidPhone() {
        String outcome = authTester.registerUser("kyl_1", "Ch&&sec@ke99!", 
                                                  "John", "Doe", "08966553");
        assertEquals("Cell phone number incorrectly formatted or does not contain international code.", 
                     outcome);
    }

    @Test
    public void testLoginUser_Successful() {
        authTester.registerUser("kyl_1", "Ch&&sec@ke99!", 
                                 "John", "Doe", "+27838968976");
        boolean outcome = authTester.loginUser("kyl_1", "Ch&&sec@ke99!");
        assertTrue(outcome);
    }

    @Test
    public void testLoginUser_Failed() {
        authTester.registerUser("kyl_1", "Ch&&sec@ke99!", 
                                 "John", "Doe", "+27838968976");
        boolean outcome = authTester.loginUser("kyl_1", "wrongpassword");
        assertFalse(outcome);
        outcome = authTester.loginUser("wronguser", "Ch&&sec@ke99!");
        assertFalse(outcome);
    }

    @Test
    public void testReturnLoginStatus_Success() {
        authTester.registerUser("kyl_1", "Ch&&sec@ke99!", 
                                 "John", "Doe", "+27838968976");
        String message = authTester.returnLoginStatus(true);
        assertEquals("Welcome John, Doe it is great to see you again.", message);
    }

    @Test
    public void testReturnLoginStatus_Failure() {
        String message = authTester.returnLoginStatus(false);
        assertEquals("Username or password incorrect, please try again.", message);
    }
}