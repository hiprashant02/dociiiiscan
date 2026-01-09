package com.ironsource;

import com.ironsource.sdk.utils.SDKUtils;
/* loaded from: classes4.dex */
public final class hg {
    public final String a() {
        String OMID_LIB_VERSION = io.f24812f;
        kotlin.jvm.internal.r.f(OMID_LIB_VERSION, "OMID_LIB_VERSION");
        return OMID_LIB_VERSION;
    }

    public final String b() {
        return io.f24811e;
    }

    public final String c() {
        String sDKVersion = SDKUtils.getSDKVersion();
        kotlin.jvm.internal.r.f(sDKVersion, "getSDKVersion()");
        return sDKVersion;
    }
}
