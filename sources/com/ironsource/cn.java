package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.o2;
import java.util.List;
/* loaded from: classes4.dex */
public final class cn extends u0 {

    /* renamed from: s  reason: collision with root package name */
    private final String f23881s;

    /* renamed from: t  reason: collision with root package name */
    private final List<NetworkSettings> f23882t;

    /* renamed from: u  reason: collision with root package name */
    private final sm f23883u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public cn(String str, List<? extends NetworkSettings> list, sm configs) {
        super(IronSource.AD_UNIT.NATIVE_AD, str, list, configs.d(), configs.b(), (int) (configs.c() / 1000), configs.a(), configs.f(), -1, new o2(o2.a.MANUAL, configs.d().j(), configs.d().b(), -1L), new i2(-1L), configs.h(), configs.i(), configs.k(), configs.j(), false, 32768, null);
        kotlin.jvm.internal.r.g(configs, "configs");
        this.f23881s = str;
        this.f23882t = list;
        this.f23883u = configs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ cn a(cn cnVar, String str, List list, sm smVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cnVar.f23881s;
        }
        if ((i10 & 2) != 0) {
            list = cnVar.f23882t;
        }
        if ((i10 & 4) != 0) {
            smVar = cnVar.f23883u;
        }
        return cnVar.a(str, list, smVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cn)) {
            return false;
        }
        cn cnVar = (cn) obj;
        if (kotlin.jvm.internal.r.b(this.f23881s, cnVar.f23881s) && kotlin.jvm.internal.r.b(this.f23882t, cnVar.f23882t) && kotlin.jvm.internal.r.b(this.f23883u, cnVar.f23883u)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        String str = this.f23881s;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        List<NetworkSettings> list = this.f23882t;
        if (list != null) {
            i10 = list.hashCode();
        }
        return ((i11 + i10) * 31) + this.f23883u.hashCode();
    }

    @Override // com.ironsource.u0
    public List<NetworkSettings> j() {
        return this.f23882t;
    }

    @Override // com.ironsource.u0
    public String o() {
        return this.f23881s;
    }

    public final String s() {
        return this.f23881s;
    }

    public final List<NetworkSettings> t() {
        return this.f23882t;
    }

    public String toString() {
        return "NativeAdManagerData(userId=" + this.f23881s + ", providerList=" + this.f23882t + ", configs=" + this.f23883u + ')';
    }

    public final sm u() {
        return this.f23883u;
    }

    public final sm v() {
        return this.f23883u;
    }

    public final cn a(String str, List<? extends NetworkSettings> list, sm configs) {
        kotlin.jvm.internal.r.g(configs, "configs");
        return new cn(str, list, configs);
    }
}
