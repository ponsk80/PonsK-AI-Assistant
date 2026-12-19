package com.ponskai.assistant;

import android.app.Notification;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.os.Bundle;
import org.json.JSONArray;
import org.json.JSONObject;

/** Stores a small, local-only notification digest. Never uploads notification text. */
public class LocalNotificationListener extends NotificationListenerService {
    @Override public void onNotificationPosted(StatusBarNotification sbn) {
        if (sbn == null || sbn.getNotification() == null) return;
        Bundle extras = sbn.getNotification().extras;
        CharSequence title = extras.getCharSequence(Notification.EXTRA_TITLE);
        CharSequence body = extras.getCharSequence(Notification.EXTRA_TEXT);
        if (title == null && body == null) return;
        try {
            String pkg = sbn.getPackageName() == null ? "App" : sbn.getPackageName();
            JSONObject item = new JSONObject();
            item.put("app", pkg);
            item.put("title", title == null ? "" : title.toString());
            item.put("body", body == null ? "" : body.toString());
            item.put("time", System.currentTimeMillis());
            JSONArray old = new JSONArray(getSharedPreferences("ponsk_local", MODE_PRIVATE).getString("notifications", "[]"));
            JSONArray next = new JSONArray();
            next.put(item);
            for (int i = 0; i < old.length() && i < 48; i++) next.put(old.get(i));
            getSharedPreferences("ponsk_local", MODE_PRIVATE).edit().putString("notifications", next.toString()).apply();
        } catch (Exception ignored) { }
    }
}
