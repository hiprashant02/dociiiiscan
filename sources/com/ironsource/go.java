package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class go extends bw {

    /* renamed from: e  reason: collision with root package name */
    private final w2 f24600e;

    /* renamed from: f  reason: collision with root package name */
    private final w1 f24601f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go(w2 tools, w1 adUnitData) {
        super(tools, adUnitData);
        kotlin.jvm.internal.r.g(tools, "tools");
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        this.f24600e = tools;
        this.f24601f = adUnitData;
    }

    private final j5 b() {
        return new j5("", new JSONObject(), null, 0, "");
    }

    private final Map<String, h0> c() {
        int t10;
        int d10;
        int b10;
        boolean z10;
        fu f10 = this.f24601f.b().f();
        List<NetworkSettings> m10 = this.f24601f.m();
        ArrayList<NetworkSettings> arrayList = new ArrayList();
        for (Object obj : m10) {
            NetworkSettings networkSettings = (NetworkSettings) obj;
            if ((f10 == null || f10.a(networkSettings, this.f24601f.b().a())) && !networkSettings.isBidder(this.f24601f.b().a())) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList.add(obj);
            }
        }
        t10 = yj.s.t(arrayList, 10);
        d10 = yj.l0.d(t10);
        b10 = ok.g.b(d10, 16);
        LinkedHashMap linkedHashMap = new LinkedHashMap(b10);
        for (NetworkSettings networkSettings2 : arrayList) {
            xj.o a10 = xj.u.a(networkSettings2.getProviderInstanceName(), new h0(this.f24600e, this.f24601f, networkSettings2));
            linkedHashMap.put(a10.c(), a10.d());
        }
        return linkedHashMap;
    }

    private final String d() {
        return "fallback_" + System.currentTimeMillis();
    }

    private final List<m5> e() {
        int t10;
        boolean z10;
        fu f10 = this.f24601f.b().f();
        List<NetworkSettings> m10 = this.f24601f.m();
        ArrayList<NetworkSettings> arrayList = new ArrayList();
        for (Object obj : m10) {
            NetworkSettings networkSettings = (NetworkSettings) obj;
            if ((f10 == null || f10.a(networkSettings, this.f24601f.b().a())) && !networkSettings.isBidder(this.f24601f.b().a())) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList.add(obj);
            }
        }
        t10 = yj.s.t(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(t10);
        for (NetworkSettings networkSettings2 : arrayList) {
            arrayList2.add(new m5(networkSettings2.getProviderInstanceName()));
        }
        return arrayList2;
    }

    public final void a(cw waterfallFetcherListener, int i10, String auctionFallback, d0 adInstanceFactory) {
        kotlin.jvm.internal.r.g(waterfallFetcherListener, "waterfallFetcherListener");
        kotlin.jvm.internal.r.g(auctionFallback, "auctionFallback");
        kotlin.jvm.internal.r.g(adInstanceFactory, "adInstanceFactory");
        a(waterfallFetcherListener, new j5(d(), new JSONObject(), null, i10, auctionFallback), adInstanceFactory);
    }

    private final void a(cw cwVar, j5 j5Var, d0 d0Var) {
        IronLog.INTERNAL.verbose(o1.a(this.f24600e, (String) null, (String) null, 3, (Object) null));
        cwVar.a(a(e(), c(), j5Var, d0Var));
    }

    @Override // com.ironsource.bw
    public void a(d0 adInstanceFactory, cw waterfallFetcherListener) {
        kotlin.jvm.internal.r.g(adInstanceFactory, "adInstanceFactory");
        kotlin.jvm.internal.r.g(waterfallFetcherListener, "waterfallFetcherListener");
        IronLog.INTERNAL.verbose(o1.a(this.f24600e, "auction disabled", (String) null, 2, (Object) null));
        a(waterfallFetcherListener, b(), adInstanceFactory);
    }
}
