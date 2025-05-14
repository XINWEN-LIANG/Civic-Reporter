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
    // 确保 fragment 能正常 inflate 并显示根视图
    public void testFragmentLaunchesSuccessfully() {
        FragmentScenario.launchInContainer(TrackFragment.class);
    }

    @Test
    // 验证空数据时 EmptyView 会出现且列表隐藏
    public void testEmptyListShowsReminder() {
        FragmentScenario.launchInContainer(TrackFragment.class);

        // Empty
        onView(withId(R.id.textToRemind))
                .check(matches(isDisplayed()));
    }

    @Test
    //准备一条 ProblemProgress，断言 EmptyView 隐藏且行项目正确渲染。
    public void testNonEmptyListHidesReminderAndShowsContent() {
        ProblemProgress problem = new ProblemProgress("Test Problem", R.drawable.ic_launcher_foreground);
        problem.setSolvedProgress(50);
        TrackFragment.listOfProblem.add(problem);

        // Add a place to the corresponding position
        MapFragment.listOfLocationOfPlace.add("Test Place");

        FragmentScenario.launchInContainer(TrackFragment.class);

        //Not empty
        onView(withId(R.id.textToRemind))
                .check(matches(not(isDisplayed())));

        onView(withText("Test Problem"))
                .check(matches(isDisplayed()));

        onView(withText("Test Place"))
                .check(matches(isDisplayed()));
    }
}

