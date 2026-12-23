package com.tl.sonicboost;
import android.app.*;import android.content.*;import android.media.audiofx.LoudnessEnhancer;import android.os.*;
public class BoostService extends Service {
 LoudnessEnhancer effect; public static String status="Inactive";
 public IBinder onBind(Intent i){return null;}
 public int onStartCommand(Intent i,int flags,int id){
 NotificationManager nm=getSystemService(NotificationManager.class);nm.createNotificationChannel(new NotificationChannel("boost","Audio boost",NotificationManager.IMPORTANCE_LOW));
 PendingIntent open=PendingIntent.getActivity(this,0,new Intent(this,MainActivity.class),PendingIntent.FLAG_IMMUTABLE);
 startForeground(1,new Notification.Builder(this,"boost").setSmallIcon(android.R.drawable.ic_lock_silent_mode_off).setContentTitle("Sonic Boost").setContentText("Audio enhancement requested").setContentIntent(open).build());
 int gain=i==null?getSharedPreferences("boost",0).getInt("gain",3):i.getIntExtra("gain",3);
 try{if(effect==null)effect=new LoudnessEnhancer(0);effect.setTargetGain(Math.max(0,Math.min(15,gain))*100);effect.setEnabled(true);status=effect.getEnabled()?"Effect enabled; playback compatibility varies":"Effect not enabled";}catch(Exception e){status="Global audio effect unavailable on this device";if(effect!=null){effect.release();effect=null;}}
 sendBroadcast(new Intent("com.tl.sonicboost.STATUS").setPackage(getPackageName()));return START_NOT_STICKY;}
 public void onDestroy(){if(effect!=null){effect.release();effect=null;}status="Inactive";super.onDestroy();}
}