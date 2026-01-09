package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o2;
import java.util.Timer;
import java.util.TimerTask;
/* loaded from: classes4.dex */
public class q2 {

    /* renamed from: a  reason: collision with root package name */
    private final o2 f26761a;

    /* renamed from: b  reason: collision with root package name */
    private final gm f26762b;

    /* renamed from: c  reason: collision with root package name */
    private final xl f26763c = c();

    /* renamed from: d  reason: collision with root package name */
    private Timer f26764d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q2.this.f26762b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            q2.this.f26762b.b();
        }
    }

    public q2(o2 o2Var, gm gmVar) {
        this.f26761a = o2Var;
        this.f26762b = gmVar;
    }

    private xl c() {
        return new xl(new a(), com.ironsource.lifecycle.b.d(), new zu());
    }

    private synchronized void j() {
        Timer timer = this.f26764d;
        if (timer != null) {
            timer.cancel();
            this.f26764d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public o2 b() {
        return this.f26761a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean d() {
        if (this.f26761a.c() > 0) {
            return true;
        }
        return false;
    }

    public void e() {
        if (this.f26761a.e()) {
            IronLog.INTERNAL.verbose();
            b(this.f26761a.c());
        }
    }

    public void f() {
        if (this.f26761a.a() == o2.a.AUTOMATIC_LOAD_AFTER_CLOSE) {
            IronLog.INTERNAL.verbose();
            b(this.f26761a.d());
        }
    }

    public void g() {
        if (this.f26761a.e()) {
            IronLog.INTERNAL.verbose();
            b(0L);
        }
    }

    public void h() {
        if (this.f26761a.a() == o2.a.AUTOMATIC_LOAD_WHILE_SHOW && this.f26761a.d() >= 0) {
            IronLog.INTERNAL.verbose();
            b(this.f26761a.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i() {
        xl xlVar = this.f26763c;
        if (xlVar != null) {
            xlVar.b();
        }
    }

    public void k() {
        if (this.f26761a.a() == o2.a.MANUAL_WITH_AUTOMATIC_RELOAD && this.f26761a.b() > 0) {
            IronLog.INTERNAL.verbose();
            a(this.f26761a.b());
        }
    }

    private synchronized void b(long j10) {
        j();
        Timer timer = new Timer();
        this.f26764d = timer;
        timer.schedule(new b(), j10);
    }

    public void a() {
        if (this.f26761a.a() == o2.a.MANUAL_WITH_AUTOMATIC_RELOAD) {
            IronLog.INTERNAL.verbose();
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(long j10) {
        xl xlVar = this.f26763c;
        if (xlVar != null) {
            xlVar.a(j10);
        }
    }
}
