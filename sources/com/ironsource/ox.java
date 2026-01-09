package com.ironsource;

import com.unity3d.mediation.banner.LevelPlayBannerAdViewListener;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class ox implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ el f26563a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayBannerAdViewListener f26564b;

    public /* synthetic */ ox(el elVar, LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        this.f26563a = elVar;
        this.f26564b = levelPlayBannerAdViewListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        el.a(this.f26563a, this.f26564b);
    }
}
