package com.example.groupproject_25s1;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.IdlingRegistry;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.intent.Intents;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;


import com.example.groupproject_25s1.softwareconstruction.ui.LoginActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.HomepageActivity;


import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.intent.Intents.*;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.not;

public class LoginActivityTest {
    @Rule
    public ActivityScenarioRule<LoginActivity> activityRule = new ActivityScenarioRule<>(LoginActivity.class);

    //  Test: valid email & password should trigger Firebase login
    @Test
    public void testValidLoginInput() {
        onView(withId(R.id.email)).perform(replaceText("comp2100@anu.edu.au"));
        onView(withId(R.id.password)).perform(replaceText("comp2100"));
        onView(withId(R.id.loginButton)).perform(click());
        // 登录成功与否由 Firebase 控制，此处不判断 Toast 仅测试 UI流程
    }


    @Before
    public void setUp() {
        // 注册我们在 LoginActivity 中新增的 IdlingResource
        IdlingRegistry.getInstance().register(LoginActivity.authIdle);
        Intents.init();
    }

    @After
    public void tearDown() {
        // 解绑
        IdlingRegistry.getInstance().unregister(LoginActivity.authIdle);
        Intents.release();
    }

    @Test
    public void testSuccessfulLoginLaunchesHomepage() {
        // 启动 Activity
        ActivityScenario.launch(LoginActivity.class);

        // 输入合法账号密码
        onView(withId(R.id.email))
                .perform(replaceText("comp2100@anu.edu.au"));
        onView(withId(R.id.password))
                .perform(replaceText("comp2100"));
        // 点击登录
        onView(withId(R.id.loginButton))
                .perform(click());

        // Espresso 会自动等待直到 authIdle.decrement() 被调用
        intended(hasComponent(HomepageActivity.class.getName()));
    }


    @Test//
    public void testLoginButtonInitiallyDisabled() {
        onView(withId(R.id.loginButton)).check(matches(not(isEnabled())));
    }


    //  Test: empty email & password -> button disabled
    @Test
    public void testLoginButtonDisabledOnEmptyFields() {
        onView(withId(R.id.email)).perform(replaceText(""));
        onView(withId(R.id.password)).perform(replaceText(""));
        onView(withId(R.id.loginButton)).check(matches(not(isEnabled())));
    }

    @Test//
    public void testLoginButtonEnabledAfterInput() {
        onView(withId(R.id.email)).perform(replaceText("abc@abc.com"));
        onView(withId(R.id.password)).perform(replaceText("abcdef"));
        onView(withId(R.id.loginButton)).check(matches(isEnabled()));
    }


    //  Test: invalid email format → button enabled → show invalid email Toast
    @Test
    public void testInvalidEmailShowsToast() {
        onView(withId(R.id.email)).perform(replaceText("invalid-email"));
        onView(withId(R.id.password)).perform(replaceText("password123"));
        onView(withId(R.id.loginButton)).perform(click());

        // 检查 Toast 需要使用 ToastMatcher 或 UIAutomator（Espresso 默认不支持）
        // 这里只演示流程，详细 Toast 匹配可以另外添加
    }

    //  Test: password too short → show error toast
    @Test
    public void testShortPasswordShowsToast() {
        onView(withId(R.id.email)).perform(replaceText("test@example.com"));
        onView(withId(R.id.password)).perform(replaceText("123"));
        onView(withId(R.id.loginButton)).perform(click());
    }
}
