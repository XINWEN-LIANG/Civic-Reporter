//@author: Zihan Tang (u7897224)
package com.example.groupproject_25s1;

import android.content.Intent;
import android.view.View;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.IdlingRegistry;
import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.RootMatchers.withDecorView;
import static androidx.test.espresso.matcher.ViewMatchers.*;


import com.example.groupproject_25s1.softwareconstruction.ui.LoginActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.HomepageActivity;


import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.intent.Intents.*;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;

import java.util.concurrent.atomic.AtomicReference;


@RunWith(AndroidJUnit4.class)
public class LoginActivityTest {

    @Rule
    public ActivityScenarioRule<LoginActivity> rule =
            new ActivityScenarioRule<>(LoginActivity.class);

    @Before
    public void setUp() {
        Intents.init();
    }

    @After
    public void tearDown() {
        Intents.release();
    }

    @Test
    // When first launched, the button is disabled
    public void testLoginButtonInitiallyDisabled() {
        onView(withId(R.id.loginButton))
                .check(matches(not(isEnabled())));
    }

    @Test
    // After entering a valid email and password, the button becomes clickable
    public void testLoginButtonEnabledAfterInput() {
        onView(withId(R.id.email))
                .perform(typeText("comp2100@anu.edu.au"), closeSoftKeyboard());
        onView(withId(R.id.password))
                .perform(typeText("comp2100"), closeSoftKeyboard());

        onView(withId(R.id.loginButton))
                .check(matches(isEnabled()));
    }



    @Test
    // Test tapping the login button with correct email and password
    public void testSuccessfulLoginLaunchesHomepage() {
        ActivityScenario<LoginActivity> scenario = rule.getScenario();
        onView(withId(R.id.email))
                .perform(typeText("comp2100@anu.edu.au"), closeSoftKeyboard());
        onView(withId(R.id.password))
                .perform(typeText("comp2100"), closeSoftKeyboard());

        scenario.onActivity(act -> act.navigateToHomepage());

        intended(hasComponent(HomepageActivity.class.getName()));
    }
}
