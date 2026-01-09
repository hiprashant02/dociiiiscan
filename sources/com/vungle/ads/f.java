package com.vungle.ads;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.executor.i f40994a;

    public /* synthetic */ f(com.vungle.ads.internal.executor.i iVar) {
        this.f40994a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnalyticsClient.m11initOrUpdate$lambda1(this.f40994a);
    }
}
