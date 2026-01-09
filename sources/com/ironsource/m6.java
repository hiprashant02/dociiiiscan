package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.w1;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class m6 extends w1 {

    /* renamed from: z  reason: collision with root package name */
    public static final a f25307z = new a(null);

    /* renamed from: t  reason: collision with root package name */
    private final j6 f25308t;

    /* renamed from: u  reason: collision with root package name */
    private final boolean f25309u;

    /* renamed from: v  reason: collision with root package name */
    private final v1 f25310v;

    /* renamed from: w  reason: collision with root package name */
    private final u6 f25311w;

    /* renamed from: x  reason: collision with root package name */
    private final String f25312x;

    /* renamed from: y  reason: collision with root package name */
    private final String f25313y;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final m6 a(j6 adProperties, fl flVar, boolean z10) {
            s8 s8Var;
            List<ao> j10;
            int t10;
            ms d10;
            kotlin.jvm.internal.r.g(adProperties, "adProperties");
            w1.a aVar = w1.f28176r;
            u6 u6Var = null;
            if (flVar != null && (d10 = flVar.d()) != null) {
                s8Var = d10.c();
            } else {
                s8Var = null;
            }
            if (s8Var != null) {
                u6Var = s8Var.c();
            }
            if (u6Var != null) {
                if (flVar == null || (j10 = flVar.c(adProperties.d(), adProperties.c())) == null) {
                    j10 = yj.r.j();
                }
                String userIdForNetworks = IronSourceUtils.getUserIdForNetworks();
                t10 = yj.s.t(j10, 10);
                ArrayList arrayList = new ArrayList(t10);
                for (ao aoVar : j10) {
                    arrayList.add(aoVar.f());
                }
                rk b10 = rk.b();
                kotlin.jvm.internal.r.f(b10, "getInstance()");
                return new m6(adProperties, z10, new v1(userIdForNetworks, arrayList, b10), u6Var);
            }
            throw new IllegalStateException("Error getting " + adProperties.a() + " configurations");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public m6(com.ironsource.j6 r25, boolean r26, com.ironsource.v1 r27, com.ironsource.u6 r28) {
        /*
            r24 = this;
            r11 = r24
            r15 = r25
            r13 = r27
            r14 = r28
            r0 = r24
            r1 = r25
            r2 = r26
            java.lang.String r3 = "adProperties"
            kotlin.jvm.internal.r.g(r15, r3)
            java.lang.String r3 = "adUnitCommonData"
            kotlin.jvm.internal.r.g(r13, r3)
            java.lang.String r3 = "configs"
            kotlin.jvm.internal.r.g(r14, r3)
            java.lang.String r3 = r27.f()
            java.util.List r4 = r27.d()
            com.ironsource.rk r5 = r27.e()
            com.ironsource.o5 r7 = r28.d()
            r6 = r7
            java.lang.String r8 = "configs.bannerAuctionSettings"
            kotlin.jvm.internal.r.f(r7, r8)
            int r7 = r28.a()
            long r8 = r28.b()
            r10 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r10
            long r8 = r8 / r10
            int r8 = (int) r8
            boolean r9 = r28.c()
            int r10 = r28.f()
            com.ironsource.o2 r16 = new com.ironsource.o2
            r12 = r16
            com.ironsource.o2$a r17 = com.ironsource.o2.a.MANUAL_WITH_AUTOMATIC_RELOAD
            com.ironsource.o5 r11 = r28.d()
            long r18 = r11.j()
            com.ironsource.o5 r11 = r28.d()
            long r20 = r11.b()
            int r11 = r28.h()
            long r13 = (long) r11
            r22 = 1000(0x3e8, double:4.94E-321)
            long r22 = r22 * r13
            r16.<init>(r17, r18, r20, r22)
            long r13 = r28.e()
            r11 = r27
            boolean r16 = r28.l()
            r15 = r16
            boolean r16 = r28.n()
            boolean r17 = r28.m()
            r18 = -1
            r11 = r18
            r18 = 0
            r19 = 65536(0x10000, float:9.18355E-41)
            r20 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20)
            r0.f25308t = r1
            r1 = r26
            r0.f25309u = r1
            r1 = r27
            r0.f25310v = r1
            r1 = r28
            r0.f25311w = r1
            java.lang.String r1 = "BN"
            r0.f25312x = r1
            java.lang.String r1 = "MADU_BN"
            r0.f25313y = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.m6.<init>(com.ironsource.j6, boolean, com.ironsource.v1, com.ironsource.u6):void");
    }

    @Override // com.ironsource.w1
    /* renamed from: A */
    public j6 b() {
        return this.f25308t;
    }

    public final v1 B() {
        return this.f25310v;
    }

    public final u6 C() {
        return this.f25311w;
    }

    public final m6 a(j6 adProperties, boolean z10, v1 adUnitCommonData, u6 configs) {
        kotlin.jvm.internal.r.g(adProperties, "adProperties");
        kotlin.jvm.internal.r.g(adUnitCommonData, "adUnitCommonData");
        kotlin.jvm.internal.r.g(configs, "configs");
        return new m6(adProperties, z10, adUnitCommonData, configs);
    }

    @Override // com.ironsource.w1
    public String c() {
        return this.f25312x;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m6)) {
            return false;
        }
        m6 m6Var = (m6) obj;
        if (kotlin.jvm.internal.r.b(this.f25308t, m6Var.f25308t) && this.f25309u == m6Var.f25309u && kotlin.jvm.internal.r.b(this.f25310v, m6Var.f25310v) && kotlin.jvm.internal.r.b(this.f25311w, m6Var.f25311w)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.f25308t.hashCode() * 31;
        boolean z10 = this.f25309u;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        return ((((hashCode + i10) * 31) + this.f25310v.hashCode()) * 31) + this.f25311w.hashCode();
    }

    @Override // com.ironsource.w1
    public String j() {
        return this.f25313y;
    }

    public String toString() {
        return "BannerAdUnitData(adProperties=" + this.f25308t + ", isPublisherLoad=" + this.f25309u + ", adUnitCommonData=" + this.f25310v + ", configs=" + this.f25311w + ')';
    }

    @Override // com.ironsource.w1
    public boolean u() {
        return this.f25309u;
    }

    public final j6 w() {
        return this.f25308t;
    }

    public final boolean x() {
        return this.f25309u;
    }

    public final v1 y() {
        return this.f25310v;
    }

    public final u6 z() {
        return this.f25311w;
    }

    public static /* synthetic */ m6 a(m6 m6Var, j6 j6Var, boolean z10, v1 v1Var, u6 u6Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j6Var = m6Var.f25308t;
        }
        if ((i10 & 2) != 0) {
            z10 = m6Var.f25309u;
        }
        if ((i10 & 4) != 0) {
            v1Var = m6Var.f25310v;
        }
        if ((i10 & 8) != 0) {
            u6Var = m6Var.f25311w;
        }
        return m6Var.a(j6Var, z10, v1Var, u6Var);
    }

    @Override // com.ironsource.w1
    public JSONObject b(NetworkSettings providerSettings) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        JSONObject bannerSettings = providerSettings.getBannerSettings();
        kotlin.jvm.internal.r.f(bannerSettings, "providerSettings.bannerSettings");
        return bannerSettings;
    }

    @Override // com.ironsource.w1
    public AdData a(NetworkSettings providerSettings) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        AdData createAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(b(providerSettings), b().a(), r(), new IronSourceBannerLayout(ContextProvider.getInstance().getApplicationContext(), new l1().b(b().g())));
        kotlin.jvm.internal.r.f(createAdDataForNetworkAdapter, "createAdDataForNetworkAd…ze(adProperties.adSize)))");
        return createAdDataForNetworkAdapter;
    }
}
