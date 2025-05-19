//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.logic;

import android.content.Context;
import android.content.SharedPreferences;


// Singleton pattern: ensures only one instance of UserSessionManager exists across the application
public class UserSessionManager {
    /**
     * Singleton pattern: ensures only one instance of UserSessionManager exists across the application
     * Stores and manages the current user's login session using SharedPreferences.
     */
    private static UserSessionManager instance;

    private String currentUserEmail = null;
    private final Context applicationContext;
    private static final String PREF_NAME = "UserSessionPref";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USER_EMAIL = "userEmail";

    private UserSessionManager(Context context) {
        this.applicationContext = context.getApplicationContext();
        loadUserSession();
    }

    public static synchronized UserSessionManager getInstance(Context context) {
        if (instance == null) {
            instance = new UserSessionManager(context);
        }
        return instance;
    }

    private void loadUserSession() {
        SharedPreferences pref = applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        boolean isLoggedIn = pref.getBoolean(KEY_IS_LOGGED_IN, false);
        if (isLoggedIn) {
            currentUserEmail = pref.getString(KEY_USER_EMAIL, null);
        }
    }

    private void saveUserSession() {
        SharedPreferences pref = applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = pref.edit();

        editor.putBoolean(KEY_IS_LOGGED_IN, currentUserEmail != null);
        if (currentUserEmail != null) {
            editor.putString(KEY_USER_EMAIL, currentUserEmail);
        }

        editor.apply();
    }

    public boolean login(String email, String password) {
        if (LoginManager.authenticate(applicationContext, email, password)) {
            currentUserEmail = email;
            saveUserSession();
            return true;
        }
        return false;
    }

    public void logout() {
        currentUserEmail = null;
        saveUserSession();
    }

    public boolean isLoggedIn() {
        return currentUserEmail != null;
    }

    public String getCurrentUserEmail() {
        return currentUserEmail;
    }

    public boolean isValidEmail(String email) {
        return LoginManager.isValidEmail(email);
    }

    public boolean isValidPassword(String password) {
        return LoginManager.isValidPassword(password);
    }
}