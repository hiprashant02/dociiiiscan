package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class z3 {

    /* renamed from: a  reason: collision with root package name */
    private final hm f28608a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f28609b;

    /* renamed from: c  reason: collision with root package name */
    private final d4 f28610c;

    /* renamed from: d  reason: collision with root package name */
    private final k4 f28611d;

    /* renamed from: e  reason: collision with root package name */
    private final x3 f28612e;

    public z3(JSONObject applicationConfigurations) {
        kotlin.jvm.internal.r.g(applicationConfigurations, "applicationConfigurations");
        JSONObject optJSONObject = applicationConfigurations.optJSONObject(b4.f23463a);
        this.f28608a = new hm(optJSONObject == null ? new JSONObject() : optJSONObject);
        this.f28609b = applicationConfigurations.optBoolean(b4.f23469g, false);
        JSONObject optJSONObject2 = applicationConfigurations.optJSONObject(b4.f23470h);
        this.f28610c = new d4(optJSONObject2 == null ? new JSONObject() : optJSONObject2);
        JSONObject optJSONObject3 = applicationConfigurations.optJSONObject("settings");
        this.f28611d = new k4(optJSONObject3 == null ? new JSONObject() : optJSONObject3);
        JSONObject optJSONObject4 = applicationConfigurations.optJSONObject(b4.f23468f);
        this.f28612e = new x3(optJSONObject4 == null ? new JSONObject() : optJSONObject4);
    }

    public final x3 a() {
        return this.f28612e;
    }

    public final d4 b() {
        return this.f28610c;
    }

    public final k4 c() {
        return this.f28611d;
    }

    public final boolean d() {
        return this.f28609b;
    }

    public final hm e() {
        return this.f28608a;
    }
}
