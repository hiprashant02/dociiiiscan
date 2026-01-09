package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import com.ironsource.vt;
/* loaded from: classes4.dex */
public final class me implements vt {

    /* renamed from: a  reason: collision with root package name */
    private final a f25344a;

    /* loaded from: classes4.dex */
    public interface a {
        void a(Runnable runnable, long j10);
    }

    /* loaded from: classes4.dex */
    public static final class b extends ir {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ vt.a f25345a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f25346b;

        b(vt.a aVar, Runnable runnable) {
            this.f25345a = aVar;
            this.f25346b = runnable;
        }

        @Override // com.ironsource.ir
        public void a() {
            if (!this.f25345a.b()) {
                this.f25346b.run();
            }
        }
    }

    public me() {
        this(null, 1, null);
    }

    private final ir a(vt.a aVar, Runnable runnable) {
        return new b(aVar, runnable);
    }

    public me(a handler) {
        kotlin.jvm.internal.r.g(handler, "handler");
        this.f25344a = handler;
    }

    @Override // com.ironsource.vt
    public vt.a a(Runnable task, long j10) {
        kotlin.jvm.internal.r.g(task, "task");
        vt.a aVar = new vt.a();
        this.f25344a.a(a(aVar, task), rk.a.n(j10));
        return aVar;
    }

    public /* synthetic */ me(a aVar, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? ne.a(new Handler(Looper.getMainLooper())) : aVar);
    }
}
