package com.ironsource;

import java.util.List;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class t6 {

    /* renamed from: a  reason: collision with root package name */
    private final b f27742a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, b> f27743b;

    /* loaded from: classes4.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.l<JSONObject, b> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f27744a = new a();

        a() {
            super(1);
        }

        @Override // jk.l
        /* renamed from: a */
        public final b invoke(JSONObject it2) {
            kotlin.jvm.internal.r.g(it2, "it");
            return new b(it2);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final Boolean f27745a;

        /* renamed from: b  reason: collision with root package name */
        private final JSONObject f27746b;

        /* renamed from: c  reason: collision with root package name */
        private final int f27747c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f27748d;

        /* renamed from: e  reason: collision with root package name */
        private final float f27749e;

        /* renamed from: f  reason: collision with root package name */
        private final List<String> f27750f;

        public b(JSONObject features) {
            JSONObject jSONObject;
            Boolean bool;
            JSONObject jSONObject2;
            boolean z10;
            float f10;
            List<String> m10;
            kotlin.jvm.internal.r.g(features, "features");
            if (features.has("isLoadWhileShow")) {
                jSONObject = features;
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                bool = Boolean.valueOf(jSONObject.optBoolean("isLoadWhileShow"));
            } else {
                bool = null;
            }
            this.f27745a = bool;
            if (features.has(v6.f28041c)) {
                jSONObject2 = features;
            } else {
                jSONObject2 = null;
            }
            JSONObject optJSONObject = jSONObject2 != null ? jSONObject2.optJSONObject(v6.f28041c) : null;
            this.f27746b = optJSONObject;
            Boolean bool2 = Boolean.TRUE;
            int i10 = 25;
            boolean z11 = true;
            if (!kotlin.jvm.internal.r.b(bool, bool2)) {
                i10 = features.optInt(v6.f28039a, 25);
            } else {
                if (optJSONObject != null && optJSONObject.optBoolean("enabled")) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    int optInt = optJSONObject.optInt(v6.f28042d, 25000);
                    if (optInt == 0) {
                        i10 = 0;
                    } else {
                        i10 = optInt / 1000;
                    }
                }
            }
            this.f27747c = i10;
            if (!kotlin.jvm.internal.r.b(bool, bool2)) {
                z11 = features.optBoolean(v6.f28039a, true);
            } else if (optJSONObject != null) {
                z11 = optJSONObject.optBoolean("enabled", true);
            }
            this.f27748d = z11;
            if (features.has(v6.f28045g)) {
                f10 = features.optInt(v6.f28045g) / 100.0f;
            } else {
                f10 = 0.15f;
            }
            this.f27749e = f10;
            if (!features.has(v6.f28046h)) {
                m10 = yj.r.m(com.ironsource.mediationsdk.l.f25738a, com.ironsource.mediationsdk.l.f25741d);
            } else {
                m10 = nk.b(features.getJSONArray(v6.f28046h));
            }
            kotlin.jvm.internal.r.f(m10, "BANNER_CONFIGURATIONS_AD…ZE_LEADERBOARD)\n        }");
            this.f27750f = m10;
        }

        public final List<String> a() {
            return this.f27750f;
        }

        public final int b() {
            return this.f27747c;
        }

        public final float c() {
            return this.f27749e;
        }

        public final boolean d() {
            return this.f27748d;
        }

        public final Boolean e() {
            return this.f27745a;
        }
    }

    public t6(JSONObject bannerConfigurations) {
        kotlin.jvm.internal.r.g(bannerConfigurations, "bannerConfigurations");
        this.f27742a = new b(bannerConfigurations);
        this.f27743b = new y2(bannerConfigurations).a(a.f27744a);
    }

    public final Map<String, b> a() {
        return this.f27743b;
    }

    public final b b() {
        return this.f27742a;
    }
}
