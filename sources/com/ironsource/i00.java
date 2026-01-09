package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class i00 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pl f24729a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdError f24730b;

    public /* synthetic */ i00(pl plVar, LevelPlayAdError levelPlayAdError) {
        this.f24729a = plVar;
        this.f24730b = levelPlayAdError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pl.a(this.f24729a, this.f24730b);
    }
}
