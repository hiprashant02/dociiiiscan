package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public final class ig implements vu {

    /* renamed from: a  reason: collision with root package name */
    public static final ig f24794a = new ig();

    /* renamed from: b  reason: collision with root package name */
    private static final Handler f24795b = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    private static boolean f24796c;

    /* renamed from: d  reason: collision with root package name */
    private static final xj.j f24797d;

    /* renamed from: e  reason: collision with root package name */
    private static final zj f24798e;

    /* renamed from: f  reason: collision with root package name */
    private static final zj f24799f;

    /* renamed from: g  reason: collision with root package name */
    private static final zj f24800g;

    /* loaded from: classes4.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<jr> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f24801a = new a();

        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final jr invoke() {
            return new jr(0, null, null, 7, null);
        }
    }

    static {
        xj.j a10;
        a10 = xj.l.a(a.f24801a);
        f24797d = a10;
        zj zjVar = new zj("isadplayer-background");
        zjVar.start();
        zjVar.a();
        f24798e = zjVar;
        zj zjVar2 = new zj("isadplayer-publisher-callbacks");
        zjVar2.start();
        zjVar2.a();
        f24799f = zjVar2;
        zj zjVar3 = new zj("isadplayer-release");
        zjVar3.start();
        zjVar3.a();
        f24800g = zjVar3;
    }

    private ig() {
    }

    private final jr b() {
        return (jr) f24797d.getValue();
    }

    private final boolean f(Runnable runnable) {
        if (f24796c && b().getQueue().contains(runnable)) {
            return true;
        }
        return false;
    }

    public final Looper a() {
        return f24798e.getLooper();
    }

    public final ThreadPoolExecutor c() {
        return b();
    }

    public final void d(Runnable action) {
        kotlin.jvm.internal.r.g(action, "action");
        c(this, action, 0L, 2, null);
    }

    public final void e(Runnable action) {
        kotlin.jvm.internal.r.g(action, "action");
        if (f(action)) {
            b().remove(action);
        } else {
            f24800g.b(action);
        }
    }

    public static /* synthetic */ void a(ig igVar, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        igVar.b(runnable, j10);
    }

    public static /* synthetic */ void b(ig igVar, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        igVar.c(runnable, j10);
    }

    public static /* synthetic */ void c(ig igVar, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        igVar.d(runnable, j10);
    }

    public final void d(Runnable action, long j10) {
        kotlin.jvm.internal.r.g(action, "action");
        f24795b.postDelayed(action, j10);
    }

    @Override // com.ironsource.vu
    public void a(Runnable action) {
        kotlin.jvm.internal.r.g(action, "action");
        c(this, action, 0L, 2, null);
    }

    public final void b(Runnable action) {
        kotlin.jvm.internal.r.g(action, "action");
        a(this, action, 0L, 2, (Object) null);
    }

    public final void c(Runnable action) {
        kotlin.jvm.internal.r.g(action, "action");
        b(this, action, 0L, 2, null);
    }

    public final boolean d() {
        return f24796c;
    }

    @Override // com.ironsource.vu
    public void a(Runnable action, long j10) {
        kotlin.jvm.internal.r.g(action, "action");
        if (f24796c) {
            b().schedule(action, j10, TimeUnit.MILLISECONDS);
        } else {
            f24800g.a(action, j10);
        }
    }

    public final void b(Runnable action, long j10) {
        kotlin.jvm.internal.r.g(action, "action");
        f24798e.a(action, j10);
    }

    public final void c(Runnable action, long j10) {
        kotlin.jvm.internal.r.g(action, "action");
        f24799f.a(action, j10);
    }

    public final void a(boolean z10) {
        f24796c = z10;
    }
}
