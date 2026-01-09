package com.ironsource;

import com.unity3d.ironsourceads.interstitial.InterstitialAd;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class gy implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InterstitialAd f24609a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ gj f24610b;

    public /* synthetic */ gy(InterstitialAd interstitialAd, gj gjVar) {
        this.f24609a = interstitialAd;
        this.f24610b = gjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gj.a(this.f24609a, this.f24610b);
    }
}
