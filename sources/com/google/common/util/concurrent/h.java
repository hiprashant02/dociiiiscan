package com.google.common.util.concurrent;

import java.lang.Thread;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
/* compiled from: ThreadFactoryBuilder.java */
/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private String f18430a = null;

    /* renamed from: b  reason: collision with root package name */
    private Boolean f18431b = null;

    /* renamed from: c  reason: collision with root package name */
    private Integer f18432c = null;

    /* renamed from: d  reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f18433d = null;

    /* renamed from: e  reason: collision with root package name */
    private ThreadFactory f18434e = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadFactoryBuilder.java */
    /* loaded from: classes3.dex */
    public class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ThreadFactory f18435a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f18436b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ AtomicLong f18437c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Boolean f18438d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Integer f18439e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Thread.UncaughtExceptionHandler f18440f;

        a(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool, Integer num, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f18435a = threadFactory;
            this.f18436b = str;
            this.f18437c = atomicLong;
            this.f18438d = bool;
            this.f18439e = num;
            this.f18440f = uncaughtExceptionHandler;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread newThread = this.f18435a.newThread(runnable);
            Objects.requireNonNull(newThread);
            String str = this.f18436b;
            if (str != null) {
                AtomicLong atomicLong = this.f18437c;
                Objects.requireNonNull(atomicLong);
                newThread.setName(h.d(str, Long.valueOf(atomicLong.getAndIncrement())));
            }
            Boolean bool = this.f18438d;
            if (bool != null) {
                newThread.setDaemon(bool.booleanValue());
            }
            Integer num = this.f18439e;
            if (num != null) {
                newThread.setPriority(num.intValue());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f18440f;
            if (uncaughtExceptionHandler != null) {
                newThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            }
            return newThread;
        }
    }

    private static ThreadFactory c(h hVar) {
        AtomicLong atomicLong;
        String str = hVar.f18430a;
        Boolean bool = hVar.f18431b;
        Integer num = hVar.f18432c;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = hVar.f18433d;
        ThreadFactory threadFactory = hVar.f18434e;
        if (threadFactory == null) {
            threadFactory = Executors.defaultThreadFactory();
        }
        ThreadFactory threadFactory2 = threadFactory;
        if (str != null) {
            atomicLong = new AtomicLong(0L);
        } else {
            atomicLong = null;
        }
        return new a(threadFactory2, str, atomicLong, bool, num, uncaughtExceptionHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    public ThreadFactory b() {
        return c(this);
    }

    public h e(boolean z10) {
        this.f18431b = Boolean.valueOf(z10);
        return this;
    }

    public h f(String str) {
        d(str, 0);
        this.f18430a = str;
        return this;
    }
}
