package com.bytedance.sdk.openadsdk.api;

import com.bytedance.sdk.openadsdk.common.KN;
/* loaded from: classes.dex */
public interface PAGLoadListener<Ad> extends KN {
    void onAdLoaded(Ad ad2);

    @Override // com.bytedance.sdk.openadsdk.common.KN
    void onError(int i10, String str);
}
