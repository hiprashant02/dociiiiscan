package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public abstract class yd {

    /* renamed from: a  reason: collision with root package name */
    public final WeakHashMap f23138a;

    /* renamed from: b  reason: collision with root package name */
    public final sd f23139b;

    /* renamed from: c  reason: collision with root package name */
    public final Handler f23140c;

    /* renamed from: d  reason: collision with root package name */
    public final byte f23141d;

    /* renamed from: e  reason: collision with root package name */
    public final InterfaceC0879f5 f23142e;

    /* renamed from: f  reason: collision with root package name */
    public final int f23143f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f23144g;

    /* renamed from: h  reason: collision with root package name */
    public long f23145h;

    /* renamed from: i  reason: collision with root package name */
    public final AtomicBoolean f23146i;

    /* renamed from: j  reason: collision with root package name */
    public ud f23147j;

    /* renamed from: k  reason: collision with root package name */
    public final xj.j f23148k;

    /* renamed from: l  reason: collision with root package name */
    public final xj.j f23149l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f23150m;

    public yd(sd visibilityChecker, byte b10, InterfaceC0879f5 interfaceC0879f5) {
        xj.j a10;
        xj.j a11;
        kotlin.jvm.internal.r.g(visibilityChecker, "visibilityChecker");
        WeakHashMap weakHashMap = new WeakHashMap(10);
        Handler handler = new Handler(Looper.getMainLooper());
        this.f23138a = weakHashMap;
        this.f23139b = visibilityChecker;
        this.f23140c = handler;
        this.f23141d = b10;
        this.f23142e = interfaceC0879f5;
        this.f23143f = 50;
        this.f23144g = new ArrayList(50);
        this.f23146i = new AtomicBoolean(true);
        a10 = xj.l.a(new wd(this));
        this.f23148k = a10;
        a11 = xj.l.a(new xd(this));
        this.f23149l = a11;
    }

    public final void a(View view, Object obj, int i10) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(view, "rootView");
        kotlin.jvm.internal.r.g(view, "view");
        InterfaceC0879f5 interfaceC0879f5 = this.f23142e;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("VisibilityTracker", "add view to tracker - minPercent - " + i10 + "  " + this);
        }
        vd vdVar = (vd) this.f23138a.get(view);
        if (vdVar == null) {
            vdVar = new vd();
            this.f23138a.put(view, vdVar);
            this.f23145h++;
        }
        vdVar.f23058a = i10;
        long j10 = this.f23145h;
        vdVar.f23059b = j10;
        vdVar.f23060c = view;
        vdVar.f23061d = obj;
        long j11 = this.f23143f;
        if (j10 % j11 == 0) {
            long j12 = j10 - j11;
            for (Map.Entry entry : this.f23138a.entrySet()) {
                View view2 = (View) entry.getKey();
                if (((vd) entry.getValue()).f23059b < j12) {
                    this.f23144g.add(view2);
                }
            }
            Iterator it2 = this.f23144g.iterator();
            while (it2.hasNext()) {
                View view3 = (View) it2.next();
                kotlin.jvm.internal.r.d(view3);
                a(view3);
            }
            this.f23144g.clear();
        }
        if (this.f23138a.size() == 1) {
            f();
        }
    }

    public void b() {
        InterfaceC0879f5 interfaceC0879f5 = this.f23142e;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("VisibilityTracker", "destroy " + this);
        }
        a();
        this.f23147j = null;
        this.f23146i.set(true);
    }

    public abstract int c();

    public abstract void d();

    public void e() {
        InterfaceC0879f5 interfaceC0879f5 = this.f23142e;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("VisibilityTracker", "pause " + this);
        }
        ((td) this.f23148k.getValue()).run();
        this.f23140c.removeCallbacksAndMessages(null);
        this.f23150m = false;
        this.f23146i.set(true);
    }

    public void f() {
        InterfaceC0879f5 interfaceC0879f5 = this.f23142e;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("VisibilityTracker", "resume " + this);
        }
        this.f23146i.set(false);
        g();
    }

    public final void g() {
        if (!this.f23150m && !this.f23146i.get()) {
            this.f23150m = true;
            ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22707c.getValue()).schedule((Runnable) this.f23149l.getValue(), c(), TimeUnit.MILLISECONDS);
        }
    }

    public final void a(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        InterfaceC0879f5 interfaceC0879f5 = this.f23142e;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("VisibilityTracker", "removed view from tracker " + this);
        }
        if (((vd) this.f23138a.remove(view)) != null) {
            this.f23145h--;
            if (this.f23138a.isEmpty()) {
                e();
            }
        }
    }

    public final void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f23142e;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("VisibilityTracker", "clear " + this);
        }
        this.f23138a.clear();
        this.f23140c.removeMessages(0);
        this.f23150m = false;
    }
}
