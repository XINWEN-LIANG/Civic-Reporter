package com.example.groupproject_25s1;


import android.content.Context;

import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.groupproject_25s1.softwareconstruction.ui.logic.LoginManager;
import static androidx.test.platform.app.InstrumentationRegistry.getInstrumentation;
import static org.junit.Assert.assertTrue;


import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class LoginManagerTest {

    //  Test: valid and invalid email formats
    @Test
    public void testValidEmail() {
        assertTrue(LoginManager.isValidEmail("test@example.com"));
        assertTrue(LoginManager.isValidEmail("comp2100@anu.edu.au"));
        assertFalse(LoginManager.isValidEmail("invalid-email"));
        assertFalse(LoginManager.isValidEmail("abc@.com"));
        assertFalse(LoginManager.isValidEmail(""));
        assertFalse(LoginManager.isValidEmail(null));
    }

    //  Test: valid and invalid password lengths
    @Test
    public void testValidPassword() {
        assertTrue(LoginManager.isValidPassword("123456"));
        assertTrue(LoginManager.isValidPassword("password123"));
        assertFalse(LoginManager.isValidPassword("12345")); // too short
        assertFalse(LoginManager.isValidPassword(""));
        assertFalse(LoginManager.isValidPassword(null));
    }

    //  Test: authenticate using real users.txt from assets
    @Test
    public void testAuthenticationWithValidUser() {
        Context context = getInstrumentation().getTargetContext();
        assertTrue(LoginManager.authenticate(context, "comp2100@anu.edu.au", "comp2100"));
    }


    @Test
    public void testAuthenticationWithWrongPassword() {
        Context context = getInstrumentation().getTargetContext();
        assertFalse(LoginManager.authenticate(context, "comp2100@anu.edu.au", "wrong"));
    }

    @Test
    public void testAuthenticationWithUnknownUser() {
        Context context = getInstrumentation().getTargetContext();
        assertFalse(LoginManager.authenticate(context, "unknown@anu.edu.au", "whatever"));
    }

}
