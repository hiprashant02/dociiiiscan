package com.microsoft.identity.common.java.providers.oauth2;

import java.util.Locale;
/* loaded from: classes4.dex */
public enum OpenIdConnectPromptParameter {
    UNSET,
    NONE,
    SELECT_ACCOUNT,
    LOGIN,
    CONSENT,
    CREATE;

    public static OpenIdConnectPromptParameter _fromPromptBehavior(String str) {
        if (str != null && str.equals("FORCE_PROMPT")) {
            return LOGIN;
        }
        return UNSET;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == UNSET) {
            return "";
        }
        return name().toLowerCase(Locale.ROOT);
    }
}
