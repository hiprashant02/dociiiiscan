package com.ironsource;

import com.ironsource.b9;
import com.ironsource.fh;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public interface u3 {

    /* renamed from: a  reason: collision with root package name */
    public static final b f27892a = b.f27908a;

    /* loaded from: classes4.dex */
    public interface a extends u3 {

        /* renamed from: com.ironsource.u3$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0420a implements a {

            /* renamed from: b  reason: collision with root package name */
            private final String f27893b;

            /* renamed from: c  reason: collision with root package name */
            private final String f27894c;

            /* renamed from: d  reason: collision with root package name */
            private final fh.e f27895d;

            /* renamed from: e  reason: collision with root package name */
            private final String f27896e;

            /* renamed from: f  reason: collision with root package name */
            private final String f27897f;

            /* renamed from: g  reason: collision with root package name */
            private final C0421a f27898g;

            /* renamed from: h  reason: collision with root package name */
            private final int f27899h;

            /* renamed from: i  reason: collision with root package name */
            private final int f27900i;

            /* renamed from: com.ironsource.u3$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes4.dex */
            public static final class C0421a {

                /* renamed from: a  reason: collision with root package name */
                private final int f27901a;

                /* renamed from: b  reason: collision with root package name */
                private final int f27902b;

                public C0421a(int i10, int i11) {
                    this.f27901a = i10;
                    this.f27902b = i11;
                }

                public final int a() {
                    return this.f27901a;
                }

                public final int b() {
                    return this.f27902b;
                }

                public final int c() {
                    return this.f27901a;
                }

                public final int d() {
                    return this.f27902b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0421a)) {
                        return false;
                    }
                    C0421a c0421a = (C0421a) obj;
                    if (this.f27901a == c0421a.f27901a && this.f27902b == c0421a.f27902b) {
                        return true;
                    }
                    return false;
                }

                public int hashCode() {
                    return (Integer.hashCode(this.f27901a) * 31) + Integer.hashCode(this.f27902b);
                }

                public String toString() {
                    return "Coordinates(x=" + this.f27901a + ", y=" + this.f27902b + ')';
                }

                public final C0421a a(int i10, int i11) {
                    return new C0421a(i10, i11);
                }

                public static /* synthetic */ C0421a a(C0421a c0421a, int i10, int i11, int i12, Object obj) {
                    if ((i12 & 1) != 0) {
                        i10 = c0421a.f27901a;
                    }
                    if ((i12 & 2) != 0) {
                        i11 = c0421a.f27902b;
                    }
                    return c0421a.a(i10, i11);
                }
            }

            public C0420a(String successCallback, String failCallback, fh.e productType, String demandSourceName, String url, C0421a coordinates, int i10, int i11) {
                kotlin.jvm.internal.r.g(successCallback, "successCallback");
                kotlin.jvm.internal.r.g(failCallback, "failCallback");
                kotlin.jvm.internal.r.g(productType, "productType");
                kotlin.jvm.internal.r.g(demandSourceName, "demandSourceName");
                kotlin.jvm.internal.r.g(url, "url");
                kotlin.jvm.internal.r.g(coordinates, "coordinates");
                this.f27893b = successCallback;
                this.f27894c = failCallback;
                this.f27895d = productType;
                this.f27896e = demandSourceName;
                this.f27897f = url;
                this.f27898g = coordinates;
                this.f27899h = i10;
                this.f27900i = i11;
            }

            @Override // com.ironsource.u3
            public fh.e b() {
                return this.f27895d;
            }

            @Override // com.ironsource.u3
            public String c() {
                return this.f27893b;
            }

            @Override // com.ironsource.u3
            public String d() {
                return this.f27896e;
            }

            public final String e() {
                return this.f27893b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0420a)) {
                    return false;
                }
                C0420a c0420a = (C0420a) obj;
                if (kotlin.jvm.internal.r.b(this.f27893b, c0420a.f27893b) && kotlin.jvm.internal.r.b(this.f27894c, c0420a.f27894c) && this.f27895d == c0420a.f27895d && kotlin.jvm.internal.r.b(this.f27896e, c0420a.f27896e) && kotlin.jvm.internal.r.b(this.f27897f, c0420a.f27897f) && kotlin.jvm.internal.r.b(this.f27898g, c0420a.f27898g) && this.f27899h == c0420a.f27899h && this.f27900i == c0420a.f27900i) {
                    return true;
                }
                return false;
            }

            public final String f() {
                return this.f27894c;
            }

            public final fh.e g() {
                return this.f27895d;
            }

            @Override // com.ironsource.u3.a
            public String getUrl() {
                return this.f27897f;
            }

            public final String h() {
                return this.f27896e;
            }

            public int hashCode() {
                return (((((((((((((this.f27893b.hashCode() * 31) + this.f27894c.hashCode()) * 31) + this.f27895d.hashCode()) * 31) + this.f27896e.hashCode()) * 31) + this.f27897f.hashCode()) * 31) + this.f27898g.hashCode()) * 31) + Integer.hashCode(this.f27899h)) * 31) + Integer.hashCode(this.f27900i);
            }

            public final String i() {
                return this.f27897f;
            }

            public final C0421a j() {
                return this.f27898g;
            }

            public final int k() {
                return this.f27899h;
            }

            public final int l() {
                return this.f27900i;
            }

            public final int m() {
                return this.f27899h;
            }

            public final C0421a n() {
                return this.f27898g;
            }

            public final int o() {
                return this.f27900i;
            }

            public String toString() {
                return "Click(successCallback=" + this.f27893b + ", failCallback=" + this.f27894c + ", productType=" + this.f27895d + ", demandSourceName=" + this.f27896e + ", url=" + this.f27897f + ", coordinates=" + this.f27898g + ", action=" + this.f27899h + ", metaState=" + this.f27900i + ')';
            }

            public final C0420a a(String successCallback, String failCallback, fh.e productType, String demandSourceName, String url, C0421a coordinates, int i10, int i11) {
                kotlin.jvm.internal.r.g(successCallback, "successCallback");
                kotlin.jvm.internal.r.g(failCallback, "failCallback");
                kotlin.jvm.internal.r.g(productType, "productType");
                kotlin.jvm.internal.r.g(demandSourceName, "demandSourceName");
                kotlin.jvm.internal.r.g(url, "url");
                kotlin.jvm.internal.r.g(coordinates, "coordinates");
                return new C0420a(successCallback, failCallback, productType, demandSourceName, url, coordinates, i10, i11);
            }

            @Override // com.ironsource.u3
            public String a() {
                return this.f27894c;
            }
        }

        /* loaded from: classes4.dex */
        public static final class b implements a {

            /* renamed from: b  reason: collision with root package name */
            private final String f27903b;

            /* renamed from: c  reason: collision with root package name */
            private final String f27904c;

            /* renamed from: d  reason: collision with root package name */
            private final fh.e f27905d;

            /* renamed from: e  reason: collision with root package name */
            private final String f27906e;

            /* renamed from: f  reason: collision with root package name */
            private final String f27907f;

            public b(String successCallback, String failCallback, fh.e productType, String demandSourceName, String url) {
                kotlin.jvm.internal.r.g(successCallback, "successCallback");
                kotlin.jvm.internal.r.g(failCallback, "failCallback");
                kotlin.jvm.internal.r.g(productType, "productType");
                kotlin.jvm.internal.r.g(demandSourceName, "demandSourceName");
                kotlin.jvm.internal.r.g(url, "url");
                this.f27903b = successCallback;
                this.f27904c = failCallback;
                this.f27905d = productType;
                this.f27906e = demandSourceName;
                this.f27907f = url;
            }

            public static /* synthetic */ b a(b bVar, String str, String str2, fh.e eVar, String str3, String str4, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = bVar.f27903b;
                }
                if ((i10 & 2) != 0) {
                    str2 = bVar.f27904c;
                }
                String str5 = str2;
                if ((i10 & 4) != 0) {
                    eVar = bVar.f27905d;
                }
                fh.e eVar2 = eVar;
                if ((i10 & 8) != 0) {
                    str3 = bVar.f27906e;
                }
                String str6 = str3;
                if ((i10 & 16) != 0) {
                    str4 = bVar.f27907f;
                }
                return bVar.a(str, str5, eVar2, str6, str4);
            }

            @Override // com.ironsource.u3
            public fh.e b() {
                return this.f27905d;
            }

            @Override // com.ironsource.u3
            public String c() {
                return this.f27903b;
            }

            @Override // com.ironsource.u3
            public String d() {
                return this.f27906e;
            }

            public final String e() {
                return this.f27903b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                if (kotlin.jvm.internal.r.b(this.f27903b, bVar.f27903b) && kotlin.jvm.internal.r.b(this.f27904c, bVar.f27904c) && this.f27905d == bVar.f27905d && kotlin.jvm.internal.r.b(this.f27906e, bVar.f27906e) && kotlin.jvm.internal.r.b(this.f27907f, bVar.f27907f)) {
                    return true;
                }
                return false;
            }

            public final String f() {
                return this.f27904c;
            }

            public final fh.e g() {
                return this.f27905d;
            }

            @Override // com.ironsource.u3.a
            public String getUrl() {
                return this.f27907f;
            }

            public final String h() {
                return this.f27906e;
            }

            public int hashCode() {
                return (((((((this.f27903b.hashCode() * 31) + this.f27904c.hashCode()) * 31) + this.f27905d.hashCode()) * 31) + this.f27906e.hashCode()) * 31) + this.f27907f.hashCode();
            }

            public final String i() {
                return this.f27907f;
            }

            public String toString() {
                return "Impression(successCallback=" + this.f27903b + ", failCallback=" + this.f27904c + ", productType=" + this.f27905d + ", demandSourceName=" + this.f27906e + ", url=" + this.f27907f + ')';
            }

            public final b a(String successCallback, String failCallback, fh.e productType, String demandSourceName, String url) {
                kotlin.jvm.internal.r.g(successCallback, "successCallback");
                kotlin.jvm.internal.r.g(failCallback, "failCallback");
                kotlin.jvm.internal.r.g(productType, "productType");
                kotlin.jvm.internal.r.g(demandSourceName, "demandSourceName");
                kotlin.jvm.internal.r.g(url, "url");
                return new b(successCallback, failCallback, productType, demandSourceName, url);
            }

            @Override // com.ironsource.u3
            public String a() {
                return this.f27904c;
            }
        }

        String getUrl();
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ b f27908a = new b();

        private b() {
        }

        private final a a(JSONObject jSONObject) {
            String successCallback = jSONObject.getString("success");
            String failCallback = jSONObject.getString(b9.f.f23576e);
            String demandSourceName = jSONObject.getString("demandSourceName");
            String string = jSONObject.getString(b9.h.f23632m);
            kotlin.jvm.internal.r.f(string, "json.getString(ParametersKeys.PRODUCT_TYPE)");
            fh.e valueOf = fh.e.valueOf(string);
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            String url = jSONObject2.getString("url");
            String optString = jSONObject2.optString("type");
            if (kotlin.jvm.internal.r.b(optString, "click")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(c9.f23822f);
                int i10 = jSONObject3.getInt(c9.f23823g);
                int i11 = jSONObject3.getInt(c9.f23824h);
                int optInt = jSONObject2.optInt("action", 0);
                int optInt2 = jSONObject2.optInt(c9.f23826j, 0);
                kotlin.jvm.internal.r.f(successCallback, "successCallback");
                kotlin.jvm.internal.r.f(failCallback, "failCallback");
                kotlin.jvm.internal.r.f(demandSourceName, "demandSourceName");
                kotlin.jvm.internal.r.f(url, "url");
                return new a.C0420a(successCallback, failCallback, valueOf, demandSourceName, url, new a.C0420a.C0421a(i10, i11), optInt, optInt2);
            } else if (!kotlin.jvm.internal.r.b(optString, "impression")) {
                throw new IllegalArgumentException("JSON does not contain valid type: " + jSONObject2.optString("type"));
            } else {
                kotlin.jvm.internal.r.f(successCallback, "successCallback");
                kotlin.jvm.internal.r.f(failCallback, "failCallback");
                kotlin.jvm.internal.r.f(demandSourceName, "demandSourceName");
                kotlin.jvm.internal.r.f(url, "url");
                return new a.b(successCallback, failCallback, valueOf, demandSourceName, url);
            }
        }

        public final u3 a(String jsonString) {
            kotlin.jvm.internal.r.g(jsonString, "jsonString");
            JSONObject jSONObject = new JSONObject(jsonString);
            String optString = jSONObject.optString("type", "none");
            if (kotlin.jvm.internal.r.b(optString, c9.f23819c)) {
                return a(jSONObject);
            }
            throw new IllegalArgumentException("unsupported message type: " + optString);
        }
    }

    static u3 a(String str) {
        return f27892a.a(str);
    }

    String a();

    fh.e b();

    String c();

    String d();
}
