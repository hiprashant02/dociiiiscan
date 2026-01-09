package com.android.billingclient.api;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
final class n implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    private final ThreadFactory f8620a = Executors.defaultThreadFactory();

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f8621b = new AtomicInteger(1);

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(b bVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AtomicInteger atomicInteger = this.f8621b;
        Thread newThread = this.f8620a.newThread(runnable);
        int andIncrement = atomicInteger.getAndIncrement();
        newThread.setName("PlayBillingLibrary-" + andIncrement);
        return newThread;
    }
}
