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
        // 初始化 Espresso-Intents，以便验证 Intent
        Intents.init();
    }

    @After
    public void tearDown() {
        // 释放 Espresso-Intents
        Intents.release();
    }

    /** 测试启动后默认加载 MapFragment（Home） */
    @Test
    public void testInitialFragmentIsMap() {
        // 地图视图应可见
        onView(withId(R.id.map)).check(matches(isDisplayed()));
        // 标题应为 "Home"
        onView(withText("Home")).check(matches(isDisplayed()));
    }

    /** 点击底部导航 “Report” 切换到 ReportFragment */
    @Test
    public void testNavigateToReport() {
        onView(withId(R.id.nav_report)).perform(click());
        // ReportFragment 中的搜索输入框或按钮
        onView(withId(R.id.search_button)).check(matches(isDisplayed()));
    }

    /** 点击底部导航 “Map” 切换到 MapFragment */
    @Test
    public void testNavigateToMap() {
        onView(withId(R.id.nav_map)).perform(click());
        // MapFragment 中唯一的地图容器
        onView(withId(R.id.map)).check(matches(isDisplayed()));
    }


    /** 点击底部导航 “Track” 切换到 TrackFragment */
    @Test
    public void testNavigateToTrack() {
        onView(withId(R.id.nav_track)).perform(click());
        // TrackFragment 中的列表
        onView(withId(R.id.textToRemind)).check(matches(isDisplayed()));
    }//here change

    /** 再次点击 “Home” 切换回 MapFragment */
    @Test
    public void testNavigateBackToMap() {
        // 先切换到 Track
        onView(withId(R.id.nav_track)).perform(click());
        // 再切换回 Home
        onView(withId(R.id.nav_map)).perform(click());
        onView(withText("Home")).check(matches(isDisplayed()));
        onView(withId(R.id.map)).check(matches(isDisplayed()));
    }

    /** 点击工具栏右上角用户图标，启动 UserPageActivity */
    @Test
    public void testUserIconOpensUserPage() {
        // 直接点击 action_user 按钮
        onView(withId(R.id.action_user)).perform(click());
        // 验证启动了 UserPageActivity
        intended(hasComponent(UserPageActivity.class.getName()));
    }

    @Test
    public void testBottomNavItemCount() {
        // 定位到 BottomNavigationMenuView，然后断言它有 3 个子 View
        onView(allOf(
                isAssignableFrom(BottomNavigationMenuView.class),
                isDescendantOfA(withId(R.id.bottom_navigation))
        )).check(matches(hasChildCount(3)));
    }


    //切到每个 Fragment 后，Toolbar 上的标题要跟菜单 label 保持一致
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

    //在 ReportFragment 输入框里输入文字，点击搜索按钮后可以观察到某个结果 View 被触发
    /*@Test
    public void testReportSearchFlow() {
        onView(withId(R.id.nav_report)).perform(click());
        onView(withId(R.id.search_input))
                .perform(typeText("park"), closeSoftKeyboard());
        onView(withId(R.id.search_button)).perform(click());
        // 比如搜索后会显示一个 RecyclerView
        onView(withId(R.id.recycler_view_report_results))
                .check(matches(isDisplayed()));
    }*/


}
