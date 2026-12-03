package com.enessen.dayly;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.List;

public class WidgetProvider extends AppWidgetProvider {
    private static final int[] ROW = {R.id.row1, R.id.row2, R.id.row3};
    private static final int[] DOT = {R.id.dot1, R.id.dot2, R.id.dot3};
    private static final int[] TITLE = {R.id.title1, R.id.title2, R.id.title3};
    private static final int[] DAYS = {R.id.days1, R.id.days2, R.id.days3};

    @Override
    public void onUpdate(Context ctx, AppWidgetManager mgr, int[] ids) { render(ctx, mgr, ids); }

    @Override
    public void onEnabled(Context ctx) { AlarmReceiver.schedule(ctx); }

    static void updateAll(Context ctx) {
        AppWidgetManager mgr = AppWidgetManager.getInstance(ctx);
        int[] ids = mgr.getAppWidgetIds(new ComponentName(ctx, WidgetProvider.class));
        if (ids != null && ids.length > 0) render(ctx, mgr, ids);
    }

    static void render(Context ctx, AppWidgetManager mgr, int[] ids) {
        List<Store.Item> all = Store.upcoming(ctx);
        List<Store.Item> items = new ArrayList<Store.Item>();
        for (Store.Item it : all) if (it.widget) items.add(it);

        RemoteViews v = new RemoteViews(ctx.getPackageName(), R.layout.widget);
        Intent open = new Intent(ctx, MainActivity.class);
        open.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pi = PendingIntent.getActivity(ctx, 0, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        v.setOnClickPendingIntent(R.id.root, pi);

        if (items.isEmpty()) {
            v.setTextViewText(R.id.big, "–");
            v.setTextViewText(R.id.bigUnit, "");
            v.setTextViewText(R.id.nextTitle, all.isEmpty() && Store.prefs(ctx).getString("items", null) == null
                    ? ctx.getString(R.string.widget_open) : ctx.getString(R.string.widget_empty));
            v.setTextViewText(R.id.nextDate, "");
        } else {
            Store.Item f = items.get(0);
            if (f.day == 0) { v.setTextViewText(R.id.big, "★"); v.setTextViewText(R.id.bigUnit, ctx.getString(R.string.widget_today)); }
            else { v.setTextViewText(R.id.big, String.valueOf(f.day)); v.setTextViewText(R.id.bigUnit, ctx.getString(R.string.widget_days)); }
            v.setTextViewText(R.id.nextTitle, f.title);
            v.setTextViewText(R.id.nextDate, Store.dateText(f.date));
        }
        for (int i = 0; i < 3; i++) {
            if (i + 1 < items.size()) {
                Store.Item it = items.get(i + 1);
                v.setViewVisibility(ROW[i], View.VISIBLE);
                v.setTextColor(DOT[i], Store.color(it.cat));
                v.setTextViewText(TITLE[i], it.title);
                v.setTextViewText(DAYS[i], Store.daysText(ctx, it.day));
            } else {
                v.setViewVisibility(ROW[i], View.GONE);
            }
        }
        mgr.updateAppWidget(ids, v);
    }
}
