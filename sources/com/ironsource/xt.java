package com.ironsource;

import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public final class xt {

    /* renamed from: a */
    public static final xt f28402a = new xt();

    /* renamed from: b */
    private static final xj.j f28403b;

    /* loaded from: classes4.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<jr> {

        /* renamed from: a */
        public static final a f28404a = new a();

        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final jr invoke() {
            return new jr(16, null, null, 6, null);
        }
    }

    static {
        xj.j a10;
        a10 = xj.l.a(a.f28404a);
        f28403b = a10;
    }

    private xt() {
    }

    private final jr a() {
        return (jr) f28403b.getValue();
    }

    public static /* synthetic */ void a(xt xtVar, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        xtVar.a(runnable, j10);
    }

    public final void a(Runnable action) {
        kotlin.jvm.internal.r.g(action, "action");
        a(this, action, 0L, 2, null);
    }

    public final void a(Runnable action, long j10) {
        kotlin.jvm.internal.r.g(action, "action");
        a().schedule(action, j10, TimeUnit.MILLISECONDS);
    }
}
