package com.ponskai.assistant;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.os.Build;
public class DailyReminderReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context context, Intent intent) {
   int id=intent==null?101:intent.getIntExtra("reminder_id",101);
   String title=id==101?"PonsK morning briefing":"PonsK evening recap";
   String body=id==101?"Check gold rates, overnight news and today's market watchlist.":"Review market close, portfolio updates and today's important news.";
   Notification.Builder b=Build.VERSION.SDK_INT>=26?new Notification.Builder(context,"ponsk_daily"):new Notification.Builder(context);
   b.setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle(title).setContentText(body).setStyle(new Notification.BigTextStyle().bigText(body)).setAutoCancel(true);
   NotificationManager nm=(NotificationManager)context.getSystemService(Context.NOTIFICATION_SERVICE);
   nm.notify(id,b.build());
 }
}
