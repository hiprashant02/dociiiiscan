package com.bytedance.sdk.component.KN.Ry.KN;

import com.bytedance.sdk.component.KN.Ry.jC;
/* loaded from: classes.dex */
public class Ry {
    private static volatile tU Ry;

    public static tU Ry() {
        if (Ry == null) {
            synchronized (tU.class) {
                if (Ry == null) {
                    Ry = new zJ(jC.ISU().KN(), new KN(jC.ISU().KN()));
                }
            }
        }
        return Ry;
    }
}
