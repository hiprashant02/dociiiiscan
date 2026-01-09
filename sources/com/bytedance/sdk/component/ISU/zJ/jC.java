package com.bytedance.sdk.component.ISU.zJ;

import android.content.Context;
import java.util.HashMap;
/* loaded from: classes.dex */
public class jC {
    private static volatile jC Ry;
    private static HashMap<Integer, KN> tU;
    private static HashMap<Integer, Ry> zJ;

    private jC() {
        tU = new HashMap<>();
        zJ = new HashMap<>();
    }

    public static synchronized jC Ry() {
        jC jCVar;
        synchronized (jC.class) {
            if (Ry == null) {
                synchronized (jC.class) {
                    if (Ry == null) {
                        Ry = new jC();
                    }
                }
            }
            jCVar = Ry;
        }
        return jCVar;
    }

    public KN Ry(int i10) {
        KN kn2 = tU.get(Integer.valueOf(i10));
        if (kn2 == null) {
            KN kn3 = new KN(i10);
            tU.put(Integer.valueOf(i10), kn3);
            return kn3;
        }
        return kn2;
    }

    public Ry Ry(int i10, Context context) {
        Ry ry = zJ.get(Integer.valueOf(i10));
        if (ry == null) {
            Ry ry2 = new Ry(context, i10);
            zJ.put(Integer.valueOf(i10), ry2);
            return ry2;
        }
        return ry;
    }
}
