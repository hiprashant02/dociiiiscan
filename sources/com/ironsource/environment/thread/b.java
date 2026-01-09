package com.ironsource.environment.thread;

import java.util.concurrent.CountDownLatch;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f24206a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f24207b;

    public /* synthetic */ b(Runnable runnable, CountDownLatch countDownLatch) {
        this.f24206a = runnable;
        this.f24207b = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IronSourceThreadManager.a(this.f24206a, this.f24207b);
    }
}
