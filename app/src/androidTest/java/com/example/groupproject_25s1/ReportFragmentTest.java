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

    //  Fragment 启动是否成功
    @Test
    public void testFragmentLaunchesSuccessfully() {
        FragmentScenario.launchInContainer(ReportFragment.class);
    }

    //  检查基本 UI 元素是否可见
    @Test
    public void testUIComponentsDisplayed() {
        FragmentScenario.launchInContainer(ReportFragment.class);

        onView(withId(R.id.search_badge)).check(matches(isDisplayed()));
        onView(withId(R.id.search_button)).check(matches(isDisplayed()));
        onView(withId(R.id.list_view_problem1)).check(matches(isDisplayed()));
        onView(withId(R.id.location)).check(matches(isDisplayed()));
    }

    //  测试搜索功能是否正常工作
    @Test
    public void testSearchWithValidInputFiltersList() {
        FragmentScenario.launchInContainer(ReportFragment.class);

        onView(withId(R.id.search_badge)).perform(typeText("lamp"), closeSoftKeyboard());
        onView(withId(R.id.search_button)).perform(click());
        onView(withText("Submit lamp broken")).check(matches(isDisplayed()));
    }

    //  点击列表项但未设置 location 时不应崩溃
    @Test
    public void testSubmitProblemWithoutLocationDoesNotCrash() {
        // clear
        MapFragment.locationNow = "";
        MapFragment.latLng = null;

        FragmentScenario.launchInContainer(ReportFragment.class);

        onView(withId(R.id.search_badge)).perform(typeText(""), closeSoftKeyboard());
        onView(withId(R.id.search_button)).perform(click());

        onView(withText("Submit lamp broken")).perform(click());
    }

    //  流程测试：地图 → Report → 选择问题 → Track
    @Test
    public void testMapToReportTransition() {
        // location
        MapFragment.latLng = new LatLng(-35.2809, 149.1300);
        MapFragment.locationNow = "latitude: -35.2809   longtitude: 149.1300";

        ActivityScenario.launch(HomepageActivity.class);

        // To ReportFragment
        onView(withId(R.id.nav_report)).perform(click());

        onView(withId(R.id.list_view_problem1)).check(matches(isDisplayed()));
        onView(withId(R.id.location)).check(matches(withText(MapFragment.locationNow)));
    }



}
