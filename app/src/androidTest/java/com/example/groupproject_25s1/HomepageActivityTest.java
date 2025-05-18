//@author: Zihan Tang (u7897224)
package com.example.groupproject_25s1;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.openActionBarOverflowOrOptionsMenu;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.hasChildCount;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isSelected;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.matcher.ViewMatchers.isChecked;
import static androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA;
import static androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom;
import static org.hamcrest.Matchers.allOf;

import android.content.Context;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.groupproject_25s1.R;

import com.example.groupproject_25s1.softwareconstruction.ui.HomepageActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.UserPageActivity;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;


import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;


public class HomepageActivityTest {
    @Rule
    public ActivityScenarioRule<HomepageActivity> activityRule =
            new ActivityScenarioRule<>(HomepageActivity.class);

    @Before
    public void setUp() {
        Intents.init();
    }

    @After
    public void tearDown() {
        Intents.release();
    }

    //After launch, the app loads MapFragment (Home) by default
    @Test
    public void testInitialFragmentIsMap() {
        onView(withId(R.id.map)).check(matches(isDisplayed()));
        onView(withText("Home")).check(matches(isDisplayed()));
    }

    // Tap the bottom nav "Report" to switch to ReportFragment
    @Test
    public void testNavigateToReport() {
        onView(withId(R.id.nav_report)).perform(click());
        onView(withId(R.id.search_button)).check(matches(isDisplayed()));
    }

    // Tap "Map" to switch back to MapFragment
    @Test
    public void testNavigateToMap() {
        onView(withId(R.id.nav_map)).perform(click());
        onView(withId(R.id.map)).check(matches(isDisplayed()));
    }


    // Tap "Track" to switch to TrackFragment
    @Test
    public void testNavigateToTrack() {
        onView(withId(R.id.nav_track)).perform(click());
        onView(withId(R.id.textToRemind)).check(matches(isDisplayed()));
    }


    //Tap "Home" again to return to MapFragment
    @Test
    public void testNavigateBackToMap() {
        onView(withId(R.id.nav_track)).perform(click());
        onView(withId(R.id.nav_map)).perform(click());
        onView(withText("Home")).check(matches(isDisplayed()));
        onView(withId(R.id.map)).check(matches(isDisplayed()));
    }

    // Tap the user icon at the top right of the toolbar to launch UserPageActivity
    @Test
    public void testUserIconOpensUserPage() {
        onView(withId(R.id.action_user)).perform(click());
        intended(hasComponent(UserPageActivity.class.getName()));
    }

    @Test
    public void testBottomNavItemCount() {
        onView(allOf(
                isAssignableFrom(BottomNavigationMenuView.class),
                isDescendantOfA(withId(R.id.bottom_navigation))
        )).check(matches(hasChildCount(3)));
    }


    private void assertToolbarTitle(String title) {
        onView(allOf(
                withText(title),
                isDescendantOfA(withId(R.id.toolbar_of_usericon))
        )).check(matches(isDisplayed()));
    }

    @Test
    public void testToolbarTitleChanges() {
        onView(withId(R.id.nav_report)).perform(click());
        assertToolbarTitle("Report");
        onView(withId(R.id.nav_track)).perform(click());
        assertToolbarTitle("Track");
        onView(withId(R.id.nav_map)).perform(click());
        assertToolbarTitle("Home");
    }

    // ReportFragment
    /*
    @Test
    public void testReportSearchFlow() {
        onView(withId(R.id.nav_report)).perform(click());
        onView(withId(R.id.search_input))
                .perform(typeText("park"), closeSoftKeyboard());
        onView(withId(R.id.search_button)).perform(click());
        onView(withId(R.id.recycler_view_report_results))
                .check(matches(isDisplayed()));
    }*/


}
