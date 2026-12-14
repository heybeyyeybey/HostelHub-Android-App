package com.example.hostelhub.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.hostelhub.models.User;

public class SessionManager {

    private static final String PREF_NAME = "HostelHubPrefs";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_NAME = "name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_ROOM = "roomNumber";
    private static final String KEY_BLOCK = "block";
    private static final String KEY_PHONE = "phone";
    private static final String KEY_ROLE = "role";

    private static final String KEY_NOTIFICATIONS = "notifications_enabled";
    private static final String KEY_DARK_THEME = "dark_theme_enabled";
    private static final String KEY_WEBSITE_URL = "website_url";

    private final SharedPreferences pref;
    private final SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void createLoginSession(User user) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putString(KEY_NAME, user.getName());
        editor.putString(KEY_EMAIL, user.getEmail());
        editor.putString(KEY_USERNAME, user.getUsername());
        editor.putString(KEY_ROOM, user.getRoomNumber());
        editor.putString(KEY_BLOCK, user.getBlock());
        editor.putString(KEY_PHONE, user.getPhone());
        editor.putString(KEY_ROLE, user.getRole());
        editor.apply();
    }

    public boolean isLoggedIn() {
        return pref.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public User getUserDetails() {
        if (!isLoggedIn()) {
            return new User("Alex Johnson", "student@hostelhub.com", "alex", "password123", "B-302", "Block B", "+1 (555) 019-2834", "Resident Student");
        }
        return new User(
                pref.getString(KEY_NAME, "Alex Johnson"),
                pref.getString(KEY_EMAIL, "student@hostelhub.com"),
                pref.getString(KEY_USERNAME, "alex"),
                "password123",
                pref.getString(KEY_ROOM, "B-302"),
                pref.getString(KEY_BLOCK, "Block B"),
                pref.getString(KEY_PHONE, "+1 (555) 019-2834"),
                pref.getString(KEY_ROLE, "Resident Student")
        );
    }

    public void logoutUser() {
        editor.putBoolean(KEY_IS_LOGGED_IN, false);
        editor.apply();
    }

    public void setNotificationPreference(boolean enabled) {
        editor.putBoolean(KEY_NOTIFICATIONS, enabled);
        editor.apply();
    }

    public boolean getNotificationPreference() {
        return pref.getBoolean(KEY_NOTIFICATIONS, true);
    }

    public void setDarkThemePreference(boolean enabled) {
        editor.putBoolean(KEY_DARK_THEME, enabled);
        editor.apply();
    }

    public boolean getDarkThemePreference() {
        return pref.getBoolean(KEY_DARK_THEME, false);
    }

    public void setWebsiteUrl(String url) {
        editor.putString(KEY_WEBSITE_URL, url);
        editor.apply();
    }

    public String getWebsiteUrl() {
        return pref.getString(KEY_WEBSITE_URL, "https://jsonplaceholder.typicode.com");
    }
}
