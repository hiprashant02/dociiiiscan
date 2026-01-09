package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class j00 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pl f24869a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f24870b;

    public /* synthetic */ j00(pl plVar, LevelPlayAdInfo levelPlayAdInfo) {
        this.f24869a = plVar;
        this.f24870b = levelPlayAdInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pl.b(this.f24869a, this.f24870b);
    }
}
