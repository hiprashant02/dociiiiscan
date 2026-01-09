package com.ironsource;

import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class hz implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TestSuiteActivity f24725a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LevelPlayBannerAdView f24726b;

    public /* synthetic */ hz(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView levelPlayBannerAdView) {
        this.f24725a = testSuiteActivity;
        this.f24726b = levelPlayBannerAdView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        iu.d(this.f24725a, this.f24726b);
    }
}
