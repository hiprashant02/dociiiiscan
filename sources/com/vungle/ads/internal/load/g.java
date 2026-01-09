package com.vungle.ads.internal.load;

import com.vungle.ads.internal.load.i;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f41023a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.model.i f41024b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.network.e f41025c;

    public /* synthetic */ g(i iVar, com.vungle.ads.internal.model.i iVar2, com.vungle.ads.internal.network.e eVar) {
        this.f41023a = iVar;
        this.f41024b = iVar2;
        this.f41025c = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i.a.m45onResponse$lambda0(this.f41023a, this.f41024b, this.f41025c);
    }
}
