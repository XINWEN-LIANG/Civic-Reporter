package com.example.groupproject_25s1;

import android.os.Bundle;

import androidx.fragment.app.testing.FragmentScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.groupproject_25s1.softwareconstruction.ui.fragments.MapFragment;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.TrackFragment;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.ArrayList;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static org.hamcrest.Matchers.not;

@RunWith(AndroidJUnit4.class)
public class TrackFragmentTest {

    @Before
    public void setup() {
        // Ensure that the list is cleared before each test to avoid data interference
        TrackFragment.listOfProblem.clear();
        MapFragment.listOfLocationOfPlace = new ArrayList<>();
    }

    @Test
    //Ensure the fragment inflates properly and the root view is displayed
    public void testFragmentLaunchesSuccessfully() {
        FragmentScenario.launchInContainer(TrackFragment.class);
    }

    @Test
    // Verify that the EmptyView is shown and the list is hidden when there's no data
    public void testEmptyListShowsReminder() {
        FragmentScenario.launchInContainer(TrackFragment.class);

        // Empty
        onView(withId(R.id.textToRemind))
                .check(matches(isDisplayed()));
    }


    @Test
// Prepare a sample ProblemProgress item and check that it renders correctly
    public void testNonEmptyListHidesReminderAndShowsContent() {
        ProblemProgress problem = new ProblemProgress("Test Problem", R.drawable.ic_launcher_foreground);
        problem.setSolvedProgress(50);
        TrackFragment.listOfProblem.add(problem);

        // Add a place
        MapFragment.listOfLocationOfPlace.add("Test Place");

        FragmentScenario.launchInContainer(TrackFragment.class);

        onView(withId(R.id.textToRemind))
                .check(matches(not(isDisplayed())));

        onView(withText("Test Problem under processing"))
                .check(matches(isDisplayed()));

        onView(withText("Test Place"))
                .check(matches(isDisplayed()));
    }

}

