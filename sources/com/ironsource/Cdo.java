package com.ironsource;

import android.app.Activity;
import com.ironsource.sdk.IronSourceNetwork;
import java.util.Map;
/* renamed from: com.ironsource.do  reason: invalid class name */
/* loaded from: classes4.dex */
public final class Cdo implements co {
    @Override // com.ironsource.co
    public void a(Activity activity, sj adInstance, Map<String, String> showParams) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        kotlin.jvm.internal.r.g(showParams, "showParams");
        IronSourceNetwork.showAd(activity, adInstance, showParams);
    }

    @Override // com.ironsource.co
    public boolean a(sj adInstance) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        return IronSourceNetwork.isAdAvailableForInstance(adInstance);
    }
}
