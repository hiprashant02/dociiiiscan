package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* loaded from: classes4.dex */
public interface dj {
    void onAdInstanceDidBecomeVisible();

    void onAdInstanceDidClick();

    void onAdInstanceDidDismiss();

    void onAdInstanceDidFailedToShow(IronSourceError ironSourceError);

    void onAdInstanceDidReward(String str, int i10);

    void onAdInstanceDidShow();
}
