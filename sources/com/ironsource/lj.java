package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.w1;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class lj extends w1 {

    /* renamed from: z  reason: collision with root package name */
    public static final a f25189z = new a(null);

    /* renamed from: t  reason: collision with root package name */
    private final f1 f25190t;

    /* renamed from: u  reason: collision with root package name */
    private final boolean f25191u;

    /* renamed from: v  reason: collision with root package name */
    private final v1 f25192v;

    /* renamed from: w  reason: collision with root package name */
    private final nj f25193w;

    /* renamed from: x  reason: collision with root package name */
    private final String f25194x;

    /* renamed from: y  reason: collision with root package name */
    private final String f25195y;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final lj a(f1 adProperties, fl flVar, boolean z10) {
            s8 s8Var;
            List<ao> j10;
            int t10;
            ms d10;
            kotlin.jvm.internal.r.g(adProperties, "adProperties");
            w1.a aVar = w1.f28176r;
            nj njVar = null;
            if (flVar != null && (d10 = flVar.d()) != null) {
                s8Var = d10.c();
            } else {
                s8Var = null;
            }
            if (s8Var != null) {
                njVar = s8Var.d();
            }
            if (njVar != null) {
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
                return new lj(adProperties, z10, new v1(userIdForNetworks, arrayList, b10), njVar);
            }
            throw new IllegalStateException("Error getting " + adProperties.a() + " configurations");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public lj(com.ironsource.f1 r25, boolean r26, com.ironsource.v1 r27, com.ironsource.nj r28) {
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
            com.ironsource.o5 r7 = r28.g()
            r6 = r7
            java.lang.String r8 = "configs.interstitialAuctionSettings"
            kotlin.jvm.internal.r.f(r7, r8)
            int r7 = r28.c()
            int r8 = r28.d()
            boolean r9 = r28.f()
            int r10 = r28.b()
            com.ironsource.o2 r16 = new com.ironsource.o2
            r12 = r16
            com.ironsource.o2$a r17 = com.ironsource.o2.a.MANUAL
            com.ironsource.o5 r18 = r28.g()
            long r18 = r18.j()
            com.ironsource.o5 r20 = r28.g()
            long r20 = r20.b()
            r22 = -1
            r16.<init>(r17, r18, r20, r22)
            long r16 = r28.h()
            r13 = r16
            boolean r16 = r28.k()
            r15 = r16
            boolean r16 = r28.m()
            boolean r17 = r28.l()
            r18 = -1
            r11 = r18
            r18 = 0
            r19 = 65536(0x10000, float:9.18355E-41)
            r20 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20)
            r0.f25190t = r1
            r1 = r26
            r0.f25191u = r1
            r1 = r27
            r0.f25192v = r1
            r1 = r28
            r0.f25193w = r1
            java.lang.String r1 = "IS"
            r0.f25194x = r1
            java.lang.String r1 = "MADU_IS"
            r0.f25195y = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.lj.<init>(com.ironsource.f1, boolean, com.ironsource.v1, com.ironsource.nj):void");
    }

    public final v1 A() {
        return this.f25192v;
    }

    public final nj B() {
        return this.f25193w;
    }

    public final lj a(f1 adProperties, boolean z10, v1 adUnitCommonData, nj configs) {
        kotlin.jvm.internal.r.g(adProperties, "adProperties");
        kotlin.jvm.internal.r.g(adUnitCommonData, "adUnitCommonData");
        kotlin.jvm.internal.r.g(configs, "configs");
        return new lj(adProperties, z10, adUnitCommonData, configs);
    }

    @Override // com.ironsource.w1
    public f1 b() {
        return this.f25190t;
    }

    @Override // com.ironsource.w1
    public String c() {
        return this.f25194x;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lj)) {
            return false;
        }
        lj ljVar = (lj) obj;
        if (kotlin.jvm.internal.r.b(this.f25190t, ljVar.f25190t) && this.f25191u == ljVar.f25191u && kotlin.jvm.internal.r.b(this.f25192v, ljVar.f25192v) && kotlin.jvm.internal.r.b(this.f25193w, ljVar.f25193w)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.f25190t.hashCode() * 31;
        boolean z10 = this.f25191u;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        return ((((hashCode + i10) * 31) + this.f25192v.hashCode()) * 31) + this.f25193w.hashCode();
    }

    @Override // com.ironsource.w1
    public String j() {
        return this.f25195y;
    }

    public String toString() {
        return "InterstitialAdUnitData(adProperties=" + this.f25190t + ", isPublisherLoad=" + this.f25191u + ", adUnitCommonData=" + this.f25192v + ", configs=" + this.f25193w + ')';
    }

    @Override // com.ironsource.w1
    public boolean u() {
        return this.f25191u;
    }

    public final f1 w() {
        return this.f25190t;
    }

    public final boolean x() {
        return this.f25191u;
    }

    public final v1 y() {
        return this.f25192v;
    }

    public final nj z() {
        return this.f25193w;
    }

    public static /* synthetic */ lj a(lj ljVar, f1 f1Var, boolean z10, v1 v1Var, nj njVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f1Var = ljVar.f25190t;
        }
        if ((i10 & 2) != 0) {
            z10 = ljVar.f25191u;
        }
        if ((i10 & 4) != 0) {
            v1Var = ljVar.f25192v;
        }
        if ((i10 & 8) != 0) {
            njVar = ljVar.f25193w;
        }
        return ljVar.a(f1Var, z10, v1Var, njVar);
    }

    @Override // com.ironsource.w1
    public JSONObject b(NetworkSettings providerSettings) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        JSONObject interstitialSettings = providerSettings.getInterstitialSettings();
        kotlin.jvm.internal.r.f(interstitialSettings, "providerSettings.interstitialSettings");
        return interstitialSettings;
    }
}
