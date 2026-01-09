package com.ironsource;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes4.dex */
final class kk implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicInteger f25050a = new AtomicInteger();

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r10) {
        kotlin.jvm.internal.r.g(r10, "r");
        kotlin.jvm.internal.j0 j0Var = kotlin.jvm.internal.j0.f48060a;
        String format = String.format(Locale.ENGLISH, "%s-%d", Arrays.copyOf(new Object[]{"IronSourceThread", Integer.valueOf(this.f25050a.incrementAndGet())}, 2));
        kotlin.jvm.internal.r.f(format, "format(locale, format, *args)");
        return new Thread(r10, format);
    }
}
