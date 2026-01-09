package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public abstract class fc implements d2 {
    public final Map<String, Object> a(f1 adProperties) {
        kotlin.jvm.internal.r.g(adProperties, "adProperties");
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        String ad_unit = adProperties.a().toString();
        kotlin.jvm.internal.r.f(ad_unit, "adProperties.adFormat.toString()");
        hashMap.put(gl.f24594f, ad_unit);
        hashMap.put("adf", Integer.valueOf(wt.b(adProperties.a())));
        String uuid = adProperties.b().toString();
        kotlin.jvm.internal.r.f(uuid, "adProperties.adId.toString()");
        hashMap.put(gl.f24597i, uuid);
        hashMap.put("mediationAdUnitId", adProperties.c());
        hashMap.put("isMultipleAdUnits", 1);
        return hashMap;
    }
}
