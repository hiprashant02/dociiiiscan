package com.ironsource;

import android.os.Handler;
import android.os.HandlerThread;
/* loaded from: classes4.dex */
public class tt extends Thread {

    /* renamed from: b  reason: collision with root package name */
    private static tt f27845b;

    /* renamed from: a  reason: collision with root package name */
    private a f27846a;

    /* loaded from: classes4.dex */
    private class a extends HandlerThread {

        /* renamed from: a  reason: collision with root package name */
        private Handler f27847a;

        a(String str) {
            super(str);
            setUncaughtExceptionHandler(new com.ironsource.mediationsdk.logger.d());
        }

        Handler a() {
            return this.f27847a;
        }

        void b() {
            this.f27847a = new Handler(getLooper());
        }
    }

    private tt() {
        a aVar = new a(getClass().getSimpleName());
        this.f27846a = aVar;
        aVar.start();
        this.f27846a.b();
    }

    public static synchronized tt a() {
        tt ttVar;
        synchronized (tt.class) {
            if (f27845b == null) {
                f27845b = new tt();
            }
            ttVar = f27845b;
        }
        return ttVar;
    }

    public synchronized void a(Runnable runnable) {
        a aVar = this.f27846a;
        if (aVar == null) {
            return;
        }
        Handler a10 = aVar.a();
        if (a10 != null) {
            a10.post(runnable);
        }
    }
}
