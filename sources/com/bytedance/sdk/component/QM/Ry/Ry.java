package com.bytedance.sdk.component.QM.Ry;
/* loaded from: classes.dex */
public class Ry {
    private static volatile Ry tU;
    private volatile tU Ry;

    private Ry() {
    }

    public static Ry Ry() {
        if (tU == null) {
            synchronized (Ry.class) {
                if (tU == null) {
                    tU = new Ry();
                }
            }
        }
        return tU;
    }

    public tU tU() {
        return this.Ry;
    }

    public void Ry(tU tUVar) {
        this.Ry = tUVar;
    }
}
