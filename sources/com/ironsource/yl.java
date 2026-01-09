package com.ironsource;

import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;
/* loaded from: classes4.dex */
public class yl implements ok {

    /* renamed from: b  reason: collision with root package name */
    private Timer f28527b;

    /* renamed from: e  reason: collision with root package name */
    private long f28530e;

    /* renamed from: f  reason: collision with root package name */
    private Runnable f28531f;

    /* renamed from: a  reason: collision with root package name */
    private String f28526a = "INTERNAL";

    /* renamed from: c  reason: collision with root package name */
    private boolean f28528c = false;

    /* renamed from: d  reason: collision with root package name */
    private Long f28529d = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            yl.this.f28531f.run();
        }
    }

    public yl(long j10, Runnable runnable, boolean z10) {
        this.f28530e = j10;
        this.f28531f = runnable;
        if (z10) {
            g();
        }
    }

    private synchronized void f() {
        Timer timer = this.f28527b;
        if (timer != null) {
            timer.cancel();
            this.f28527b = null;
        }
    }

    private synchronized void h() {
        if (this.f28527b == null) {
            Timer timer = new Timer();
            this.f28527b = timer;
            timer.schedule(new a(), this.f28530e);
            Calendar.getInstance().setTimeInMillis(this.f28529d.longValue());
        }
    }

    @Override // com.ironsource.ok
    public void b() {
        if (this.f28527b != null) {
            f();
        }
    }

    @Override // com.ironsource.ok
    public void c() {
        Long l10;
        if (this.f28527b == null && (l10 = this.f28529d) != null) {
            long longValue = l10.longValue() - System.currentTimeMillis();
            this.f28530e = longValue;
            if (longValue <= 0) {
                e();
                this.f28531f.run();
                return;
            }
            h();
        }
    }

    public void e() {
        f();
        this.f28528c = false;
        this.f28529d = null;
        com.ironsource.lifecycle.b.d().b(this);
    }

    public void g() {
        if (this.f28528c) {
            return;
        }
        this.f28528c = true;
        com.ironsource.lifecycle.b.d().a(this);
        this.f28529d = Long.valueOf(System.currentTimeMillis() + this.f28530e);
        if (!com.ironsource.lifecycle.b.d().e()) {
            h();
        }
    }

    @Override // com.ironsource.ok
    public void a() {
    }

    @Override // com.ironsource.ok
    public void d() {
    }
}
