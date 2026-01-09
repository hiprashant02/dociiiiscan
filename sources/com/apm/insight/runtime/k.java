package com.apm.insight.runtime;

import com.apm.insight.MonitorCrash;
/* compiled from: MonitorCrashInner.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private static MonitorCrash f9236a = null;

    /* renamed from: b  reason: collision with root package name */
    private static int f9237b = -1;

    /* renamed from: c  reason: collision with root package name */
    private static int f9238c;

    public static MonitorCrash a() {
        if (f9236a == null) {
            MonitorCrash initSDK = MonitorCrash.initSDK(com.apm.insight.e.g(), "239017", 1030851L, "1.3.8.nourl-rc.1", "com.apm.insight");
            f9236a = initSDK;
            initSDK.config().setChannel("release");
        }
        return f9236a;
    }

    public static void a(Throwable th2, String str) {
        boolean z10;
        if (com.apm.insight.e.g() == null) {
            return;
        }
        if (f9237b == -1) {
            f9237b = 5;
        }
        int i10 = f9238c;
        if (i10 < f9237b) {
            z10 = true;
            f9238c = i10 + 1;
        } else {
            z10 = false;
        }
        if (z10) {
            a().reportCustomErr(str, "INNER", th2);
        }
    }
}
