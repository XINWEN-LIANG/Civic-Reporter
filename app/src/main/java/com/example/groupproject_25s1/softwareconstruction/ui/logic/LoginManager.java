//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.logic;

import android.content.Context;
import androidx.annotation.Nullable;
import android.util.Patterns;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;

public class LoginManager {

    private static HashMap<String, String> userMap = new HashMap<>();

    public static void loadUsersFromFile(Context context) {
        if (!userMap.isEmpty()) return;

        try {
            InputStream is = context.getAssets().open("users.txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.trim().split(",");
                if (parts.length == 2) {
                    String email = parts[0].trim();
                    String password = parts[1].trim();
                    userMap.put(email, password);
                }
            }
            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isValidEmail(String email) {
        return email != null && android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    public static boolean authenticate(Context context, String email, String password) {
        loadUsersFromFile(context);  // 确保用户数据已加载
        return userMap.containsKey(email) && userMap.get(email).equals(password);
    }

}
