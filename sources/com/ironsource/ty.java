package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class ty implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hl f27863a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdError f27864b;

    public /* synthetic */ ty(hl hlVar, LevelPlayAdError levelPlayAdError) {
        this.f27863a = hlVar;
        this.f27864b = levelPlayAdError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hl.a(this.f27863a, this.f27864b);
    }
}
