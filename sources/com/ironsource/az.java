package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class az implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hl f23384a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdError f23385b;

    public /* synthetic */ az(hl hlVar, LevelPlayAdError levelPlayAdError) {
        this.f23384a = hlVar;
        this.f23385b = levelPlayAdError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hl.b(this.f23384a, this.f23385b);
    }
}
