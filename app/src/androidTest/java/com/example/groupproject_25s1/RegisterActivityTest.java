//@author: Xinqi Li (u8158673)
package com.example.groupproject_25s1;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import com.example.groupproject_25s1.softwareconstruction.ui.RegisterActivity;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isEnabled;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static org.hamcrest.Matchers.not;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class RegisterActivityTest {

    @Before
    public void setUp() {
        ActivityScenario.launch(RegisterActivity.class);
    }

    @Test
    //Test that the button is in the correct initial state when the screen loads
    public void testInitialButtonState() {
        onView(withId(R.id.register_button)).check(matches(not(isEnabled())));
    }

    @Test
    // empty account register
    public void testEmptyFields() {
        onView(withId(R.id.register_email)).perform(replaceText(""));
        onView(withId(R.id.register_password)).perform(replaceText(""));
        onView(withId(R.id.register_confirm_password)).perform(replaceText(""));
        onView(withId(R.id.register_button)).check(matches(not(isEnabled())));
    }

    @Test
    // Password miss match
    public void testPasswordMismatch() {
        onView(withId(R.id.register_email)).perform(replaceText("test@example.com"));
        onView(withId(R.id.register_password)).perform(replaceText("password123"));
        onView(withId(R.id.register_confirm_password)).perform(replaceText("different"));
        onView(withId(R.id.register_button)).check(matches(not(isEnabled())));
    }

    @Test
    // Test whether the loading progress bar shows and hides correctly
    public void testLoadingProgressBarVisibility() {
        onView(withId(R.id.register_email)).perform(replaceText("test123@example.com"));
        onView(withId(R.id.register_password)).perform(replaceText("password123"));
        onView(withId(R.id.register_confirm_password)).perform(replaceText("password123"));
        onView(withId(R.id.register_button)).perform(click());
        onView(withId(R.id.register_loading)).check(matches(isDisplayed()));
    }
}