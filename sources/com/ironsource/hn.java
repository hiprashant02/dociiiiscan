package com.ironsource;

import com.facebook.spectrum.image.ImageSize;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.o2;
import com.ironsource.w1;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class hn extends w1 {

    /* renamed from: y  reason: collision with root package name */
    public static final a f24699y = new a(null);

    /* renamed from: t  reason: collision with root package name */
    private final f1 f24700t;

    /* renamed from: u  reason: collision with root package name */
    private final v1 f24701u;

    /* renamed from: v  reason: collision with root package name */
    private final sm f24702v;

    /* renamed from: w  reason: collision with root package name */
    private final String f24703w;

    /* renamed from: x  reason: collision with root package name */
    private final String f24704x;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final hn a(f1 adProperties, fl flVar) {
            s8 s8Var;
            List<ao> j10;
            int t10;
            ms d10;
            kotlin.jvm.internal.r.g(adProperties, "adProperties");
            w1.a aVar = w1.f28176r;
            sm smVar = null;
            if (flVar != null && (d10 = flVar.d()) != null) {
                s8Var = d10.c();
            } else {
                s8Var = null;
            }
            if (s8Var != null) {
                smVar = s8Var.e();
            }
            if (smVar != null) {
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
                return new hn(adProperties, new v1(userIdForNetworks, arrayList, b10), smVar);
            }
            throw new IllegalStateException("Error getting " + adProperties.a() + " configurations");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn(f1 adProperties, v1 adUnitCommonData, sm configs) {
        super(adProperties, true, adUnitCommonData.f(), adUnitCommonData.d(), adUnitCommonData.e(), configs.d(), configs.b(), (int) (configs.c() / 1000), configs.a(), configs.f(), -1, new o2(o2.a.MANUAL, configs.d().j(), configs.d().b(), -1L), configs.h(), configs.i(), configs.k(), configs.j(), false, ImageSize.MAX_IMAGE_SIDE_DIMENSION, null);
        kotlin.jvm.internal.r.g(adProperties, "adProperties");
        kotlin.jvm.internal.r.g(adUnitCommonData, "adUnitCommonData");
        kotlin.jvm.internal.r.g(configs, "configs");
        this.f24700t = adProperties;
        this.f24701u = adUnitCommonData;
        this.f24702v = configs;
        this.f24703w = "NA";
        this.f24704x = gl.f24593e;
    }

    public final sm A() {
        return this.f24702v;
    }

    public final hn a(f1 adProperties, v1 adUnitCommonData, sm configs) {
        kotlin.jvm.internal.r.g(adProperties, "adProperties");
        kotlin.jvm.internal.r.g(adUnitCommonData, "adUnitCommonData");
        kotlin.jvm.internal.r.g(configs, "configs");
        return new hn(adProperties, adUnitCommonData, configs);
    }

    @Override // com.ironsource.w1
    public f1 b() {
        return this.f24700t;
    }

    @Override // com.ironsource.w1
    public String c() {
        return this.f24703w;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hn)) {
            return false;
        }
        hn hnVar = (hn) obj;
        if (kotlin.jvm.internal.r.b(this.f24700t, hnVar.f24700t) && kotlin.jvm.internal.r.b(this.f24701u, hnVar.f24701u) && kotlin.jvm.internal.r.b(this.f24702v, hnVar.f24702v)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.f24700t.hashCode() * 31) + this.f24701u.hashCode()) * 31) + this.f24702v.hashCode();
    }

    @Override // com.ironsource.w1
    public String j() {
        return this.f24704x;
    }

    public String toString() {
        return "NativeAdUnitData(adProperties=" + this.f24700t + ", adUnitCommonData=" + this.f24701u + ", configs=" + this.f24702v + ')';
    }

    public final f1 w() {
        return this.f24700t;
    }

    public final v1 x() {
        return this.f24701u;
    }

    public final sm y() {
        return this.f24702v;
    }

    public final v1 z() {
        return this.f24701u;
    }

    public static /* synthetic */ hn a(hn hnVar, f1 f1Var, v1 v1Var, sm smVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f1Var = hnVar.f24700t;
        }
        if ((i10 & 2) != 0) {
            v1Var = hnVar.f24701u;
        }
        if ((i10 & 4) != 0) {
            smVar = hnVar.f24702v;
        }
        return hnVar.a(f1Var, v1Var, smVar);
    }

    @Override // com.ironsource.w1
    public JSONObject b(NetworkSettings providerSettings) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        JSONObject nativeAdSettings = providerSettings.getNativeAdSettings();
        kotlin.jvm.internal.r.f(nativeAdSettings, "providerSettings.nativeAdSettings");
        return nativeAdSettings;
    }
}
