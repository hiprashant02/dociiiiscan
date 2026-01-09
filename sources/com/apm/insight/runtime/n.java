package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
/* compiled from: NpthHandlerThread.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private static volatile r f9252a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile Handler f9253b;

    public static r a() {
        if (f9252a == null) {
            b();
        }
        return f9252a;
    }

    private static HandlerThread b() {
        if (f9252a == null) {
            synchronized (n.class) {
                if (f9252a == null) {
                    r rVar = new r("default_npth_thread");
                    f9252a = rVar;
                    rVar.b();
                }
            }
        }
        return f9252a.c();
    }
}
