package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class g00 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pl f24440a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f24441b;

    public /* synthetic */ g00(pl plVar, LevelPlayAdInfo levelPlayAdInfo) {
        this.f24440a = plVar;
        this.f24441b = levelPlayAdInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pl.a(this.f24440a, this.f24441b);
    }
}
