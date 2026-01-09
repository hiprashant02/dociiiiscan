package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.Map;
import java.util.UUID;
/* loaded from: classes4.dex */
public final class o extends fc {

    /* renamed from: a  reason: collision with root package name */
    private final IronSource.AD_UNIT f26428a;

    /* renamed from: b  reason: collision with root package name */
    private final UUID f26429b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26430c;

    public o(IronSource.AD_UNIT adFormat, UUID adId, String adUnitId) {
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        kotlin.jvm.internal.r.g(adId, "adId");
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        this.f26428a = adFormat;
        this.f26429b = adId;
        this.f26430c = adUnitId;
    }

    @Override // com.ironsource.d2
    public Map<String, Object> a(b2 b2Var) {
        return a(new f1(this.f26428a, this.f26429b, this.f26430c, null, null, 24, null));
    }
}
