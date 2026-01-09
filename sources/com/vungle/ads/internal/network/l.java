package com.vungle.ads.internal.network;

import android.os.Build;
import kotlin.jvm.internal.r;
/* compiled from: VungleHeader.kt */
/* loaded from: classes5.dex */
public final class l {
    public static final l INSTANCE;
    private static String appId;
    private static String appVersion;
    private static String headerUa;

    static {
        l lVar = new l();
        INSTANCE = lVar;
        headerUa = lVar.defaultHeader();
    }

    private l() {
    }

    private final String defaultHeader() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (r.b("Amazon", Build.MANUFACTURER)) {
            str = "VungleAmazon/";
        } else {
            str = "VungleDroid/";
        }
        sb2.append(str);
        sb2.append("7.5.0");
        return sb2.toString();
    }

    public final String getAppId() {
        return appId;
    }

    public final String getAppVersion() {
        return appVersion;
    }

    public final String getHeaderUa() {
        return headerUa;
    }

    public final void reset() {
        headerUa = defaultHeader();
    }

    public final void setAppId(String str) {
        appId = str;
    }

    public final void setAppVersion(String str) {
        appVersion = str;
    }

    public final void setHeaderUa(String str) {
        r.g(str, "<set-?>");
        headerUa = str;
    }
}
