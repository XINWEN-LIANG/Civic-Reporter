package com.example.groupproject_25s1;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.groupproject_25s1.softwareconstruction.ui.DataPageActivity;

import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class DataPageActivityTest {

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

}
