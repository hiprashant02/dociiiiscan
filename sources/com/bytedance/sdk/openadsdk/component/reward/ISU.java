package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.qi;
/* loaded from: classes.dex */
public class ISU implements PAGRewardedAdLoadListener {
    final PAGRewardedAdLoadListener Ry;

    public ISU(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.Ry = pAGRewardedAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: Ry */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.Ry != null) {
            qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ISU.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener = ISU.this.Ry;
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.KN
    public void onError(final int i10, final String str) {
        if (this.Ry != null) {
            qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ISU.1
                @Override // java.lang.Runnable
                public void run() {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener = ISU.this.Ry;
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onError(i10, str);
                    }
                }
            });
        }
    }
}
