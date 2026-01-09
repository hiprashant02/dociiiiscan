package com.inmobi.media;

import java.lang.Thread;
/* renamed from: com.inmobi.media.g3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0892g3 extends AbstractC1167z3 implements Thread.UncaughtExceptionHandler {

    /* renamed from: b  reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f22474b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0892g3(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, A3 listener) {
        super(listener);
        kotlin.jvm.internal.r.g(listener, "listener");
        this.f22474b = uncaughtExceptionHandler;
    }

    @Override // com.inmobi.media.AbstractC1167z3
    public final void a() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // com.inmobi.media.AbstractC1167z3
    public final void b() {
        Thread.setDefaultUncaughtExceptionHandler(this.f22474b);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread t10, Throwable e10) {
        kotlin.jvm.internal.r.g(t10, "t");
        kotlin.jvm.internal.r.g(e10, "e");
        this.f23153a.a(new C0907h3(t10, e10));
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f22474b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(t10, e10);
        }
    }
}
