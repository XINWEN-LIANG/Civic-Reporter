package com.example.groupproject_25s1;

import static org.junit.Assert.*;

import com.example.groupproject_25s1.softwareconstruction.ui.logic.LoginManager;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class PasswordValidationTest {
    @Parameterized.Parameters(name = "\"{0}\" → valid? {1}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {"12345678",   true},
                {"password123",true},
                {"1234567",    false},  // too short
                {"",           false},
                {null,         false},
        });
    }

    private final String password;
    private final boolean expected;

    public PasswordValidationTest(String password, boolean expected) {
        this.password = password;
        this.expected = expected;
    }

    @Test
    public void testIsValidPassword() {
        assertEquals(expected, LoginManager.isValidPassword(password));
    }
}
