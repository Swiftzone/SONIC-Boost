package com.tl.sonicboost;
import android.service.notification.*;import android.app.Notification;import android.content.Intent;
public class PlayerListener extends NotificationListenerService {
 void signal(StatusBarNotification n){if(n!=null&&n.getNotification().extras.containsKey(Notification.EXTRA_MEDIA_SESSION))sendBroadcast(new Intent("com.tl.sonicboost.RESCAN").setPackage(getPackageName()));}
 public void onNotificationPosted(StatusBarNotification n){signal(n);}
 public void onNotificationRemoved(StatusBarNotification n){signal(n);}
}