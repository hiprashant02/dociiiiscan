package com.ironsource.environment.thread;

import java.util.concurrent.CountDownLatch;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f24205a;

    public /* synthetic */ a(CountDownLatch countDownLatch) {
        this.f24205a = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IronSourceThreadManager.c(this.f24205a);
    }
}
