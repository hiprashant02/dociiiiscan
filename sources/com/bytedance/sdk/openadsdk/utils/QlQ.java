package com.bytedance.sdk.openadsdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;
/* loaded from: classes.dex */
public class QlQ {
    static int Ry = -1;
    static float tU;
    private static long zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        public final int Ry;
        public final float tU;

        public Ry(int i10, float f10) {
            this.Ry = i10;
            this.tU = f10;
        }
    }

    private static void Ry(Intent intent) {
        if (intent.getIntExtra("status", -1) == 2) {
            Ry = 1;
        } else {
            Ry = 0;
        }
        tU = (intent.getIntExtra("level", -1) * 100) / intent.getIntExtra("scale", -1);
    }

    public static Ry Ry() {
        if (zJ == 0 || SystemClock.elapsedRealtime() - zJ > 60000) {
            Intent registerReceiver = com.bytedance.sdk.openadsdk.core.FtF.Ry().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            Log.d("BatteryDataWatcher", "obtainCurrentState: registerReceiver result is ".concat(String.valueOf(registerReceiver)));
            if (registerReceiver != null) {
                Ry(registerReceiver);
                zJ = SystemClock.elapsedRealtime();
            }
        }
        return new Ry(Ry, tU);
    }
}
