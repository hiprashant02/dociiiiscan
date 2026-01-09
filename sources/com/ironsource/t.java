package com.ironsource;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class t {

    /* renamed from: d  reason: collision with root package name */
    public static final c f27671d = new c(null);

    /* renamed from: e  reason: collision with root package name */
    public static final String f27672e = "capping";

    /* renamed from: f  reason: collision with root package name */
    public static final String f27673f = "pacing";

    /* renamed from: g  reason: collision with root package name */
    public static final String f27674g = "delivery";

    /* renamed from: h  reason: collision with root package name */
    public static final String f27675h = "progressiveLoadingConfig";

    /* renamed from: i  reason: collision with root package name */
    public static final String f27676i = "expiredDurationInMinutes";

    /* renamed from: j  reason: collision with root package name */
    public static final String f27677j = "reward";

    /* renamed from: k  reason: collision with root package name */
    public static final String f27678k = "name";

    /* renamed from: l  reason: collision with root package name */
    public static final String f27679l = "amount";

    /* renamed from: m  reason: collision with root package name */
    public static final String f27680m = "virtualItemName";

    /* renamed from: n  reason: collision with root package name */
    public static final String f27681n = "virtualItemCount";

    /* renamed from: o  reason: collision with root package name */
    public static final long f27682o = 60;

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, d> f27683a;

    /* renamed from: b  reason: collision with root package name */
    private final d f27684b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, d> f27685c;

    /* loaded from: classes4.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.l<JSONObject, d> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f27686a = new a();

        a() {
            super(1);
        }

        @Override // jk.l
        /* renamed from: a */
        public final d invoke(JSONObject it2) {
            kotlin.jvm.internal.r.g(it2, "it");
            return new d(it2);
        }
    }

    /* loaded from: classes4.dex */
    static final class b extends kotlin.jvm.internal.s implements jk.l<JSONObject, d> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f27687a = new b();

        b() {
            super(1);
        }

        @Override // jk.l
        /* renamed from: a */
        public final d invoke(JSONObject it2) {
            kotlin.jvm.internal.r.g(it2, "it");
            return new d(it2);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final h8 f27688a;

        /* renamed from: b  reason: collision with root package name */
        private final dp f27689b;

        /* renamed from: c  reason: collision with root package name */
        private final oa f27690c;

        /* renamed from: d  reason: collision with root package name */
        private final Long f27691d;

        /* renamed from: e  reason: collision with root package name */
        private final hq f27692e;

        /* renamed from: f  reason: collision with root package name */
        private final hq f27693f;

        /* renamed from: g  reason: collision with root package name */
        private final xp f27694g;

        public d(JSONObject features) {
            h8 h8Var;
            dp dpVar;
            oa oaVar;
            Long l10;
            hq hqVar;
            boolean z10;
            kotlin.jvm.internal.r.g(features, "features");
            xp xpVar = null;
            if (features.has(t.f27672e)) {
                JSONObject jSONObject = features.getJSONObject(t.f27672e);
                kotlin.jvm.internal.r.f(jSONObject, "features.getJSONObject(key)");
                h8Var = new h8(jSONObject);
            } else {
                h8Var = null;
            }
            this.f27688a = h8Var;
            if (features.has(t.f27673f)) {
                JSONObject jSONObject2 = features.getJSONObject(t.f27673f);
                kotlin.jvm.internal.r.f(jSONObject2, "features.getJSONObject(key)");
                dpVar = new dp(jSONObject2);
            } else {
                dpVar = null;
            }
            this.f27689b = dpVar;
            if (features.has(t.f27674g)) {
                oaVar = new oa(features.getBoolean(t.f27674g));
            } else {
                oaVar = null;
            }
            this.f27690c = oaVar;
            if (features.has(t.f27676i)) {
                l10 = Long.valueOf(features.getLong(t.f27676i));
            } else {
                l10 = null;
            }
            this.f27691d = l10;
            JSONObject optJSONObject = features.optJSONObject(t.f27677j);
            if (optJSONObject != null) {
                hqVar = new hq(optJSONObject, "name", t.f27679l);
            } else {
                hqVar = null;
            }
            this.f27692e = hqVar;
            hq hqVar2 = new hq(features, t.f27680m, t.f27681n);
            String b10 = hqVar2.b();
            boolean z11 = false;
            if (b10 != null && b10.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10 && hqVar2.a() != null) {
                z11 = true;
            }
            this.f27693f = z11 ? hqVar2 : null;
            if (features.has(t.f27675h)) {
                JSONObject jSONObject3 = features.getJSONObject(t.f27675h);
                kotlin.jvm.internal.r.f(jSONObject3, "features.getJSONObject(key)");
                xpVar = new xp(jSONObject3);
            }
            this.f27694g = xpVar;
        }

        public final hq a() {
            return this.f27692e;
        }

        public final h8 b() {
            return this.f27688a;
        }

        public final oa c() {
            return this.f27690c;
        }

        public final Long d() {
            return this.f27691d;
        }

        public final dp e() {
            return this.f27689b;
        }

        public final hq f() {
            return this.f27693f;
        }

        public final xp g() {
            return this.f27694g;
        }
    }

    public t(JSONObject configurations) {
        kotlin.jvm.internal.r.g(configurations, "configurations");
        this.f27683a = new tp(configurations).a(b.f27687a);
        this.f27684b = new d(configurations);
        this.f27685c = new y2(configurations).a(a.f27686a);
    }

    public final Map<String, d> a() {
        return this.f27685c;
    }

    public final d b() {
        return this.f27684b;
    }

    public final Map<String, d> c() {
        return this.f27683a;
    }
}
