package com.inmobi.media;

import java.util.LinkedHashMap;
/* renamed from: com.inmobi.media.l7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0971l7 extends X1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1087t7 f22660a;

    public C0971l7(C1087t7 c1087t7) {
        this.f22660a = c1087t7;
    }

    @Override // com.inmobi.media.X1
    public final void a(C0921i2 click) {
        kotlin.jvm.internal.r.g(click, "click");
        C1087t7 c1087t7 = this.f22660a;
        LinkedHashMap linkedHashMap = c1087t7.R;
        C1064rc telemetryOnAdImpression = new C1064rc(linkedHashMap != null ? (S0) linkedHashMap.get("AdImpressionSuccessful") : null, c1087t7.f22949i.f23022f, c1087t7.getCreativeId(), "inmobiJson");
        kotlin.jvm.internal.r.g("nativeBeacon", "<set-?>");
        telemetryOnAdImpression.f22902e = "nativeBeacon";
        O0 o02 = this.f22660a.f22963w;
        if (o02 != null) {
            kotlin.jvm.internal.r.g(telemetryOnAdImpression, "telemetryOnAdImpression");
            kotlin.jvm.internal.r.g("nativeBeacon", "<set-?>");
            telemetryOnAdImpression.f22902e = "nativeBeacon";
            if (o02.f21777a.Z()) {
                telemetryOnAdImpression.b();
            } else {
                o02.f21777a.D.a(telemetryOnAdImpression);
            }
        }
    }

    @Override // com.inmobi.media.X1
    public final void a(C0921i2 click, String reason) {
        kotlin.jvm.internal.r.g(click, "click");
        kotlin.jvm.internal.r.g(reason, "error");
        C1087t7 c1087t7 = this.f22660a;
        LinkedHashMap linkedHashMap = c1087t7.R;
        C1064rc c1064rc = new C1064rc(linkedHashMap != null ? (S0) linkedHashMap.get("AdImpressionSuccessful") : null, c1087t7.f22949i.f23022f, c1087t7.getCreativeId(), "inmobiJson");
        kotlin.jvm.internal.r.g("nativeBeacon", "<set-?>");
        c1064rc.f22902e = "nativeBeacon";
        kotlin.jvm.internal.r.g(reason, "reason");
        LinkedHashMap a10 = c1064rc.a();
        a10.put("networkType", E3.q());
        a10.put("errorCode", (short) 2178);
        a10.put("reason", reason);
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("AdImpressionSuccessful", a10, EnumC0991mc.f22736a);
    }
}
