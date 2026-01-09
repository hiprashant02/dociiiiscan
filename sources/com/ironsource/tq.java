package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.w1;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class tq extends w1 {

    /* renamed from: z  reason: collision with root package name */
    public static final a f27832z = new a(null);

    /* renamed from: t  reason: collision with root package name */
    private final f1 f27833t;

    /* renamed from: u  reason: collision with root package name */
    private final boolean f27834u;

    /* renamed from: v  reason: collision with root package name */
    private final v1 f27835v;

    /* renamed from: w  reason: collision with root package name */
    private final zq f27836w;

    /* renamed from: x  reason: collision with root package name */
    private final String f27837x;

    /* renamed from: y  reason: collision with root package name */
    private final String f27838y;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final tq a(f1 adProperties, fl flVar, boolean z10) {
            s8 s8Var;
            List<ao> j10;
            int t10;
            ms d10;
            kotlin.jvm.internal.r.g(adProperties, "adProperties");
            w1.a aVar = w1.f28176r;
            zq zqVar = null;
            if (flVar != null && (d10 = flVar.d()) != null) {
                s8Var = d10.c();
            } else {
                s8Var = null;
            }
            if (s8Var != null) {
                zqVar = s8Var.f();
            }
            if (zqVar != null) {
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
                return new tq(adProperties, z10, new v1(userIdForNetworks, arrayList, b10), zqVar);
            }
            throw new IllegalStateException("Error getting " + adProperties.a() + " configurations");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public tq(com.ironsource.f1 r25, boolean r26, com.ironsource.v1 r27, com.ironsource.zq r28) {
        /*
            r24 = this;
            r15 = r24
            r13 = r25
            r14 = r27
            r12 = r28
            r0 = r24
            r1 = r25
            r2 = r26
            java.lang.String r3 = "adProperties"
            kotlin.jvm.internal.r.g(r13, r3)
            java.lang.String r3 = "adUnitCommonData"
            kotlin.jvm.internal.r.g(r14, r3)
            java.lang.String r3 = "configs"
            kotlin.jvm.internal.r.g(r12, r3)
            java.lang.String r3 = r27.f()
            java.util.List r4 = r27.d()
            com.ironsource.rk r5 = r27.e()
            com.ironsource.o5 r7 = r28.k()
            r6 = r7
            java.lang.String r8 = "configs.rewardedVideoAuctionSettings"
            kotlin.jvm.internal.r.f(r7, r8)
            int r7 = r28.g()
            int r8 = r28.h()
            boolean r9 = r28.j()
            int r10 = r28.b()
            int r11 = r28.c()
            com.ironsource.o2 r16 = new com.ironsource.o2
            r12 = r16
            com.ironsource.o2$a r17 = com.ironsource.o2.a.MANUAL
            com.ironsource.o5 r18 = r28.k()
            long r18 = r18.j()
            com.ironsource.o5 r20 = r28.k()
            long r20 = r20.b()
            r22 = -1
            r16.<init>(r17, r18, r20, r22)
            long r16 = r28.l()
            r13 = r16
            boolean r16 = r28.f()
            r15 = r16
            boolean r16 = r28.o()
            boolean r17 = r28.n()
            r18 = 0
            r19 = 65536(0x10000, float:9.18355E-41)
            r20 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20)
            r0.f27833t = r1
            r1 = r26
            r0.f27834u = r1
            r1 = r27
            r0.f27835v = r1
            r1 = r28
            r0.f27836w = r1
            java.lang.String r1 = "RV"
            r0.f27837x = r1
            java.lang.String r1 = "MADU_RV"
            r0.f27838y = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.tq.<init>(com.ironsource.f1, boolean, com.ironsource.v1, com.ironsource.zq):void");
    }

    public final v1 A() {
        return this.f27835v;
    }

    public final zq B() {
        return this.f27836w;
    }

    public final tq a(f1 adProperties, boolean z10, v1 adUnitCommonData, zq configs) {
        kotlin.jvm.internal.r.g(adProperties, "adProperties");
        kotlin.jvm.internal.r.g(adUnitCommonData, "adUnitCommonData");
        kotlin.jvm.internal.r.g(configs, "configs");
        return new tq(adProperties, z10, adUnitCommonData, configs);
    }

    @Override // com.ironsource.w1
    public f1 b() {
        return this.f27833t;
    }

    @Override // com.ironsource.w1
    public String c() {
        return this.f27837x;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tq)) {
            return false;
        }
        tq tqVar = (tq) obj;
        if (kotlin.jvm.internal.r.b(this.f27833t, tqVar.f27833t) && this.f27834u == tqVar.f27834u && kotlin.jvm.internal.r.b(this.f27835v, tqVar.f27835v) && kotlin.jvm.internal.r.b(this.f27836w, tqVar.f27836w)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.f27833t.hashCode() * 31;
        boolean z10 = this.f27834u;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        return ((((hashCode + i10) * 31) + this.f27835v.hashCode()) * 31) + this.f27836w.hashCode();
    }

    @Override // com.ironsource.w1
    public String j() {
        return this.f27838y;
    }

    public String toString() {
        return "RewardedAdUnitData(adProperties=" + this.f27833t + ", isPublisherLoad=" + this.f27834u + ", adUnitCommonData=" + this.f27835v + ", configs=" + this.f27836w + ')';
    }

    @Override // com.ironsource.w1
    public boolean u() {
        return this.f27834u;
    }

    public final f1 w() {
        return this.f27833t;
    }

    public final boolean x() {
        return this.f27834u;
    }

    public final v1 y() {
        return this.f27835v;
    }

    public final zq z() {
        return this.f27836w;
    }

    public static /* synthetic */ tq a(tq tqVar, f1 f1Var, boolean z10, v1 v1Var, zq zqVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f1Var = tqVar.f27833t;
        }
        if ((i10 & 2) != 0) {
            z10 = tqVar.f27834u;
        }
        if ((i10 & 4) != 0) {
            v1Var = tqVar.f27835v;
        }
        if ((i10 & 8) != 0) {
            zqVar = tqVar.f27836w;
        }
        return tqVar.a(f1Var, z10, v1Var, zqVar);
    }

    @Override // com.ironsource.w1
    public JSONObject b(NetworkSettings providerSettings) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        JSONObject rewardedVideoSettings = providerSettings.getRewardedVideoSettings();
        kotlin.jvm.internal.r.f(rewardedVideoSettings, "providerSettings.rewardedVideoSettings");
        return rewardedVideoSettings;
    }
}
