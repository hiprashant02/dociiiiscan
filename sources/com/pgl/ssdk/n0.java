package com.pgl.ssdk;

import java.lang.Thread;
/* loaded from: classes3.dex */
public class n0 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    private static volatile n0 f40549a;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f40551c = false;

    /* renamed from: b  reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f40550b = Thread.getDefaultUncaughtExceptionHandler();

    private n0() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static n0 b() {
        if (f40549a == null) {
            synchronized (n0.class) {
                if (f40549a == null) {
                    f40549a = new n0();
                }
            }
        }
        return f40549a;
    }

    public boolean a() {
        return this.f40551c;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        this.f40551c = true;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f40550b;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }
}
