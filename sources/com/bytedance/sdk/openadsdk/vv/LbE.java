package com.bytedance.sdk.openadsdk.vv;

import com.ironsource.x8;
/* loaded from: classes.dex */
public enum LbE {
    TYPE_2G("2g"),
    TYPE_3G(x8.f28356a),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI(x8.f28357b),
    TYPE_MOBILE("mobile"),
    TYPE_UNKNOWN("unknown");
    
    private String jC;

    LbE(String str) {
        this.jC = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.jC;
    }
}
