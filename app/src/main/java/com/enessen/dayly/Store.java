package com.enessen.dayly;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/** Uygulamanın web tarafından gelen yaklaşan günler listesini tutar. */
final class Store {
    static final String PREFS = "dayly";

    static final class Item {
        String date, title, cat; int remind; boolean widget; long day;
    }

    static SharedPreferences prefs(Context c) { return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE); }

    static void save(Context c, String json) { prefs(c).edit().putString("items", json).apply(); }

    /** yyyy-MM-dd -> gün numarası (UTC epoch day) */
    static long epochDay(String d) {
        String[] p = d.split("-");
        Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        cal.clear();
        cal.set(Integer.parseInt(p[0]), Integer.parseInt(p[1]) - 1, Integer.parseInt(p[2]));
        return cal.getTimeInMillis() / 86400000L;
    }

    static long today() {
        Calendar now = Calendar.getInstance();
        Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        cal.clear();
        cal.set(now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
        return cal.getTimeInMillis() / 86400000L;
    }

    static List<Item> upcoming(Context c) {
        List<Item> out = new ArrayList<Item>();
        String s = prefs(c).getString("items", null);
        if (s == null) return out;
        long t = today();
        try {
            JSONArray a = new JSONArray(s);
            for (int i = 0; i < a.length(); i++) {
                JSONObject o = a.getJSONObject(i);
                Item it = new Item();
                it.date = o.getString("d");
                it.title = o.getString("t");
                it.cat = o.optString("c", "diger");
                it.remind = o.optInt("r", -1);
                it.widget = o.optInt("w", 1) == 1;
                it.day = epochDay(it.date) - t;
                if (it.day >= 0) out.add(it);
            }
        } catch (Exception e) { /* bozuk veri: boş liste */ }
        return out;
    }

    static String daysText(Context c, long n) {
        if (n == 0) return c.getString(R.string.today);
        if (n == 1) return c.getString(R.string.tomorrow);
        return c.getString(R.string.days_short, (int) n);
    }

    static String whenText(Context c, long n) {
        if (n == 0) return c.getString(R.string.today);
        if (n == 1) return c.getString(R.string.tomorrow);
        return c.getString(R.string.in_days, (int) n);
    }

    static String dateText(String d) {
        String[] p = d.split("-");
        Calendar cal = Calendar.getInstance();
        cal.clear();
        cal.set(Integer.parseInt(p[0]), Integer.parseInt(p[1]) - 1, Integer.parseInt(p[2]));
        return new SimpleDateFormat("d MMMM EEEE", Locale.getDefault()).format(cal.getTime());
    }

    static int color(String cat) {
        switch (cat) {
            case "dogum": return 0xFFE8590C;
            case "yil": return 0xFF7B3FE4;
            case "regl": return 0xFFD6336C;
            case "dini": return 0xFF178A5A;
            case "resmi": return 0xFFC92A2A;
            case "kandil": return 0xFFB7791F;
            case "ozel": return 0xFF1C6FD1;
            default: return 0xFF5F6B7A;
        }
    }
}
