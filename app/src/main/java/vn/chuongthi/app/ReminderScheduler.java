package vn.chuongthi.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

/** Lưu danh sách nhắc nhở do trang web gửi sang và đặt báo thức cho từng mục. */
public final class ReminderScheduler {
    private static final String PREF = "reminders";

    private ReminderScheduler() {}

    public static void save(Context c, String json) {
        c.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().putString("list", json).apply();
        apply(c);
    }

    public static void apply(Context c) {
        SharedPreferences p = c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;

        for (String s : p.getString("ids", "").split(",")) {
            if (s.isEmpty()) continue;
            try {
                int id = Integer.parseInt(s);
                PendingIntent old = PendingIntent.getBroadcast(c, id, new Intent(c, ReminderReceiver.class),
                        PendingIntent.FLAG_NO_CREATE | PendingIntent.FLAG_IMMUTABLE);
                if (old != null) { am.cancel(old); old.cancel(); }
            } catch (NumberFormatException ignored) { }
        }

        StringBuilder ids = new StringBuilder();
        long now = System.currentTimeMillis();
        try {
            JSONArray a = new JSONArray(p.getString("list", "[]"));
            for (int i = 0; i < a.length(); i++) {
                JSONObject o = a.getJSONObject(i);
                long at = o.getLong("at");
                if (at <= now) continue;
                int id = o.getInt("id");
                Intent it = new Intent(c, ReminderReceiver.class);
                it.putExtra("id", id);
                it.putExtra("title", o.optString("title", "Chương Thi"));
                it.putExtra("text", o.optString("text", ""));
                PendingIntent pi = PendingIntent.getBroadcast(c, id, it,
                        PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
                am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
                if (ids.length() > 0) ids.append(',');
                ids.append(id);
            }
        } catch (Exception ignored) { }
        p.edit().putString("ids", ids.toString()).apply();
    }
}
