package com.google.firebase.concurrent;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
/* compiled from: CustomThreadFactory.java */
/* loaded from: classes2.dex */
public class b implements ThreadFactory {

    /* renamed from: e */
    private static final ThreadFactory f18486e = Executors.defaultThreadFactory();

    /* renamed from: a */
    private final AtomicLong f18487a = new AtomicLong();

    /* renamed from: b */
    private final String f18488b;

    /* renamed from: c */
    private final int f18489c;

    /* renamed from: d */
    private final StrictMode.ThreadPolicy f18490d;

    public b(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        this.f18488b = str;
        this.f18489c = i10;
        this.f18490d = threadPolicy;
    }

    public /* synthetic */ void b(Runnable runnable) {
        Process.setThreadPriority(this.f18489c);
        StrictMode.ThreadPolicy threadPolicy = this.f18490d;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread newThread = f18486e.newThread(new a(this, runnable));
        newThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f18488b, Long.valueOf(this.f18487a.getAndIncrement())));
        return newThread;
    }
}
