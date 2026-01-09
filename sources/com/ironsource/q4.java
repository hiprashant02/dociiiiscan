package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.z7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public final class q4 {

    /* renamed from: a */
    private final w2 f26767a;

    /* renamed from: b */
    private final w1 f26768b;

    /* renamed from: c */
    private final Map<String, h0> f26769c;

    /* renamed from: d */
    private final e5 f26770d;

    /* renamed from: e */
    private final List<w7> f26771e;

    /* renamed from: f */
    private final boolean f26772f;

    /* loaded from: classes4.dex */
    public static final class a extends ir {

        /* renamed from: a */
        final /* synthetic */ z7 f26773a;

        /* renamed from: b */
        final /* synthetic */ q4 f26774b;

        /* renamed from: c */
        final /* synthetic */ z7.b f26775c;

        a(z7 z7Var, q4 q4Var, z7.b bVar) {
            this.f26773a = z7Var;
            this.f26774b = q4Var;
            this.f26775c = bVar;
        }

        @Override // com.ironsource.ir
        public void a() {
            this.f26773a.a(this.f26774b.e(), this.f26775c, this.f26774b.f26768b.f(), TimeUnit.MILLISECONDS);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements x7 {
        b() {
            q4.this = r1;
        }

        @Override // com.ironsource.x7
        public void a(NetworkSettings networkSettings) {
            AdapterBaseInterface a10;
            if (!q4.this.h()) {
                a10 = q4.this.a(networkSettings);
            } else {
                a10 = null;
                BaseAdAdapter b10 = q4.this.b(networkSettings != null ? networkSettings.getProviderName() : null);
                if (b10 != null) {
                    a10 = b10.getNetworkAdapter();
                }
            }
            if (a10 != null) {
                q4.this.f26767a.e().g().a(q4.this.a(networkSettings, a10));
            }
        }

        @Override // com.ironsource.x7
        public void a(String str) {
            q4.this.f26767a.e().h().g(str);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements z7.b {

        /* renamed from: b */
        final /* synthetic */ d f26778b;

        c(d dVar) {
            q4.this = r1;
            this.f26778b = dVar;
        }

        public static final void a(q4 this$0, long j10, List biddingDataList, List reachedTimeout, d biddingDataListener) {
            kotlin.jvm.internal.r.g(this$0, "this$0");
            kotlin.jvm.internal.r.g(biddingDataList, "$biddingDataList");
            kotlin.jvm.internal.r.g(reachedTimeout, "$reachedTimeout");
            kotlin.jvm.internal.r.g(biddingDataListener, "$biddingDataListener");
            this$0.a(j10, biddingDataList, reachedTimeout, biddingDataListener);
        }

        @Override // com.ironsource.z7.b
        public void onFailure(String error) {
            kotlin.jvm.internal.r.g(error, "error");
            q4.this.f26767a.a(new p00(q4.this, error, this.f26778b));
        }

        public static final void a(q4 this$0, String error, d biddingDataListener) {
            kotlin.jvm.internal.r.g(this$0, "this$0");
            kotlin.jvm.internal.r.g(error, "$error");
            kotlin.jvm.internal.r.g(biddingDataListener, "$biddingDataListener");
            this$0.f26767a.e().g().a(error);
            biddingDataListener.a(this$0, error);
        }

        @Override // com.ironsource.z7.b
        public void a(List<? extends a8> biddingDataList, long j10, List<String> reachedTimeout) {
            kotlin.jvm.internal.r.g(biddingDataList, "biddingDataList");
            kotlin.jvm.internal.r.g(reachedTimeout, "reachedTimeout");
            q4.this.f26767a.a(new q00(q4.this, j10, biddingDataList, reachedTimeout, this.f26778b));
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
        void a(q4 q4Var);

        void a(q4 q4Var, String str);
    }

    public q4(w2 adTools, w1 adUnitData) {
        AdapterBaseInterface adapterBaseInterface;
        StringBuilder sb2;
        String str;
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        this.f26767a = adTools;
        this.f26768b = adUnitData;
        this.f26769c = a();
        this.f26770d = new e5(adUnitData);
        this.f26771e = new ArrayList();
        this.f26772f = adUnitData.e().p();
        b b10 = b();
        fu f10 = adUnitData.b().f();
        for (NetworkSettings networkSettings : adUnitData.m()) {
            if (f10 == null || f10.a(networkSettings, this.f26768b.b().a())) {
                AdData a10 = this.f26768b.a(networkSettings);
                if (networkSettings.isBidder(this.f26768b.b().a())) {
                    if (this.f26772f) {
                        adapterBaseInterface = b(networkSettings.getProviderName());
                    } else {
                        adapterBaseInterface = a(networkSettings);
                    }
                    if (adapterBaseInterface instanceof y7) {
                        this.f26771e.add(new w7(networkSettings.getInstanceType(this.f26768b.b().a()), networkSettings.getProviderInstanceName(), a10, (y7) adapterBaseInterface, b10, networkSettings));
                    } else {
                        if (adapterBaseInterface == null) {
                            sb2 = new StringBuilder();
                            sb2.append("prepareAuctionCandidates - could not load network adapter ");
                            str = networkSettings.getProviderName();
                        } else {
                            sb2 = new StringBuilder();
                            sb2.append("network adapter ");
                            sb2.append(networkSettings.getProviderName());
                            str = " does not implementing BiddingDataInterface";
                        }
                        sb2.append(str);
                        this.f26767a.e().h().g(sb2.toString());
                    }
                } else {
                    this.f26770d.a(networkSettings);
                }
            }
        }
    }

    public final AdapterBaseInterface a(NetworkSettings networkSettings) {
        return com.ironsource.mediationsdk.c.b().b(networkSettings, this.f26768b.b().a(), this.f26768b.b().b());
    }

    public final BaseAdAdapter<?, ?> b(String str) {
        h0 h0Var = this.f26769c.get(str);
        if (h0Var != null) {
            return h0Var.b();
        }
        return null;
    }

    public final Map<String, h0> c() {
        return this.f26769c;
    }

    public final e5 d() {
        return this.f26770d;
    }

    public final List<w7> e() {
        return this.f26771e;
    }

    public final boolean f() {
        return !this.f26771e.isEmpty();
    }

    public final boolean g() {
        return this.f26770d.d();
    }

    public final boolean h() {
        return this.f26772f;
    }

    private final b b() {
        return new b();
    }

    private final z7.b b(d dVar) {
        return new c(dVar);
    }

    private final Map<String, h0> a() {
        int t10;
        int d10;
        int b10;
        List<NetworkSettings> m10 = this.f26768b.m();
        t10 = yj.s.t(m10, 10);
        d10 = yj.l0.d(t10);
        b10 = ok.g.b(d10, 16);
        LinkedHashMap linkedHashMap = new LinkedHashMap(b10);
        for (NetworkSettings networkSettings : m10) {
            h0 h0Var = new h0(this.f26767a, this.f26768b, networkSettings);
            xj.o a10 = xj.u.a(h0Var.c(), h0Var);
            linkedHashMap.put(a10.c(), a10.d());
        }
        return linkedHashMap;
    }

    public final Map<String, Object> a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        String providerDefaultInstance;
        HashMap hashMap = new HashMap();
        if (networkSettings != null) {
            try {
                providerDefaultInstance = networkSettings.getProviderDefaultInstance();
            } catch (Exception e10) {
                o9.d().a(e10);
                IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getProviderEventData ");
                sb2.append(networkSettings != null ? networkSettings.getProviderDefaultInstance() : null);
                logger.logException(ironSourceTag, sb2.toString(), e10);
            }
        } else {
            providerDefaultInstance = null;
        }
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, providerDefaultInstance);
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, adapterBaseInterface != null ? adapterBaseInterface.getAdapterVersion() : null);
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, adapterBaseInterface != null ? adapterBaseInterface.getNetworkSDKVersion() : null);
        hashMap.put("spId", networkSettings != null ? networkSettings.getSubProviderId() : null);
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        hashMap.put("instanceType", networkSettings != null ? Integer.valueOf(networkSettings.getInstanceType(this.f26768b.b().a())) : null);
        return hashMap;
    }

    private final Map<String, Object> a(String str) {
        AdapterBaseInterface a10;
        NetworkSettings a11 = this.f26768b.a(str);
        if (this.f26772f) {
            BaseAdAdapter<?, ?> b10 = b(str);
            a10 = b10 != null ? b10.getNetworkAdapter() : null;
        } else {
            a10 = a(a11);
        }
        return a(a11, a10);
    }

    public final void a(long j10, List<? extends a8> list, List<String> list2, d dVar) {
        this.f26767a.e().g().a(j10);
        for (a8 a8Var : list) {
            String c10 = a8Var.c();
            kotlin.jvm.internal.r.f(c10, "biddingResponse.instanceName");
            Map<String, Object> a10 = a(c10);
            if (a8Var.a() != null) {
                this.f26770d.a(a8Var);
                this.f26767a.e().g().a(a10, a8Var.e());
            } else {
                this.f26767a.e().g().a(a10, a8Var.e(), a8Var.b());
            }
        }
        for (String str : list2) {
            this.f26767a.e().g().b(a(str), j10);
        }
        dVar.a(this);
    }

    public final void a(d biddingDataListener) {
        kotlin.jvm.internal.r.g(biddingDataListener, "biddingDataListener");
        z7 z7Var = new z7();
        z7.b b10 = b(biddingDataListener);
        this.f26767a.e().g().a();
        this.f26767a.c((ir) new a(z7Var, this, b10));
    }
}
