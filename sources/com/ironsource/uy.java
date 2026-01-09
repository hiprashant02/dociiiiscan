package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class uy implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hl f28005a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdError f28006b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LevelPlayAdInfo f28007c;

    public /* synthetic */ uy(hl hlVar, LevelPlayAdError levelPlayAdError, LevelPlayAdInfo levelPlayAdInfo) {
        this.f28005a = hlVar;
        this.f28006b = levelPlayAdError;
        this.f28007c = levelPlayAdInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hl.a(this.f28005a, this.f28006b, this.f28007c);
    }
}
