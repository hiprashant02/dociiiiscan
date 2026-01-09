package com.inmobi.media;

import java.util.LinkedHashMap;
/* renamed from: com.inmobi.media.ma  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0989ma {
    public static final void a(AbstractC0974la telemetryType) {
        kotlin.jvm.internal.r.g(telemetryType, "telemetryType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (telemetryType instanceof C0914ha) {
            linkedHashMap.put("trigger", ((C0914ha) telemetryType).f22537a);
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("BillingClientConnectionError", linkedHashMap, EnumC0991mc.f22736a);
        } else if (telemetryType instanceof C0929ia) {
            linkedHashMap.put("errorCode", Short.valueOf(((C0929ia) telemetryType).f22569a));
            C0931ic c0931ic2 = C0931ic.f22580a;
            C0931ic.b("IAPFetchFailed", linkedHashMap, EnumC0991mc.f22736a);
        } else if (telemetryType instanceof C0959ka) {
            String str = ((C0959ka) telemetryType).f22646a;
            if (str != null) {
                linkedHashMap.put("trigger", str);
            }
            C0931ic c0931ic3 = C0931ic.f22580a;
            C0931ic.b("BillingClientNotCompatible", linkedHashMap, EnumC0991mc.f22736a);
        } else if (telemetryType instanceof C0944ja) {
            C0931ic c0931ic4 = C0931ic.f22580a;
            C0931ic.b("IAPFetchSuccess", linkedHashMap, EnumC0991mc.f22736a);
        }
    }
}
