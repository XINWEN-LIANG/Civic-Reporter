package com.example.groupproject_25s1;

import android.content.Intent;

import androidx.fragment.app.testing.FragmentScenario;
import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.groupproject_25s1.softwareconstruction.ui.HomepageActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.MapFragment;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ReportFragment;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.TrackFragment;
import com.google.android.gms.maps.model.LatLng;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static org.hamcrest.Matchers.anything;

@RunWith(AndroidJUnit4.class)
public class ReportFragmentTest {

    @Before
    public void setup() {
        MapFragment.latLng = new LatLng(-35.2809, 149.1300);
        MapFragment.locationNow = "latitude: -35.2809   longtitude: 149.1300";
        MapFragment.listOfBlueMarkerLatin.clear();
        TrackFragment.listOfProblem.clear();
    }

    @After
    public void teardown() {
        MapFragment.latLng = null;
        MapFragment.locationNow = "";
        TrackFragment.listOfProblem.clear();
    }

    // Check if the Fragment launches successfully
    @Test
    public void testFragmentLaunchesSuccessfully() {
        FragmentScenario.launchInContainer(ReportFragment.class);
    }

    // Verify that basic UI elements are visible
    @Test
    public void testUIComponentsDisplayed() {
        FragmentScenario.launchInContainer(ReportFragment.class);

        onView(withId(R.id.search_badge)).check(matches(isDisplayed()));
        onView(withId(R.id.search_button)).check(matches(isDisplayed()));
        onView(withId(R.id.list_view_problem1)).check(matches(isDisplayed()));
        onView(withId(R.id.location)).check(matches(isDisplayed()));
    }

    // Test whether the search function works as expected
    @Test
    public void testSearchWithValidInputFiltersList() {
        FragmentScenario.launchInContainer(ReportFragment.class);

        onView(withId(R.id.search_badge)).perform(typeText("lamp"), closeSoftKeyboard());
        onView(withId(R.id.search_button)).perform(click());
        onView(withText("Submit lamp broken")).check(matches(isDisplayed()));
    }



    // Flow test: Map → Report → Select an issue → Track
    @Test
    public void testMapToReportTransition() {
        // location
        MapFragment.latLng = new LatLng(-35.2809, 149.1300);
        MapFragment.locationNow = "latitude: -35.2809   longtitude: 149.1300";

        ActivityScenario.launch(HomepageActivity.class);

        onView(withId(R.id.nav_report)).perform(click());

        onView(withId(R.id.list_view_problem1)).check(matches(isDisplayed()));
        onView(withId(R.id.location)).check(matches(withText(MapFragment.locationNow)));
    }



}
