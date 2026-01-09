package com.inmobi.media;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
/* renamed from: com.inmobi.media.v2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1110v2 {

    /* renamed from: a  reason: collision with root package name */
    public static final W9 f23045a;

    static {
        int i10 = W9.f22057a;
        ThreadFactoryC1029p5 threadFactory = new ThreadFactoryC1029p5("ClickManagerExecutor", true);
        kotlin.jvm.internal.r.g(threadFactory, "threadFactory");
        W9 w92 = new W9(TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), threadFactory);
        kotlin.jvm.internal.r.e(w92, "null cannot be cast to non-null type com.inmobi.commons.sdk.PriorityExecutor");
        f23045a = w92;
    }

    public static void a(Runnable runnable, V9 v92) {
        try {
            W9 w92 = f23045a;
            w92.getClass();
            kotlin.jvm.internal.r.d(v92);
            w92.execute(new A2(runnable, v92));
        } catch (RejectedExecutionException unused) {
        }
    }
}
