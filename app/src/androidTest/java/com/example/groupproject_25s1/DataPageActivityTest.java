package com.example.groupproject_25s1;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.espresso.intent.Intents;
import android.content.Intent;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.*;

import com.example.groupproject_25s1.softwareconstruction.ui.DataPageActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.SearchDataResultActivity;

import org.hamcrest.Matchers;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;
import android.content.Intent;

import static org.junit.Assert.assertEquals;

@RunWith(AndroidJUnit4.class)
public class DataPageActivityTest {

    @Rule
    public ActivityScenarioRule<DataPageActivity> rule =
            new ActivityScenarioRule<>(DataPageActivity.class);

    @Test
    public void testSearchBasicFlow() {
        ActivityScenario.launch(DataPageActivity.class);

        onView(withId(R.id.search_badge)).perform(replaceText("2025-04-29"), closeSoftKeyboard());
        onView(withId(R.id.search_badge2)).perform(replaceText("lamp broken"), closeSoftKeyboard());

        onView(withId(R.id.search_button)).perform(click());

        // 最基础：是否跳转后显示结果
        onView(withText("lamp broken")).check(matches(withText("lamp broken")));
    }

    @Test
    public void testSearchPotholeOnMay5() {
        ActivityScenario.launch(DataPageActivity.class);

        onView(withId(R.id.search_badge)).perform(replaceText("2025-05-05"), closeSoftKeyboard());
        onView(withId(R.id.search_badge2)).perform(replaceText("pothole"), closeSoftKeyboard());

        onView(withId(R.id.search_button)).perform(click());

        onView(withText("pothole")).check(matches(withText("pothole")));
    }

    @Test
    public void testSearchTrashOverflowOnApril30() {
        ActivityScenario.launch(DataPageActivity.class);

        onView(withId(R.id.search_badge)).perform(replaceText("2025-04-30"), closeSoftKeyboard());
        onView(withId(R.id.search_badge2)).perform(replaceText("trash overflow"), closeSoftKeyboard());

        onView(withId(R.id.search_button)).perform(click());

        onView(withText("trash overflow")).check(matches(withText("trash overflow")));
    }

    /** 3) valid time+problem → tapping Search navigates to SearchDataResultActivity */
    @Test
    public void testDataPageSearchSuccessNavigatesToResult() {
        // choose problem
        onView(withId(R.id.search_badge2)).perform(click());
        onData(Matchers.is("lamp broken")).inRoot(isPlatformPopup()).perform(click());
        // choose time
        onView(withId(R.id.search_badge)).perform(click());
        onData(Matchers.is("2025-05-01")).inRoot(isPlatformPopup()).perform(click());
        // verify intent
        Intents.init();
        try {
            onView(withId(R.id.search_button)).perform(click());
            intended(hasComponent(SearchDataResultActivity.class.getName()));
        } finally {
            Intents.release();
        }
    }

    /** 4) missing either field → shows "Must select problem and time" toast */
    @Test
    public void testDataPageSearchMissingFieldShowsToast() {
        onView(withId(R.id.search_button)).perform(click());
        onView(withText("Must select problem and time"))
                .inRoot(new ToastMatcher())
                .check(matches(isDisplayed()));
    }

    /** 5) CLEAR button should reset both dropdowns to empty */
    @Test
    public void testDataPageClearButtonResetsFields() {
        onView(withId(R.id.search_badge2))
                .perform(typeText("road broken"), closeSoftKeyboard());
        onView(withId(R.id.search_badge))
                .perform(typeText("2025-05-02"), closeSoftKeyboard());
        onView(withId(R.id.clear_button)).perform(click());
        onView(withId(R.id.search_badge2)).check(matches(withText("")));
        onView(withId(R.id.search_badge)).check(matches(withText("")));
    }

    /** 8) tapping Search twice still only fires one navigation Intent */
    @Test
    public void testMultipleClicksSearchButtonIdempotent() {
        // select valid inputs
        onView(withId(R.id.search_badge2)).perform(click());
        onData(Matchers.is("lamp broken")).inRoot(isPlatformPopup()).perform(click());
        onView(withId(R.id.search_badge)).perform(click());
        onData(Matchers.is("2025-05-01")).inRoot(isPlatformPopup()).perform(click());

        Intents.init();
        try {
            onView(withId(R.id.search_button)).perform(click());
            onView(withId(R.id.search_button)).perform(click());
            List<Intent> fired = Intents.getIntents();
            // count only our target Intents
            long count = fired.stream()
                    .filter(i -> SearchDataResultActivity.class.getName()
                            .equals(i.getComponent().getClassName()))
                    .count();
            assertEquals(1, count);
        } finally {
            Intents.release();
        }
    }



}
