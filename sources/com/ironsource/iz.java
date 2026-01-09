package com.ironsource;

import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class iz implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TestSuiteActivity f24864a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayBannerAdView f24865b;

    public /* synthetic */ iz(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView levelPlayBannerAdView) {
        this.f24864a = testSuiteActivity;
        this.f24865b = levelPlayBannerAdView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        iu.a(this.f24864a, this.f24865b);
    }
}
