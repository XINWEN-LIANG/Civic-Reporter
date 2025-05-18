//@author: Zihan Tang (u7897224)
package com.example.groupproject_25s1;

import android.content.Context;

import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.groupproject_25s1.softwareconstruction.ui.logic.LoginManager;
import static androidx.test.platform.app.InstrumentationRegistry.getInstrumentation;
import static org.junit.Assert.assertTrue;


import org.junit.Test;
import org.junit.runner.RunWith;

import org.junit.Test;
import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class LoginManageTest {


    @Test
    //  Test: valid and invalid email formats
    public void testEmail (){
        assertTrue(LoginManager.isValidEmail("test@example.com"));
        assertTrue(LoginManager.isValidEmail("comp2100@anu.edu.au"));
        assertFalse(LoginManager.isValidEmail("invalid-email"));
        assertFalse(LoginManager.isValidEmail("abc@.com"));
        assertFalse(LoginManager.isValidEmail(""));
        assertFalse(LoginManager.isValidEmail(null));
    }

    //  Test: password is at least 6 characters
    @Test
    public void testPassword(){
        assertTrue(LoginManager.isValidPassword("123456"));
        assertTrue(LoginManager.isValidPassword("password123"));
        assertFalse(LoginManager.isValidPassword("12345")); // too short
        assertFalse(LoginManager.isValidPassword(""));
        assertFalse(LoginManager.isValidPassword(null));
    }

    //  Test: login with correct email and password(1)
    @Test
    public void testAuthenticationWithValidUser1() {
        Context context = getInstrumentation().getTargetContext();
        assertTrue(LoginManager.authenticate(context, "comp2100@anu.edu.au", "comp2100"));
    }

    //  Test: login with correct email and password(2)
    @Test
    public void testAuthenticationWithValidUser2() {
        Context context = getInstrumentation().getTargetContext();
        assertTrue(LoginManager.authenticate(context, "comp6442@anu.edu.au", "comp6442"));
    }

    // Test: login with correct email but uncorrected password
    @Test
    public void testAuthenticationWithWrongPassword() {
        Context context = getInstrumentation().getTargetContext();
        assertFalse(LoginManager.authenticate(context, "comp2100@anu.edu.au", "comp6442"));
    }

    // Test: Test: login with uncorrected email and uncorrected password
    @Test
    public void testAuthenticationWithUnValidUser() {
        Context context = getInstrumentation().getTargetContext();
        assertFalse(LoginManager.authenticate(context, "comp2440@anu.edu.au", "comp2440"));
    }


}

