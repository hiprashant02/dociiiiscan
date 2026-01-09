package com.ironsource;

import com.unity3d.mediation.LevelPlayInitListener;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class h10 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ nr f24621a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayInitListener f24622b;

    public /* synthetic */ h10(nr nrVar, LevelPlayInitListener levelPlayInitListener) {
        this.f24621a = nrVar;
        this.f24622b = levelPlayInitListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vl.c(this.f24621a, this.f24622b);
    }
}
