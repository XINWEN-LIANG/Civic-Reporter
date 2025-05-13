package com.example.groupproject_25s1;

import static androidx.test.espresso.Espresso.*;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.groupproject_25s1.softwareconstruction.ui.LoginActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.UserPageActivity;

import org.junit.Before;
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

}
