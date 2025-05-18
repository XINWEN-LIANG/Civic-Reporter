//@author: Zihan Tang (u7897224)
package com.example.groupproject_25s1;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import android.view.View;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.groupproject_25s1.softwareconstruction.ui.HomepageActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.MapFragment;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeMatcher;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class MapFragmentTest {

    public static GoogleMap.OnInfoWindowClickListener infoWindowClickListener;


    @Rule
    public ActivityScenarioRule<HomepageActivity> activityRule =
            new ActivityScenarioRule<>(HomepageActivity.class);




    //Matcher to assert selected item on BottomNavigationView
    private static Matcher<View> hasSelectedItemId(final int itemId) {
        return new TypeSafeMatcher<View>() {
            @Override
            protected boolean matchesSafely(View view) {
                return (view instanceof BottomNavigationView)
                        && ((BottomNavigationView) view).getSelectedItemId() == itemId;
            }

            @Override
            public void describeTo(Description description) {
                description.appendText("BottomNavigationView selected item id = " + itemId);
            }
        };
    }


    @Test
    //test the Google Map should be visible on launch
    public void testMapFragmentLoads() {
        onView(withId(R.id.map)).check(matches(isDisplayed()));
    }



    @Test
    //test one tap on the map should add a red marker
    public void testMapClickAddsMarker() {
        onView(withId(R.id.map)).perform(click());
        activityRule.getScenario().onActivity(activity -> {
            Marker marker = MapFragment.currentMarker;
            assertNotNull(marker);
            assertNotNull(marker.getPosition());
        });
    }



    @Test
    //test showInfoWindow() should display an InfoWindow with the correct title
    public void testMarkerShowsInfoWindow() {
        onView(withId(R.id.map)).perform(click());
        activityRule.getScenario().onActivity(activity -> {
            Marker marker = MapFragment.currentMarker;
            assertNotNull(marker);
            marker.showInfoWindow();
            assertTrue(marker.isInfoWindowShown());
            assertEquals("Selected Location", marker.getTitle());
        });
    }

    @Test
    //Test that clicking the InfoWindow records the correct location
    public void testInfoWindowClickRecordsLocation() {

        activityRule.getScenario().onActivity(activity -> {
            MapFragment.currentMarker =MapFragment.map.addMarker(new MarkerOptions()
                    .position(new LatLng(-35.2809, 149.1300))
                    .title("Selected Location")
                    .draggable(true));

            Marker marker = MapFragment.currentMarker;
            assertNotNull(marker);

            assertNotNull(MapFragment.map);
            assertNotNull(MapFragment.infoWindowClickListener);

            MapFragment.infoWindowClickListener.onInfoWindowClick(marker);

            assertFalse(MapFragment.listOfLatinToRecord.isEmpty());
            LatLng last = MapFragment.listOfLatinToRecord.get(
                    MapFragment.listOfLatinToRecord.size() - 1);

            String expected = "latitude: " + last.latitude+"   " + "longitude: " + last.longitude;
            assertEquals(expected, MapFragment.locationNow);
        });
    }
}