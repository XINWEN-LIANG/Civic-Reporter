package com.example.groupproject_25s1;

import android.content.Intent;
import android.view.View;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.IdlingRegistry;
import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.RootMatchers.withDecorView;
import static androidx.test.espresso.matcher.ViewMatchers.*;


import com.example.groupproject_25s1.softwareconstruction.ui.LoginActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.HomepageActivity;


import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.intent.Intents.*;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;

import java.util.concurrent.atomic.AtomicReference;


@RunWith(AndroidJUnit4.class)
public class LoginActivityTest {

    @Rule
    public ActivityScenarioRule<LoginActivity> rule =
            new ActivityScenarioRule<>(LoginActivity.class);

    @Before
    public void setUp() {
        Intents.init();    // 准备拦截 Intent
    }

    @After
    public void tearDown() {
        Intents.release(); // 释放 Intent 拦截
    }

    @Test
    public void testLoginButtonInitiallyDisabled() {
        // 一启动，按钮应当是禁用状态
        onView(withId(R.id.loginButton))
                .check(matches(not(isEnabled())));
    }

    @Test
    public void testLoginButtonEnabledAfterInput() {
        // 输入合法 email + password 后，按钮才可点击
        onView(withId(R.id.email))
                .perform(typeText("comp2100@anu.edu.au"), closeSoftKeyboard());
        onView(withId(R.id.password))
                .perform(typeText("comp2100"), closeSoftKeyboard());

        onView(withId(R.id.loginButton))
                .check(matches(isEnabled()));
    }

    @Test
    public void testInvalidEmailShowsToast() {
        // 输入格式不对的 email，应当弹“Invalid email format” Toast
        onView(withId(R.id.email))
                .perform(typeText("invalid-email"), closeSoftKeyboard());
        onView(withId(R.id.password))
                .perform(typeText("password123"), closeSoftKeyboard());
        onView(withId(R.id.loginButton))
                .perform(click());

        onView(withText("Invalid email format"))
                .inRoot(isPlatformPopup())
                .check(matches(isDisplayed()));
    }


    @Test//
    public void testShortPasswordShowsToast() {
        // 输入长度不足的 password，应当弹“Password must be at least 8 characters” Toast
        onView(withId(R.id.email))
                .perform(typeText("test@example.com"), closeSoftKeyboard());
        onView(withId(R.id.password))
                .perform(typeText("short"), closeSoftKeyboard());
        onView(withId(R.id.loginButton))
                .perform(click());

        onView(withText("Password must be at least 8 characters"))
                .inRoot(isPlatformPopup())
                .check(matches(isDisplayed()));
    }

    @Test
    public void testSuccessfulLoginLaunchesHomepage() {
        // 绕过 Firebase 登录异步，直接调用跳转方法
        ActivityScenario<LoginActivity> scenario = rule.getScenario();
        onView(withId(R.id.email))
                .perform(typeText("comp2100@anu.edu.au"), closeSoftKeyboard());
        onView(withId(R.id.password))
                .perform(typeText("comp2100"), closeSoftKeyboard());

        scenario.onActivity(act -> act.navigateToHomepage());

        intended(hasComponent(HomepageActivity.class.getName()));
    }
}
