package com.ironsource;

import android.os.Handler;
import android.os.HandlerThread;
/* loaded from: classes4.dex */
public final class zj extends HandlerThread {

    /* renamed from: a  reason: collision with root package name */
    private Handler f28657a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj(String name) {
        super(name);
        kotlin.jvm.internal.r.g(name, "name");
    }

    public final void a() {
        this.f28657a = new Handler(getLooper());
    }

    public final void b(Runnable task) {
        kotlin.jvm.internal.r.g(task, "task");
        Handler handler = this.f28657a;
        if (handler != null) {
            handler.removeCallbacks(task);
        }
    }

    public static /* synthetic */ void a(zj zjVar, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        zjVar.a(runnable, j10);
    }

    public final void a(Runnable task) {
        kotlin.jvm.internal.r.g(task, "task");
        a(this, task, 0L, 2, null);
    }

    public final void a(Runnable task, long j10) {
        kotlin.jvm.internal.r.g(task, "task");
        Handler handler = this.f28657a;
        if (handler != null) {
            handler.postDelayed(task, j10);
        }
    }
}
