package com.bytedance.sdk.component.KN.Ry.tU;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.KN.Ry.Ry.QlQ;
import com.bytedance.sdk.component.KN.Ry.jC;
/* loaded from: classes.dex */
public class Ry {
    public static boolean KN() {
        QlQ LbE = jC.ISU().LbE();
        if (LbE != null && !TextUtils.isEmpty(LbE.KN())) {
            return true;
        }
        return false;
    }

    public static boolean LbE() {
        QlQ LbE = jC.ISU().LbE();
        if (LbE != null && !TextUtils.isEmpty(LbE.QlQ())) {
            return true;
        }
        return false;
    }

    public static boolean QlQ() {
        QlQ LbE = jC.ISU().LbE();
        if (LbE != null && !TextUtils.isEmpty(LbE.zJ())) {
            return true;
        }
        return false;
    }

    public static long Ry(int i10, Context context) {
        return tU(i10, context);
    }

    private static long tU(int i10, Context context) {
        if (context == null) {
            return i10;
        }
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.freeMemory() / 1048576;
        long maxMemory = (runtime.maxMemory() / 1048576) - (runtime.totalMemory() / 1048576);
        if (maxMemory <= 0) {
            if (freeMemory <= 2) {
                return 1L;
            }
            if (freeMemory <= 10) {
                return Math.min(i10, 10);
            }
            return Math.min((freeMemory / 2) * 10, i10);
        }
        long j10 = ((freeMemory + maxMemory) - 10) / 2;
        if (j10 <= 2) {
            return 1L;
        }
        if (j10 <= 10) {
            return Math.min(i10, 10);
        }
        return Math.min(j10 * 10, i10);
    }

    public static boolean zJ() {
        QlQ LbE = jC.ISU().LbE();
        if (LbE != null && !TextUtils.isEmpty(LbE.LbE())) {
            return true;
        }
        return false;
    }

    public static boolean Ry() {
        QlQ LbE = jC.ISU().LbE();
        return (LbE == null || TextUtils.isEmpty(LbE.Ry())) ? false : true;
    }

    public static boolean tU() {
        QlQ LbE = jC.ISU().LbE();
        return (LbE == null || TextUtils.isEmpty(LbE.tU())) ? false : true;
    }
}
