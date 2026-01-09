package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public interface xm {
    void b(LevelPlayAdInfo levelPlayAdInfo);

    void f(LevelPlayAdInfo levelPlayAdInfo);

    void onNativeAdLoadFailed(IronSourceError ironSourceError);
}
