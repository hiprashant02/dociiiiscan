package com.google.mlkit.common.sdkinternal;

import java.util.concurrent.ThreadFactory;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThreadFactory f20227a;

    public /* synthetic */ u(ThreadFactory threadFactory) {
        this.f20227a = threadFactory;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return this.f20227a.newThread(new t(runnable));
    }
}
