package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class cz implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hl f23914a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdError f23915b;

    public /* synthetic */ cz(hl hlVar, LevelPlayAdError levelPlayAdError) {
        this.f23914a = hlVar;
        this.f23915b = levelPlayAdError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hl.c(this.f23914a, this.f23915b);
    }
}
