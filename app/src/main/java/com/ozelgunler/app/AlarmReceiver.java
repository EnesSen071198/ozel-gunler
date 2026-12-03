package com.ozelgunler.app;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/** Her sabah hatırlatma bildirimi, her gece yarısı widget yenileme. */
public class AlarmReceiver extends BroadcastReceiver {
    static final String ACT_MORNING = "com.ozelgunler.app.MORNING";
    static final String ACT_MIDNIGHT = "com.ozelgunler.app.MIDNIGHT";
    static final String CHANNEL = "hatirlatmalar";

    @Override
    public void onReceive(Context ctx, Intent intent) {
        String a = intent.getAction();
        if (ACT_MORNING.equals(a)) {
            WidgetProvider.updateAll(ctx);
            notifyToday(ctx, false);
        } else if (ACT_MIDNIGHT.equals(a)) {
            WidgetProvider.updateAll(ctx);
        } else {
            schedule(ctx);
            WidgetProvider.updateAll(ctx);
        }
    }

    private static PendingIntent pi(Context ctx, String action, int code) {
        Intent i = new Intent(ctx, AlarmReceiver.class).setAction(action);
        return PendingIntent.getBroadcast(ctx, code, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    private static long next(int hour, int minute) {
        Calendar c = Calendar.getInstance();
        c.set(Calendar.HOUR_OF_DAY, hour);
        c.set(Calendar.MINUTE, minute);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        if (c.getTimeInMillis() <= System.currentTimeMillis()) c.add(Calendar.DAY_OF_MONTH, 1);
        return c.getTimeInMillis();
    }

    static void schedule(Context ctx) {
        AlarmManager am = (AlarmManager) ctx.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;
        int hour = Store.prefs(ctx).getInt("notifHour", 9);
        am.setInexactRepeating(AlarmManager.RTC_WAKEUP, next(hour, 0), AlarmManager.INTERVAL_DAY, pi(ctx, ACT_MORNING, 1));
        am.setInexactRepeating(AlarmManager.RTC, next(0, 2), AlarmManager.INTERVAL_DAY, pi(ctx, ACT_MIDNIGHT, 2));
    }

    /** Bugün hatırlatılması gerekenleri bildirir; aynı gün ikinci kez bildirmez. */
    static void notifyToday(Context ctx, boolean onlyIfMissed) {
        long today = Store.today();
        if (Store.prefs(ctx).getLong("notifiedDay", -1) == today) return;
        if (onlyIfMissed) {
            Calendar now = Calendar.getInstance();
            if (now.get(Calendar.HOUR_OF_DAY) < Store.prefs(ctx).getInt("notifHour", 9)) return;
        }
        if (Build.VERSION.SDK_INT >= 33 && ctx.checkSelfPermission("android.permission.POST_NOTIFICATIONS")
                != PackageManager.PERMISSION_GRANTED) return;
        NotificationManager nm = (NotificationManager) ctx.getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm == null) return;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel ch = new NotificationChannel(CHANNEL, "Hatırlatmalar", NotificationManager.IMPORTANCE_DEFAULT);
            ch.setDescription("Yaklaşan özel gün hatırlatmaları");
            nm.createNotificationChannel(ch);
        }
        List<Store.Item> due = new ArrayList<Store.Item>();
        for (Store.Item it : Store.upcoming(ctx)) {
            if (it.remind < 0) continue;
            if (it.day == it.remind || (it.day == 0 && it.remind > 0) || (it.day == 1 && it.remind > 1)) due.add(it);
        }
        Store.prefs(ctx).edit().putLong("notifiedDay", today).apply();
        Intent open = new Intent(ctx, MainActivity.class).setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pi = PendingIntent.getActivity(ctx, 0, open, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        int id = 100;
        for (Store.Item it : due) {
            String when = it.day == 0 ? "Bugün" : it.day == 1 ? "Yarın" : it.day + " gün sonra";
            Notification.Builder b = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(ctx, CHANNEL) : new Notification.Builder(ctx);
            b.setSmallIcon(R.drawable.ic_notif)
             .setColor(Store.color(it.cat))
             .setContentTitle(it.title)
             .setContentText(when + " · " + Store.dateText(it.date))
             .setContentIntent(pi)
             .setAutoCancel(true)
             .setVisibility(Notification.VISIBILITY_PRIVATE);
            Notification.Builder pub = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(ctx, CHANNEL) : new Notification.Builder(ctx);
            pub.setSmallIcon(R.drawable.ic_notif).setContentTitle("Özel Günler").setContentText("Bir hatırlatman var");
            b.setPublicVersion(pub.build());
            nm.notify(id++, b.build());
        }
    }
}
