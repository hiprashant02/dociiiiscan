package com.bytedance.sdk.openadsdk.core.AC.Ry;
/* loaded from: classes.dex */
public enum Ry {
    XML_PARSING_ERROR(100),
    SCHEMA_VALIDATION_ERROR(101),
    WRAPPER_TIMEOUT(301),
    NO_ADS_VAST_RESPONSE(303),
    GENERAL_LINEAR_AD_ERROR(400),
    GENERAL_COMPANION_AD_ERROR(600),
    UNDEFINED_ERROR(900);
    
    private final int jC;

    Ry(int i10) {
        this.jC = i10;
    }

    public String Ry() {
        return String.valueOf(this.jC);
    }
}
