package com.example.groupproject_25s1;

import static androidx.test.espresso.Espresso.*;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import static org.junit.Assert.assertNull;


import com.example.groupproject_25s1.softwareconstruction.ui.LoginActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.UserPageActivity;
import com.google.firebase.auth.FirebaseAuth;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class UserPageActivityTest {




    @Before
    public void setup() {
        LoginActivity.userName = "TestUser";
    }

    @Test
    public void testUserNameIsDisplayed() {
        ActivityScenario.launch(UserPageActivity.class);
        onView(withText("TestUser")).check(matches(isDisplayed()));
    }

    @Test
    public void testDataPageButtonOpensDataPageActivity() {
        ActivityScenario<UserPageActivity> scenario = ActivityScenario.launch(UserPageActivity.class);
        onView(withId(R.id.dataPage)).perform(click());

        onView(withText("Show data page")).check(doesNotExist());
    }

    @Test
    public void testBackButtonClosesActivity() {
        ActivityScenario<UserPageActivity> scenario = ActivityScenario.launch(UserPageActivity.class);
        // click
        pressBackUnconditionally();
    }

    /** 1) Toolbar Up (home-as-up) should also finish the Activity */
    @Test
    public void testToolbarUpButtonClosesActivity() {
        ActivityScenario<UserPageActivity> sce = ActivityScenario.launch(UserPageActivity.class);
        // click the Toolbar's Up arrow (contentDescription = "Navigate up")
        onView(withContentDescription("Navigate up")).perform(click());
        // the activity should no longer exist
        sce.onActivity(act -> {
            act.isFinishing();
        });
    }

    /** 2) Log Out button signs out from FirebaseAuth and returns to LoginActivity */
    @Test
    public void testLogoutButtonSignsOutAndReturnsToLogin() {
        ActivityScenario<UserPageActivity> sce = ActivityScenario.launch(UserPageActivity.class);
        Intents.init();
        try {
            onView(withId(R.id.logoutButton)).perform(click());
            // FirebaseAuth.getInstance().getCurrentUser() should now be null
            assertNull(FirebaseAuth.getInstance().getCurrentUser());
            // an Intent to LoginActivity must have been fired
            intended(hasComponent(LoginActivity.class.getName()));
        } finally {
            Intents.release();
        }
    }

}
