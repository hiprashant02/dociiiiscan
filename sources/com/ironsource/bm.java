package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class bm {

    /* renamed from: c  reason: collision with root package name */
    public static final a f23743c = new a(null);

    /* renamed from: d  reason: collision with root package name */
    public static final String f23744d = "revenue";

    /* renamed from: e  reason: collision with root package name */
    public static final String f23745e = "precision";

    /* renamed from: a  reason: collision with root package name */
    private final double f23746a;

    /* renamed from: b  reason: collision with root package name */
    private final String f23747b;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final bm a(JSONObject json) {
            kotlin.jvm.internal.r.g(json, "json");
            try {
                double d10 = json.getDouble("revenue");
                String precision = json.getString("precision");
                kotlin.jvm.internal.r.f(precision, "precision");
                return new bm(d10, precision);
            } catch (Exception e10) {
                o9.d().a(e10);
                wt.a(e10);
                return null;
            }
        }
    }

    public bm(double d10, String precision) {
        kotlin.jvm.internal.r.g(precision, "precision");
        this.f23746a = d10;
        this.f23747b = precision;
    }

    public final double a() {
        return this.f23746a;
    }

    public final String b() {
        return this.f23747b;
    }

    public final String c() {
        return this.f23747b;
    }

    public final double d() {
        return this.f23746a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bm)) {
            return false;
        }
        bm bmVar = (bm) obj;
        if (Double.compare(this.f23746a, bmVar.f23746a) == 0 && kotlin.jvm.internal.r.b(this.f23747b, bmVar.f23747b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (Double.hashCode(this.f23746a) * 31) + this.f23747b.hashCode();
    }

    public String toString() {
        return "LoadArmData(revenue=" + this.f23746a + ", precision=" + this.f23747b + ')';
    }

    public final bm a(double d10, String precision) {
        kotlin.jvm.internal.r.g(precision, "precision");
        return new bm(d10, precision);
    }

    public static /* synthetic */ bm a(bm bmVar, double d10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = bmVar.f23746a;
        }
        if ((i10 & 2) != 0) {
            str = bmVar.f23747b;
        }
        return bmVar.a(d10, str);
    }

    public static final bm a(JSONObject jSONObject) {
        return f23743c.a(jSONObject);
    }
}
