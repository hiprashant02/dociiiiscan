package com.bytedance.sdk.openadsdk.api.banner;

import com.bytedance.sdk.openadsdk.api.PAGRequest;
/* loaded from: classes.dex */
public class PAGBannerRequest extends PAGRequest {
    private PAGBannerSize Ry;

    public PAGBannerRequest(PAGBannerSize pAGBannerSize) {
        this.Ry = pAGBannerSize;
    }

    public PAGBannerSize getAdSize() {
        return this.Ry;
    }

    public void setAdSize(PAGBannerSize pAGBannerSize) {
        this.Ry = pAGBannerSize;
    }
}
