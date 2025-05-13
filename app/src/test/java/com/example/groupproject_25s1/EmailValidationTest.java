package com.example.groupproject_25s1;

import static org.junit.Assert.*;

import com.example.groupproject_25s1.softwareconstruction.ui.logic.LoginManager;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;


@RunWith(Parameterized.class)
public class EmailValidationTest {

    @Parameterized.Parameters(name = "{0} → valid? {1}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {"test@example.com",       true},
                {"comp2100@anu.edu.au",    true},
                {"invalid-email",          false},
                {"abc@.com",               false},
                {"",                       false},
                {null,                     false},
        });
    }

    private final String email;
    private final boolean expected;

    public EmailValidationTest(String email, boolean expected) {
        this.email = email;
        this.expected = expected;
    }

    @Test
    public void testIsValidEmail() {
        assertEquals(expected, LoginManager.isValidEmail(email));
    }
}
