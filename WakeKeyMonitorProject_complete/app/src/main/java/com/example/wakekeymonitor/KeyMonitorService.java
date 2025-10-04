package com.example.wakekeymonitor;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;

public class KeyMonitorService extends Service {
    static {
        System.loadLibrary("inputmonitor");
    }

    public native void startMonitoring();

    @Override
    public void onCreate() {
        super.onCreate();
        startMonitoring();
    }

    public void wakeUpScreen() {
        PowerManager pm = (PowerManager) getSystemService(POWER_SERVICE);
        if (pm != null && !pm.isInteractive()) {
            PowerManager.WakeLock wl = pm.newWakeLock(PowerManager.FULL_WAKE_LOCK | PowerManager.ACQUIRE_CAUSES_WAKEUP, "WakeKeyMonitor:WakeLock");
            wl.acquire(3000);
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
