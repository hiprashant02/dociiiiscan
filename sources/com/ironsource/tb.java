package com.ironsource;

import com.ironsource.j3;
import com.ironsource.m3;
import com.ironsource.mediationsdk.logger.IronSourceError;
/* loaded from: classes4.dex */
public final class tb {

    /* renamed from: a  reason: collision with root package name */
    private final q3 f27758a;

    public tb(q3 analytics, String adRequestAdId, zp adRequestProviderName) {
        kotlin.jvm.internal.r.g(analytics, "analytics");
        kotlin.jvm.internal.r.g(adRequestAdId, "adRequestAdId");
        kotlin.jvm.internal.r.g(adRequestProviderName, "adRequestProviderName");
        this.f27758a = analytics;
        analytics.a(new m3.s(adRequestProviderName.value()), new m3.b(adRequestAdId));
    }

    public final void a() {
        j3.c.f24894a.a().a(this.f27758a);
    }

    public final void a(IronSourceError error) {
        kotlin.jvm.internal.r.g(error, "error");
        j3.c.f24894a.a(new m3.j(error.getErrorCode()), new m3.k(error.getErrorMessage()), new m3.f(0L)).a(this.f27758a);
    }
}
