package com.ironsource;

import com.ironsource.b9;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class k4 {

    /* renamed from: a  reason: collision with root package name */
    private final JSONObject f25005a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f25006b;

    /* renamed from: c  reason: collision with root package name */
    private final String f25007c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f25008d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f25009e;

    /* renamed from: f  reason: collision with root package name */
    private final int f25010f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f25011g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f25012h;

    /* renamed from: i  reason: collision with root package name */
    private final int f25013i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f25014j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f25015k;

    /* renamed from: l  reason: collision with root package name */
    private final JSONObject f25016l;

    public k4(JSONObject config) {
        kotlin.jvm.internal.r.g(config, "config");
        this.f25005a = config;
        this.f25006b = config.optBoolean("isExternalArmEventsEnabled", true);
        String optString = config.optString("externalArmEventsUrl", pc.f26633j);
        kotlin.jvm.internal.r.f(optString, "config.optString(EXTERNA…AL_EVENTS_IMPRESSION_URL)");
        this.f25007c = optString;
        this.f25008d = config.optBoolean(ge.f24501a1, true);
        this.f25009e = config.optBoolean("radvid", false);
        this.f25010f = config.optInt("uaeh", 0);
        this.f25011g = config.optBoolean("sharedThreadPool", false);
        this.f25012h = config.optBoolean("sharedThreadPoolADP", true);
        this.f25013i = config.optInt(ge.Q0, -1);
        this.f25014j = config.optBoolean("axal", false);
        this.f25015k = config.optBoolean("psrt", false);
        this.f25016l = config.optJSONObject(b9.a.f23502c);
    }

    public static /* synthetic */ k4 a(k4 k4Var, JSONObject jSONObject, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jSONObject = k4Var.f25005a;
        }
        return k4Var.a(jSONObject);
    }

    public final int b() {
        return this.f25013i;
    }

    public final JSONObject c() {
        return this.f25016l;
    }

    public final String d() {
        return this.f25007c;
    }

    public final boolean e() {
        return this.f25015k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof k4) && kotlin.jvm.internal.r.b(this.f25005a, ((k4) obj).f25005a)) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return this.f25009e;
    }

    public final boolean g() {
        return this.f25008d;
    }

    public final boolean h() {
        return this.f25011g;
    }

    public int hashCode() {
        return this.f25005a.hashCode();
    }

    public final boolean i() {
        return this.f25012h;
    }

    public final int j() {
        return this.f25010f;
    }

    public final boolean k() {
        return this.f25014j;
    }

    public final boolean l() {
        return this.f25006b;
    }

    public String toString() {
        return "ApplicationGeneralSettings(config=" + this.f25005a + ')';
    }

    public final k4 a(JSONObject config) {
        kotlin.jvm.internal.r.g(config, "config");
        return new k4(config);
    }

    private final JSONObject a() {
        return this.f25005a;
    }
}
