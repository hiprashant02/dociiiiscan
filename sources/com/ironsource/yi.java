package com.ironsource;

import android.os.Handler;
import com.ironsource.environment.thread.IronSourceThreadManager;
/* loaded from: classes4.dex */
public final class yi {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f28522a;

    /* loaded from: classes4.dex */
    public static final class a extends ir {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f28523a;

        a(Runnable runnable) {
            this.f28523a = runnable;
        }

        @Override // com.ironsource.ir
        public void a() {
            this.f28523a.run();
        }
    }

    public yi() {
        this(null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.ironsource.ir] */
    private final void c(Runnable runnable) {
        a aVar;
        if (runnable instanceof ir) {
            aVar = (ir) runnable;
        } else {
            aVar = new a(runnable);
        }
        if (Thread.currentThread().getId() == this.f28522a.getLooper().getThread().getId()) {
            aVar.run();
        } else {
            a(this, aVar, 0L, 2, null);
        }
    }

    public final Handler a() {
        return this.f28522a;
    }

    public final void b(Runnable runnable) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        c(runnable);
    }

    public yi(Handler handler) {
        kotlin.jvm.internal.r.g(handler, "handler");
        this.f28522a = handler;
    }

    public final void a(ir task) {
        kotlin.jvm.internal.r.g(task, "task");
        this.f28522a.removeCallbacks(task);
    }

    public /* synthetic */ yi(Handler handler, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? new Handler(IronSourceThreadManager.INSTANCE.getSharedManagersThread().getLooper()) : handler);
    }

    public final void a(ir task, long j10) {
        kotlin.jvm.internal.r.g(task, "task");
        this.f28522a.postDelayed(task, j10);
    }

    public static /* synthetic */ void a(yi yiVar, ir irVar, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        yiVar.a(irVar, j10);
    }

    public final void a(Runnable callback) {
        kotlin.jvm.internal.r.g(callback, "callback");
        c(callback);
    }
}
