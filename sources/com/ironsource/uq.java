package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
/* loaded from: classes4.dex */
public final class uq extends u0 {

    /* renamed from: s  reason: collision with root package name */
    private final String f27968s;

    /* renamed from: t  reason: collision with root package name */
    private final List<NetworkSettings> f27969t;

    /* renamed from: u  reason: collision with root package name */
    private final zq f27970u;

    /* renamed from: v  reason: collision with root package name */
    private final boolean f27971v;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public uq(java.lang.String r21, java.util.List<? extends com.ironsource.mediationsdk.model.NetworkSettings> r22, com.ironsource.zq r23, boolean r24) {
        /*
            r20 = this;
            r15 = r20
            r14 = r23
            r0 = r20
            r2 = r21
            r3 = r22
            java.lang.String r1 = "configs"
            kotlin.jvm.internal.r.g(r14, r1)
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO
            com.ironsource.o5 r5 = r23.k()
            r4 = r5
            java.lang.String r6 = "configs.rewardedVideoAuctionSettings"
            kotlin.jvm.internal.r.f(r5, r6)
            int r5 = r23.g()
            int r6 = r23.h()
            boolean r7 = r23.j()
            int r8 = r23.b()
            int r9 = r23.c()
            com.ironsource.o2 r10 = com.ironsource.vq.a(r23, r24)
            com.ironsource.i2 r12 = new com.ironsource.i2
            r11 = r12
            r13 = -1
            r12.<init>(r13)
            long r12 = r23.l()
            boolean r14 = r23.f()
            boolean r16 = r23.o()
            r15 = r16
            boolean r16 = r23.n()
            r17 = 0
            r18 = 32768(0x8000, float:4.5918E-41)
            r19 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r19)
            r1 = r21
            r0.f27968s = r1
            r1 = r22
            r0.f27969t = r1
            r1 = r23
            r0.f27970u = r1
            r1 = r24
            r0.f27971v = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.uq.<init>(java.lang.String, java.util.List, com.ironsource.zq, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ uq a(uq uqVar, String str, List list, zq zqVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = uqVar.f27968s;
        }
        if ((i10 & 2) != 0) {
            list = uqVar.f27969t;
        }
        if ((i10 & 4) != 0) {
            zqVar = uqVar.f27970u;
        }
        if ((i10 & 8) != 0) {
            z10 = uqVar.f27971v;
        }
        return uqVar.a(str, list, zqVar, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uq)) {
            return false;
        }
        uq uqVar = (uq) obj;
        if (kotlin.jvm.internal.r.b(this.f27968s, uqVar.f27968s) && kotlin.jvm.internal.r.b(this.f27969t, uqVar.f27969t) && kotlin.jvm.internal.r.b(this.f27970u, uqVar.f27970u) && this.f27971v == uqVar.f27971v) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode;
        String str = this.f27968s;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        List<NetworkSettings> list = this.f27969t;
        if (list != null) {
            i10 = list.hashCode();
        }
        int hashCode2 = (((i11 + i10) * 31) + this.f27970u.hashCode()) * 31;
        boolean z10 = this.f27971v;
        int i12 = z10;
        if (z10 != 0) {
            i12 = 1;
        }
        return hashCode2 + i12;
    }

    @Override // com.ironsource.u0
    public List<NetworkSettings> j() {
        return this.f27969t;
    }

    @Override // com.ironsource.u0
    public String o() {
        return this.f27968s;
    }

    public final String s() {
        return this.f27968s;
    }

    public final List<NetworkSettings> t() {
        return this.f27969t;
    }

    public String toString() {
        return "RewardedVideoAdDataManager(userId=" + this.f27968s + ", providerList=" + this.f27969t + ", configs=" + this.f27970u + ", isManual=" + this.f27971v + ')';
    }

    public final zq u() {
        return this.f27970u;
    }

    public final boolean v() {
        return this.f27971v;
    }

    public final zq w() {
        return this.f27970u;
    }

    public final boolean x() {
        return this.f27971v;
    }

    public final uq a(String str, List<? extends NetworkSettings> list, zq configs, boolean z10) {
        kotlin.jvm.internal.r.g(configs, "configs");
        return new uq(str, list, configs, z10);
    }
}
