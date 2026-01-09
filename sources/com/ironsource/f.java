package com.ironsource;

import java.util.Timer;
import java.util.TimerTask;
/* loaded from: classes4.dex */
public abstract class f<T> {

    /* renamed from: a  reason: collision with root package name */
    private Object f24289a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private Timer f24290b;

    /* renamed from: c  reason: collision with root package name */
    protected long f24291c;

    /* renamed from: d  reason: collision with root package name */
    protected T f24292d;

    /* loaded from: classes4.dex */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            f.this.b();
        }
    }

    public f() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(T t10) {
        if (a() || t10 == null) {
            return;
        }
        this.f24292d = t10;
        c();
        synchronized (this.f24289a) {
            Timer timer = new Timer();
            this.f24290b = timer;
            timer.schedule(new a(), this.f24291c);
        }
    }

    protected abstract void b();

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        synchronized (this.f24289a) {
            Timer timer = this.f24290b;
            if (timer != null) {
                timer.cancel();
                this.f24290b = null;
            }
        }
    }

    public void d() {
        this.f24292d = null;
    }

    public f(long j10) {
        this.f24291c = j10;
    }

    protected boolean a() {
        return this.f24291c <= 0;
    }
}
