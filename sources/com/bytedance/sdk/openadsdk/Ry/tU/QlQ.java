package com.bytedance.sdk.openadsdk.Ry.tU;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.qi;
/* loaded from: classes.dex */
public class QlQ implements PAGNativeAdLoadListener {
    private final PAGNativeAdLoadListener Ry;

    public QlQ(PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        this.Ry = pAGNativeAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.KN
    public void onError(final int i10, final String str) {
        if (this.Ry == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Ry.tU.QlQ.1
            @Override // java.lang.Runnable
            public void run() {
                QlQ.this.Ry.onError(i10, str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: Ry */
    public void onAdLoaded(final PAGNativeAd pAGNativeAd) {
        if (this.Ry == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Ry.tU.QlQ.2
            @Override // java.lang.Runnable
            public void run() {
                QlQ.this.Ry.onAdLoaded(pAGNativeAd);
            }
        });
    }
}
