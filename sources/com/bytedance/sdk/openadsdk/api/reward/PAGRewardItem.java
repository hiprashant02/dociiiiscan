package com.bytedance.sdk.openadsdk.api.reward;
/* loaded from: classes.dex */
public class PAGRewardItem {
    private final int Ry;
    private final String tU;

    public PAGRewardItem(int i10, String str) {
        this.Ry = i10;
        this.tU = str;
    }

    public int getRewardAmount() {
        return this.Ry;
    }

    public String getRewardName() {
        return this.tU;
    }
}
