package com.ironsource;

import android.content.Context;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
/* loaded from: classes4.dex */
public final class sn implements rn {
    @Override // com.ironsource.rn
    public void a(int i10) {
        SDKUtils.setDebugMode(i10);
    }

    @Override // com.ironsource.rn
    public void b(String controllerUrl) {
        kotlin.jvm.internal.r.g(controllerUrl, "controllerUrl");
        SDKUtils.setControllerUrl(controllerUrl);
    }

    @Override // com.ironsource.rn
    public void a(Context applicationContext, String applicationKey, String userId, Map<String, String> initParams) {
        kotlin.jvm.internal.r.g(applicationContext, "applicationContext");
        kotlin.jvm.internal.r.g(applicationKey, "applicationKey");
        kotlin.jvm.internal.r.g(userId, "userId");
        kotlin.jvm.internal.r.g(initParams, "initParams");
        IronSourceNetwork.initSDK(applicationContext, applicationKey, userId, initParams);
    }

    @Override // com.ironsource.rn
    public void a(oo onNetworkSDKInitListener) {
        kotlin.jvm.internal.r.g(onNetworkSDKInitListener, "onNetworkSDKInitListener");
        IronSourceNetwork.addInitListener(onNetworkSDKInitListener);
    }

    @Override // com.ironsource.rn
    public void a(String controllerConfig) {
        kotlin.jvm.internal.r.g(controllerConfig, "controllerConfig");
        SDKUtils.setControllerConfig(controllerConfig);
    }
}
