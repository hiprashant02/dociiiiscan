package com.vungle.ads.internal.privacy;
/* compiled from: PrivacyConsent.kt */
/* loaded from: classes5.dex */
public enum PrivacyConsent {
    OPT_IN("opted_in"),
    OPT_OUT("opted_out");
    
    private final String value;

    PrivacyConsent(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
