package com.inmobi.media;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public abstract class M6 {

    /* renamed from: a  reason: collision with root package name */
    public static final ScheduledExecutorService f21708a;

    /* renamed from: b  reason: collision with root package name */
    public static final ExecutorService f21709b;

    /* renamed from: c  reason: collision with root package name */
    public static final Semaphore f21710c;

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicBoolean f21711d;

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(5, new ThreadFactoryC1029p5("Log", true));
        kotlin.jvm.internal.r.f(newScheduledThreadPool, "newScheduledThreadPool(...)");
        f21708a = newScheduledThreadPool;
        f21709b = Executors.newSingleThreadExecutor(new ThreadFactoryC1029p5("LogSingle", true));
        f21710c = new Semaphore(1);
        f21711d = new AtomicBoolean(false);
    }
}
