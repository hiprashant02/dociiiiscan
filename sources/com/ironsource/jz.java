package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class jz implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kd f24982a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f24983b;

    public /* synthetic */ jz(kd kdVar, LevelPlayAdInfo levelPlayAdInfo) {
        this.f24982a = kdVar;
        this.f24983b = levelPlayAdInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kd.b(this.f24982a, this.f24983b);
    }
}
