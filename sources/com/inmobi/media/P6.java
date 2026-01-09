package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
/* loaded from: classes4.dex */
public final class P6 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final Handler f21825a = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        this.f21825a.post(runnable);
    }
}
