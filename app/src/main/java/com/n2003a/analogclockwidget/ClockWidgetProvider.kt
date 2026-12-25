package com.n2003a.analogclockwidget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.AlarmClock
import android.widget.RemoteViews

/**
 * Home screen widget showing an AnalogClock.
 *
 * The clock face, hour hand, minute hand and second hand are vector drawables set on the
 * AnalogClock in [R.layout.widget_clock]. AnalogClock reads the phone's clock and redraws itself
 * (including the second hand, once per second), so the widget needs no service, no repeating
 * alarm and no background work of its own.
 */
class ClockWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
    ) {
        for (appWidgetId in appWidgetIds) {
            appWidgetManager.updateAppWidget(appWidgetId, buildViews(context))
        }
    }

    /** Called when the user resizes the widget; re-sends the views so the clock fills the new box. */
    override fun onAppWidgetOptionsChanged(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetId: Int,
        newOptions: Bundle,
    ) {
        appWidgetManager.updateAppWidget(appWidgetId, buildViews(context))
    }

    private fun buildViews(context: Context): RemoteViews {
        val views = RemoteViews(context.packageName, R.layout.widget_clock)
        clockAppIntent(context)?.let { pendingIntent ->
            views.setOnClickPendingIntent(R.id.widget_root, pendingIntent)
        }
        return views
    }

    /** PendingIntent that opens the phone's clock app (its alarms screen), or null if there is none. */
    private fun clockAppIntent(context: Context): PendingIntent? {
        val intent = Intent(AlarmClock.ACTION_SHOW_ALARMS).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        if (intent.resolveActivity(context.packageManager) == null) return null
        return PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }
}
