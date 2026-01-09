package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.sdk.controller.f;
import java.util.Date;
import java.util.Objects;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class o0 {

    /* renamed from: f  reason: collision with root package name */
    public static final a f26431f = new a(null);

    /* renamed from: g  reason: collision with root package name */
    public static final String f26432g = "0";

    /* renamed from: h  reason: collision with root package name */
    public static final String f26433h = "0";

    /* renamed from: i  reason: collision with root package name */
    public static final String f26434i = "0";

    /* renamed from: j  reason: collision with root package name */
    public static final String f26435j = "0";

    /* renamed from: a  reason: collision with root package name */
    private final sj f26436a;

    /* renamed from: b  reason: collision with root package name */
    private jg f26437b;

    /* renamed from: c  reason: collision with root package name */
    private String f26438c;

    /* renamed from: d  reason: collision with root package name */
    private n1 f26439d;

    /* renamed from: e  reason: collision with root package name */
    private double f26440e;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public o0(sj adInstance) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        this.f26436a = adInstance;
        this.f26437b = jg.UnknownProvider;
        this.f26438c = "0";
        this.f26439d = n1.LOAD_REQUEST;
        this.f26440e = new Date().getTime() / 1000.0d;
    }

    public static /* synthetic */ o0 a(o0 o0Var, sj sjVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sjVar = o0Var.f26436a;
        }
        return o0Var.a(sjVar);
    }

    public final IronSource.AD_UNIT b() {
        if (this.f26436a.i()) {
            return IronSource.AD_UNIT.BANNER;
        }
        if (this.f26436a.n()) {
            return IronSource.AD_UNIT.REWARDED_VIDEO;
        }
        return IronSource.AD_UNIT.INTERSTITIAL;
    }

    public final String c() {
        String e10 = this.f26436a.e();
        kotlin.jvm.internal.r.f(e10, "adInstance.id");
        return e10;
    }

    public final sj d() {
        return this.f26436a;
    }

    public final jg e() {
        return this.f26437b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        if (kotlin.jvm.internal.r.b(c(), o0Var.c()) && kotlin.jvm.internal.r.b(g(), o0Var.g()) && b() == o0Var.b() && kotlin.jvm.internal.r.b(i(), o0Var.i()) && this.f26437b == o0Var.f26437b && kotlin.jvm.internal.r.b(this.f26438c, o0Var.f26438c) && this.f26439d == o0Var.f26439d) {
            return true;
        }
        return false;
    }

    public final n1 f() {
        return this.f26439d;
    }

    public final String g() {
        String c10 = this.f26436a.c();
        if (c10 == null) {
            return "0";
        }
        return c10;
    }

    public final String h() {
        return this.f26438c;
    }

    public int hashCode() {
        return Objects.hash(c(), g(), b(), i(), this.f26437b, this.f26438c, this.f26439d, Double.valueOf(this.f26440e));
    }

    public final String i() {
        String g10 = this.f26436a.g();
        kotlin.jvm.internal.r.f(g10, "adInstance.name");
        return g10;
    }

    public final double j() {
        return this.f26440e;
    }

    public String toString() {
        String jSONObject = new JSONObject().put(f.b.f27260c, c()).put("advertiserBundleId", this.f26438c).put("adProvider", this.f26437b.ordinal()).put("adStatus", this.f26439d.ordinal()).put("lastStatusUpdateTimeStamp", (long) this.f26440e).put("adUnitId", g()).put(ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, b().toString()).put("instanceId", i()).toString();
        kotlin.jvm.internal.r.f(jSONObject, "JSONObject()\n        .pu…ceId)\n        .toString()");
        return jSONObject;
    }

    public final o0 a(sj adInstance) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        return new o0(adInstance);
    }

    public final sj a() {
        return this.f26436a;
    }

    public final void a(double d10) {
        this.f26440e = d10;
    }

    public final void a(jg jgVar) {
        kotlin.jvm.internal.r.g(jgVar, "<set-?>");
        this.f26437b = jgVar;
    }

    public final void a(n1 n1Var) {
        kotlin.jvm.internal.r.g(n1Var, "<set-?>");
        this.f26439d = n1Var;
    }

    public final void a(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f26438c = str;
    }
}
