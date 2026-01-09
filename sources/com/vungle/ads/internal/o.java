package com.vungle.ads.internal;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.k f41053a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ xj.j f41054b;

    public /* synthetic */ o(com.vungle.ads.k kVar, xj.j jVar) {
        this.f41053a = kVar;
        this.f41054b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q.m80getAvailableBidTokensAsync$lambda6(this.f41053a, this.f41054b);
    }
}
