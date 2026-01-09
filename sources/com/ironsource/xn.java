package com.ironsource;

import com.ironsource.sdk.IronSourceNetwork;
/* loaded from: classes4.dex */
public final class xn implements wn {
    @Override // com.ironsource.wn
    public String a() {
        String version = IronSourceNetwork.getVersion();
        kotlin.jvm.internal.r.f(version, "getVersion()");
        return version;
    }

    @Override // com.ironsource.wn
    public void a(sj adInstance, yn loadParams) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        kotlin.jvm.internal.r.g(loadParams, "loadParams");
        IronSourceNetwork.loadAd(adInstance, loadParams.a());
    }
}
