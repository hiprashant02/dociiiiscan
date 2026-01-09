package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.q1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    private final w1 f23386a;

    /* renamed from: b  reason: collision with root package name */
    private final NetworkSettings f23387b;

    /* renamed from: c  reason: collision with root package name */
    private final j5 f23388c;

    /* renamed from: d  reason: collision with root package name */
    private final c3 f23389d;

    /* renamed from: e  reason: collision with root package name */
    private final m5 f23390e;

    /* renamed from: f  reason: collision with root package name */
    private final int f23391f;

    /* renamed from: g  reason: collision with root package name */
    private final i0 f23392g;

    /* renamed from: h  reason: collision with root package name */
    private final IronSource.AD_UNIT f23393h;

    /* renamed from: i  reason: collision with root package name */
    private final JSONObject f23394i;

    /* renamed from: j  reason: collision with root package name */
    private final String f23395j;

    /* renamed from: k  reason: collision with root package name */
    private final int f23396k;

    /* renamed from: l  reason: collision with root package name */
    private final String f23397l;

    /* renamed from: m  reason: collision with root package name */
    private final m5 f23398m;

    /* renamed from: n  reason: collision with root package name */
    private final String f23399n;

    /* renamed from: o  reason: collision with root package name */
    private final String f23400o;

    /* renamed from: p  reason: collision with root package name */
    private final int f23401p;

    /* renamed from: q  reason: collision with root package name */
    private final AdData f23402q;

    public b0(w1 adUnitData, NetworkSettings providerSettings, j5 auctionData, c3 adapterConfig, m5 auctionResponseItem, int i10) {
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        kotlin.jvm.internal.r.g(auctionData, "auctionData");
        kotlin.jvm.internal.r.g(adapterConfig, "adapterConfig");
        kotlin.jvm.internal.r.g(auctionResponseItem, "auctionResponseItem");
        this.f23386a = adUnitData;
        this.f23387b = providerSettings;
        this.f23388c = auctionData;
        this.f23389d = adapterConfig;
        this.f23390e = auctionResponseItem;
        this.f23391f = i10;
        this.f23392g = new i0(q1.a.DidntAttemptToLoad);
        IronSource.AD_UNIT a10 = adUnitData.b().a();
        this.f23393h = a10;
        this.f23394i = auctionData.h();
        this.f23395j = auctionData.g();
        this.f23396k = auctionData.i();
        this.f23397l = auctionData.f();
        this.f23398m = auctionData.j();
        String f10 = adapterConfig.f();
        kotlin.jvm.internal.r.f(f10, "adapterConfig.providerName");
        this.f23399n = f10;
        kotlin.jvm.internal.j0 j0Var = kotlin.jvm.internal.j0.f48060a;
        String format = String.format("%s %s", Arrays.copyOf(new Object[]{f10, Integer.valueOf(hashCode())}, 2));
        kotlin.jvm.internal.r.f(format, "format(format, *args)");
        this.f23400o = format;
        this.f23401p = adapterConfig.d();
        String k10 = auctionResponseItem.k();
        Map<String, Object> a11 = nk.a(auctionResponseItem.a());
        kotlin.jvm.internal.r.f(a11, "jsonObjectToMap(auctionResponseItem.adData)");
        a11.put("adUnit", a10);
        HashMap hashMap = new HashMap();
        Map<String, Object> a12 = nk.a(adapterConfig.c());
        kotlin.jvm.internal.r.f(a12, "jsonObjectToMap(adapterConfig.adUnitSettings)");
        hashMap.putAll(a12);
        a11.put("userId", adUnitData.r());
        a11.put("adUnitId", adUnitData.b().c());
        a11.put("isMultipleAdUnits", Boolean.TRUE);
        this.f23402q = new AdData(k10, hashMap, a11);
    }

    public static /* synthetic */ b0 a(b0 b0Var, w1 w1Var, NetworkSettings networkSettings, j5 j5Var, c3 c3Var, m5 m5Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            w1Var = b0Var.f23386a;
        }
        if ((i11 & 2) != 0) {
            networkSettings = b0Var.f23387b;
        }
        NetworkSettings networkSettings2 = networkSettings;
        if ((i11 & 4) != 0) {
            j5Var = b0Var.f23388c;
        }
        j5 j5Var2 = j5Var;
        if ((i11 & 8) != 0) {
            c3Var = b0Var.f23389d;
        }
        c3 c3Var2 = c3Var;
        if ((i11 & 16) != 0) {
            m5Var = b0Var.f23390e;
        }
        m5 m5Var2 = m5Var;
        if ((i11 & 32) != 0) {
            i10 = b0Var.f23391f;
        }
        return b0Var.a(w1Var, networkSettings2, j5Var2, c3Var2, m5Var2, i10);
    }

    public final NetworkSettings b() {
        return this.f23387b;
    }

    public final j5 c() {
        return this.f23388c;
    }

    public final c3 d() {
        return this.f23389d;
    }

    public final m5 e() {
        return this.f23390e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (kotlin.jvm.internal.r.b(this.f23386a, b0Var.f23386a) && kotlin.jvm.internal.r.b(this.f23387b, b0Var.f23387b) && kotlin.jvm.internal.r.b(this.f23388c, b0Var.f23388c) && kotlin.jvm.internal.r.b(this.f23389d, b0Var.f23389d) && kotlin.jvm.internal.r.b(this.f23390e, b0Var.f23390e) && this.f23391f == b0Var.f23391f) {
            return true;
        }
        return false;
    }

    public final int f() {
        return this.f23391f;
    }

    public final AdData g() {
        return this.f23402q;
    }

    public final IronSource.AD_UNIT h() {
        return this.f23393h;
    }

    public int hashCode() {
        return (((((((((this.f23386a.hashCode() * 31) + this.f23387b.hashCode()) * 31) + this.f23388c.hashCode()) * 31) + this.f23389d.hashCode()) * 31) + this.f23390e.hashCode()) * 31) + Integer.hashCode(this.f23391f);
    }

    public final w1 i() {
        return this.f23386a;
    }

    public final c3 j() {
        return this.f23389d;
    }

    public final j5 k() {
        return this.f23388c;
    }

    public final String l() {
        return this.f23397l;
    }

    public final String m() {
        return this.f23395j;
    }

    public final m5 n() {
        return this.f23390e;
    }

    public final int o() {
        return this.f23396k;
    }

    public final m5 p() {
        return this.f23398m;
    }

    public final JSONObject q() {
        return this.f23394i;
    }

    public final String r() {
        return this.f23399n;
    }

    public final int s() {
        return this.f23401p;
    }

    public final i0 t() {
        return this.f23392g;
    }

    public String toString() {
        return "AdInstanceData(adUnitData=" + this.f23386a + ", providerSettings=" + this.f23387b + ", auctionData=" + this.f23388c + ", adapterConfig=" + this.f23389d + ", auctionResponseItem=" + this.f23390e + ", sessionDepth=" + this.f23391f + ')';
    }

    public final NetworkSettings u() {
        return this.f23387b;
    }

    public final int v() {
        return this.f23391f;
    }

    public final String w() {
        return this.f23400o;
    }

    public final b0 a(w1 adUnitData, NetworkSettings providerSettings, j5 auctionData, c3 adapterConfig, m5 auctionResponseItem, int i10) {
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        kotlin.jvm.internal.r.g(auctionData, "auctionData");
        kotlin.jvm.internal.r.g(adapterConfig, "adapterConfig");
        kotlin.jvm.internal.r.g(auctionResponseItem, "auctionResponseItem");
        return new b0(adUnitData, providerSettings, auctionData, adapterConfig, auctionResponseItem, i10);
    }

    public final w1 a() {
        return this.f23386a;
    }

    public final void a(q1.a performance) {
        kotlin.jvm.internal.r.g(performance, "performance");
        this.f23392g.b(performance);
    }
}
