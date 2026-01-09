package com.inmobi.media;

import java.util.LinkedHashMap;
/* loaded from: classes4.dex */
public final class M extends X1 {

    /* renamed from: a  reason: collision with root package name */
    public final N f21693a;

    /* renamed from: b  reason: collision with root package name */
    public final C1064rc f21694b;

    public M(N adImpressionCallbackHandler, C1064rc c1064rc) {
        kotlin.jvm.internal.r.g(adImpressionCallbackHandler, "adImpressionCallbackHandler");
        this.f21693a = adImpressionCallbackHandler;
        this.f21694b = c1064rc;
    }

    @Override // com.inmobi.media.X1
    public final void a(C0921i2 click) {
        kotlin.jvm.internal.r.g(click, "click");
        this.f21693a.a(this.f21694b);
    }

    @Override // com.inmobi.media.X1
    public final void a(C0921i2 click, String reason) {
        kotlin.jvm.internal.r.g(click, "click");
        kotlin.jvm.internal.r.g(reason, "error");
        C1064rc c1064rc = this.f21694b;
        kotlin.jvm.internal.r.g(reason, "reason");
        LinkedHashMap a10 = c1064rc.a();
        a10.put("networkType", E3.q());
        a10.put("errorCode", (short) 2178);
        a10.put("reason", reason);
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("AdImpressionSuccessful", a10, EnumC0991mc.f22736a);
    }
}
