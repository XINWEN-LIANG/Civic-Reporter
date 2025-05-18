//@author: Xinqi Li (u8158673)
package com.example.groupproject_25s1;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;


import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import com.example.groupproject_25s1.softwareconstruction.ui.UserPageActivity;
import com.google.firebase.auth.FirebaseAuth;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;


@RunWith(AndroidJUnit4.class)
@LargeTest
public class LogoutTest {
    @Before
    public void setUp() {
        FirebaseAuth.getInstance().signInAnonymously();
    }

    @Test
    //Test logout returns to login page
    public void logoutButton_redirectsToLoginActivity() {
        ActivityScenario.launch(UserPageActivity.class);

        onView(withId(R.id.logoutButton)).perform(click());

        onView(withId(R.id.email)).check(matches(isDisplayed()));
    }
}