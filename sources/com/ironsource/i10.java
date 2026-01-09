package com.ironsource;

import com.unity3d.mediation.LevelPlayInitListener;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class i10 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LevelPlayInitListener f24733a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ fl f24734b;

    public /* synthetic */ i10(LevelPlayInitListener levelPlayInitListener, fl flVar) {
        this.f24733a = levelPlayInitListener;
        this.f24734b = flVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vl.a(this.f24733a, this.f24734b);
    }
}
