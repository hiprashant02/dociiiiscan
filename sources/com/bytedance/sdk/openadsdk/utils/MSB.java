package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;
/* loaded from: classes.dex */
public class MSB {
    public long Ry;
    private long tU;

    private MSB(boolean z10) {
        if (z10) {
            QlQ();
        }
    }

    public static MSB tU() {
        return new MSB(true);
    }

    public static MSB zJ() {
        return new MSB(false);
    }

    public boolean KN() {
        if (this.tU > 0) {
            return true;
        }
        return false;
    }

    public long LbE() {
        return SystemClock.elapsedRealtime() - this.tU;
    }

    public void QlQ() {
        this.Ry = System.currentTimeMillis();
        this.tU = SystemClock.elapsedRealtime();
    }

    public long Ry() {
        return this.tU;
    }

    public String toString() {
        return String.valueOf(this.Ry);
    }

    public long Ry(MSB msb) {
        return Math.abs(msb.tU - this.tU);
    }
}
