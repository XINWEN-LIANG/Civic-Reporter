package com.example.groupproject_25s1.softwareconstruction.ui.logic;

import android.content.Context;
import android.content.SharedPreferences;

public class UserSessionManager {
    // 单例实例
    private static UserSessionManager instance;

    // 用户会话数据
    private String currentUserEmail = null;
    private Context applicationContext;
    private static final String PREF_NAME = "UserSessionPref";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USER_EMAIL = "userEmail";

    // 私有构造函数
    private UserSessionManager(Context context) {
        this.applicationContext = context.getApplicationContext();
        loadUserSession();
    }

    // 获取单例实例的方法
    public static synchronized UserSessionManager getInstance(Context context) {
        if (instance == null) {
            instance = new UserSessionManager(context);
        }
        return instance;
    }

    // 从SharedPreferences加载会话
    private void loadUserSession() {
        SharedPreferences pref = applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        boolean isLoggedIn = pref.getBoolean(KEY_IS_LOGGED_IN, false);
        if (isLoggedIn) {
            currentUserEmail = pref.getString(KEY_USER_EMAIL, null);
        }
    }

    // 保存会话到SharedPreferences
    private void saveUserSession() {
        SharedPreferences pref = applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = pref.edit();

        editor.putBoolean(KEY_IS_LOGGED_IN, currentUserEmail != null);
        if (currentUserEmail != null) {
            editor.putString(KEY_USER_EMAIL, currentUserEmail);
        }

        editor.apply();
    }

    // login confirmation
    public boolean login(String email, String password) {
        // 使用原有的LoginManager进行验证
        if (LoginManager.authenticate(applicationContext, email, password)) {
            currentUserEmail = email;
            saveUserSession();
            return true;
        }
        return false;
    }

    // 直接设置用户登录状态（用于Firebase验证后使用）
    public void setLoggedIn(String email) {
        currentUserEmail = email;
        saveUserSession();
    }

    // 用户注销
    public void logout() {
        currentUserEmail = null;
        SharedPreferences pref = applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = pref.edit();
        editor.clear(); // 清除所有保存的会话数据
        editor.apply();
    }

    // 检查用户是否已登录
    public boolean isLoggedIn() {
        return currentUserEmail != null;
    }

    // 获取当前用户邮箱
    public String getCurrentUserEmail() {
        return currentUserEmail;
    }

    // 使用LoginManager的方法验证邮箱
    public boolean isValidEmail(String email) {
        return LoginManager.isValidEmail(email);
    }

    // 使用LoginManager的方法验证密码
    public boolean isValidPassword(String password) {
        return LoginManager.isValidPassword(password);
    }
}