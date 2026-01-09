package com.inmobi.media;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* renamed from: com.inmobi.media.cd  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ThreadFactoryC0842cd implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f22356a = new AtomicInteger(1);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r10) {
        kotlin.jvm.internal.r.g(r10, "r");
        return new Thread(r10, "VastNetworkTask #" + this.f22356a.getAndIncrement());
    }
}
