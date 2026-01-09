package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
/* loaded from: classes4.dex */
public final class jj extends u0 {

    /* renamed from: s  reason: collision with root package name */
    private final String f24945s;

    /* renamed from: t  reason: collision with root package name */
    private final List<NetworkSettings> f24946t;

    /* renamed from: u  reason: collision with root package name */
    private final nj f24947u;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public jj(java.lang.String r25, java.util.List<? extends com.ironsource.mediationsdk.model.NetworkSettings> r26, com.ironsource.nj r27) {
        /*
            r24 = this;
            r9 = r24
            r15 = r27
            r0 = r24
            r2 = r25
            r3 = r26
            java.lang.String r1 = "configs"
            kotlin.jvm.internal.r.g(r15, r1)
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.INTERSTITIAL
            com.ironsource.o5 r5 = r27.g()
            r4 = r5
            java.lang.String r6 = "configs.interstitialAuctionSettings"
            kotlin.jvm.internal.r.f(r5, r6)
            int r5 = r27.c()
            int r6 = r27.d()
            boolean r7 = r27.f()
            int r8 = r27.b()
            com.ironsource.o2 r16 = new com.ironsource.o2
            r10 = r16
            com.ironsource.o2$a r17 = com.ironsource.o2.a.MANUAL
            com.ironsource.o5 r11 = r27.g()
            long r18 = r11.j()
            com.ironsource.o5 r11 = r27.g()
            long r20 = r11.b()
            r22 = -1
            r16.<init>(r17, r18, r20, r22)
            com.ironsource.i2 r12 = new com.ironsource.i2
            r11 = r12
            r13 = -1
            r12.<init>(r13)
            long r12 = r27.h()
            boolean r14 = r27.k()
            boolean r16 = r27.m()
            r15 = r16
            boolean r16 = r27.l()
            r17 = -1
            r9 = r17
            r17 = 0
            r18 = 32768(0x8000, float:4.5918E-41)
            r19 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r19)
            r1 = r25
            r0.f24945s = r1
            r1 = r26
            r0.f24946t = r1
            r1 = r27
            r0.f24947u = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.jj.<init>(java.lang.String, java.util.List, com.ironsource.nj):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ jj a(jj jjVar, String str, List list, nj njVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jjVar.f24945s;
        }
        if ((i10 & 2) != 0) {
            list = jjVar.f24946t;
        }
        if ((i10 & 4) != 0) {
            njVar = jjVar.f24947u;
        }
        return jjVar.a(str, list, njVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jj)) {
            return false;
        }
        jj jjVar = (jj) obj;
        if (kotlin.jvm.internal.r.b(this.f24945s, jjVar.f24945s) && kotlin.jvm.internal.r.b(this.f24946t, jjVar.f24946t) && kotlin.jvm.internal.r.b(this.f24947u, jjVar.f24947u)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        String str = this.f24945s;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        List<NetworkSettings> list = this.f24946t;
        if (list != null) {
            i10 = list.hashCode();
        }
        return ((i11 + i10) * 31) + this.f24947u.hashCode();
    }

    @Override // com.ironsource.u0
    public List<NetworkSettings> j() {
        return this.f24946t;
    }

    @Override // com.ironsource.u0
    public String o() {
        return this.f24945s;
    }

    public final String s() {
        return this.f24945s;
    }

    public final List<NetworkSettings> t() {
        return this.f24946t;
    }

    public String toString() {
        return "InterstitialAdManagerData(userId=" + this.f24945s + ", providerList=" + this.f24946t + ", configs=" + this.f24947u + ')';
    }

    public final nj u() {
        return this.f24947u;
    }

    public final nj v() {
        return this.f24947u;
    }

    public final jj a(String str, List<? extends NetworkSettings> list, nj configs) {
        kotlin.jvm.internal.r.g(configs, "configs");
        return new jj(str, list, configs);
    }
}
