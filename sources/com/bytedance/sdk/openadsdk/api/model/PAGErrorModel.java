package com.bytedance.sdk.openadsdk.api.model;
/* loaded from: classes.dex */
public class PAGErrorModel {
    private final int Ry;
    private final String tU;

    public PAGErrorModel(int i10, String str) {
        this.Ry = i10;
        this.tU = str;
    }

    public int getErrorCode() {
        return this.Ry;
    }

    public String getErrorMessage() {
        return this.tU;
    }
}
