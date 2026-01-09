package com.ironsource;

import android.util.Log;
import java.util.Timer;
import java.util.TimerTask;
/* loaded from: classes4.dex */
public class xl {

    /* renamed from: g  reason: collision with root package name */
    private static final String f28387g = "xl";

    /* renamed from: a  reason: collision with root package name */
    private final com.ironsource.lifecycle.b f28388a;

    /* renamed from: b  reason: collision with root package name */
    private final Runnable f28389b;

    /* renamed from: c  reason: collision with root package name */
    private final zu f28390c;

    /* renamed from: e  reason: collision with root package name */
    private Timer f28392e;

    /* renamed from: d  reason: collision with root package name */
    private final Object f28391d = new Object();

    /* renamed from: f  reason: collision with root package name */
    private final ok f28393f = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            xl.this.f28388a.b(xl.this.f28393f);
            xl.this.f28390c.b();
            xl.this.f28389b.run();
        }
    }

    public xl(Runnable runnable, com.ironsource.lifecycle.b bVar, zu zuVar) {
        this.f28389b = runnable;
        this.f28388a = bVar;
        this.f28390c = zuVar;
    }

    public void b() {
        c();
        this.f28388a.b(this.f28393f);
        this.f28390c.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j10) {
        synchronized (this.f28391d) {
            c();
            Timer timer = new Timer();
            this.f28392e = timer;
            timer.schedule(new b(), j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        synchronized (this.f28391d) {
            Timer timer = this.f28392e;
            if (timer != null) {
                timer.cancel();
                this.f28392e = null;
            }
        }
    }

    public void a() {
        a(0L);
    }

    public void a(long j10) {
        if (j10 < 0) {
            Log.d(f28387g, "cannot start timer with delay < 0");
            return;
        }
        this.f28388a.a(this.f28393f);
        this.f28390c.a(j10);
        if (this.f28388a.e()) {
            this.f28390c.c(System.currentTimeMillis());
        } else {
            b(j10);
        }
    }

    /* loaded from: classes4.dex */
    class a implements ok {
        a() {
        }

        @Override // com.ironsource.ok
        public void b() {
            xl.this.f28390c.c(System.currentTimeMillis());
            xl.this.c();
        }

        @Override // com.ironsource.ok
        public void c() {
            xl.this.f28390c.b(System.currentTimeMillis());
            xl xlVar = xl.this;
            xlVar.b(xlVar.f28390c.a());
        }

        @Override // com.ironsource.ok
        public void a() {
        }

        @Override // com.ironsource.ok
        public void d() {
        }
    }
}
