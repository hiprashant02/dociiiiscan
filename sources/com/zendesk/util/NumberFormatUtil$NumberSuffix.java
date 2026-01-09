package com.zendesk.util;

import com.google.android.gms.ads.RequestConfiguration;
/* loaded from: classes5.dex */
public enum NumberFormatUtil$NumberSuffix {
    NONE(""),
    KILO("k"),
    MEGA("M"),
    GIGA(RequestConfiguration.MAX_AD_CONTENT_RATING_G),
    TERA(RequestConfiguration.MAX_AD_CONTENT_RATING_T),
    PETA("P"),
    EXA("E");
    
    private String suffix;

    NumberFormatUtil$NumberSuffix(String str) {
        this.suffix = str;
    }

    public String getSuffix() {
        return this.suffix;
    }
}
