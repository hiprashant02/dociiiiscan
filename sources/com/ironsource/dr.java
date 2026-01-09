package com.ironsource;

import java.util.Timer;
import java.util.TimerTask;
/* loaded from: classes4.dex */
public class dr {

    /* renamed from: a  reason: collision with root package name */
    private o5 f24012a;

    /* renamed from: b  reason: collision with root package name */
    private er f24013b;

    /* renamed from: c  reason: collision with root package name */
    private Timer f24014c = null;

    /* loaded from: classes4.dex */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            dr.this.f24013b.b();
        }
    }

    /* loaded from: classes4.dex */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            dr.this.f24013b.b();
        }
    }

    public dr(o5 o5Var, er erVar) {
        this.f24012a = o5Var;
        this.f24013b = erVar;
    }

    private void d() {
        Timer timer = this.f24014c;
        if (timer != null) {
            timer.cancel();
            this.f24014c = null;
        }
    }

    public void b() {
        synchronized (this) {
            d();
        }
        this.f24013b.b();
    }

    public synchronized void c() {
        d();
        Timer timer = new Timer();
        this.f24014c = timer;
        timer.schedule(new a(), this.f24012a.j());
    }

    public synchronized void a() {
        d();
        Timer timer = new Timer();
        this.f24014c = timer;
        timer.schedule(new b(), this.f24012a.b());
    }
}
