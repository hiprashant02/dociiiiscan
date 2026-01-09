package com.inmobi.media;

import java.util.concurrent.Callable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public final class W9 extends ThreadPoolExecutor {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f22057a = 0;

    public W9(TimeUnit timeUnit, PriorityBlockingQueue priorityBlockingQueue, ThreadFactoryC1029p5 threadFactoryC1029p5) {
        super(1, 1, 0L, timeUnit, priorityBlockingQueue, threadFactoryC1029p5);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        kotlin.jvm.internal.r.g(callable, "callable");
        return (RunnableFuture) callable;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        return (RunnableFuture) runnable;
    }
}
