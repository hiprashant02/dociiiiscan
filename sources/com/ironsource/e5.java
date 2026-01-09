package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public final class e5 {

    /* renamed from: a  reason: collision with root package name */
    private final w1 f24088a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Object> f24089b;

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f24090c;

    /* renamed from: d  reason: collision with root package name */
    private final StringBuilder f24091d;

    public e5(w1 adUnitData) {
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        this.f24088a = adUnitData;
        this.f24089b = new HashMap();
        this.f24090c = new ArrayList();
        this.f24091d = new StringBuilder();
    }

    public final Map<String, Object> a() {
        return this.f24089b;
    }

    public final List<String> b() {
        return this.f24090c;
    }

    public final StringBuilder c() {
        return this.f24091d;
    }

    public final boolean d() {
        if ((!this.f24089b.isEmpty()) || (!this.f24090c.isEmpty())) {
            return true;
        }
        return false;
    }

    public final void a(a8 biddingResponse) {
        kotlin.jvm.internal.r.g(biddingResponse, "biddingResponse");
        String c10 = biddingResponse.c();
        kotlin.jvm.internal.r.f(c10, "biddingResponse.instanceName");
        int d10 = biddingResponse.d();
        Map<String, Object> a10 = biddingResponse.a();
        kotlin.jvm.internal.r.f(a10, "biddingResponse.biddingData");
        a(c10, d10, a10);
    }

    public final void a(NetworkSettings providerSettings) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        List<String> list = this.f24090c;
        String providerInstanceName = providerSettings.getProviderInstanceName();
        kotlin.jvm.internal.r.f(providerInstanceName, "providerSettings.providerInstanceName");
        list.add(providerInstanceName);
        StringBuilder sb2 = this.f24091d;
        sb2.append(providerSettings.getInstanceType(this.f24088a.b().a()));
        sb2.append(providerSettings.getProviderInstanceName());
        sb2.append(SchemaConstants.SEPARATOR_COMMA);
    }

    public final void a(NetworkSettings providerSettings, Map<String, ? extends Object> biddingData) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        kotlin.jvm.internal.r.g(biddingData, "biddingData");
        String providerInstanceName = providerSettings.getProviderInstanceName();
        kotlin.jvm.internal.r.f(providerInstanceName, "providerSettings.providerInstanceName");
        a(providerInstanceName, providerSettings.getInstanceType(this.f24088a.b().a()), biddingData);
    }

    private final void a(String str, int i10, Map<String, ? extends Object> map) {
        this.f24089b.put(str, map);
        StringBuilder sb2 = this.f24091d;
        sb2.append(i10);
        sb2.append(str);
        sb2.append(SchemaConstants.SEPARATOR_COMMA);
    }
}
