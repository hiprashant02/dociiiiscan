package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class ez implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hl f24287a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f24288b;

    public /* synthetic */ ez(hl hlVar, LevelPlayAdInfo levelPlayAdInfo) {
        this.f24287a = hlVar;
        this.f24288b = levelPlayAdInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hl.b(this.f24287a, this.f24288b);
    }
}
