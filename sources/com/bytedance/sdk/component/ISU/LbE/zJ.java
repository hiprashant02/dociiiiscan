package com.bytedance.sdk.component.ISU.LbE;
/* loaded from: classes.dex */
public class zJ {
    private Ry Ry;
    private tU tU;

    /* loaded from: classes.dex */
    public enum Ry {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    /* loaded from: classes.dex */
    public interface tU {
    }

    /* renamed from: com.bytedance.sdk.component.ISU.LbE.zJ$zJ  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0189zJ {
        private static final zJ Ry = new zJ();
    }

    public static void Ry(Ry ry) {
        synchronized (zJ.class) {
            C0189zJ.Ry.Ry = ry;
        }
    }

    private zJ() {
        this.Ry = Ry.OFF;
        this.tU = new com.bytedance.sdk.component.ISU.LbE.tU();
    }
}
