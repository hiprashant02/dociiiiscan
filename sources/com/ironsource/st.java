package com.ironsource;

import com.ironsource.b9;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class st {

    /* renamed from: a  reason: collision with root package name */
    private final JSONObject f27654a;

    public st(JSONObject jSONObject) {
        this.f27654a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    public boolean a() {
        return this.f27654a.optBoolean("uxt", false);
    }

    public boolean b() {
        return this.f27654a.optBoolean(b9.a.f23514o, false);
    }

    public boolean c() {
        return this.f27654a.optBoolean(b9.a.f23515p, false);
    }

    public boolean d() {
        return this.f27654a.optBoolean(b9.a.f23511l, false);
    }

    public boolean e() {
        return this.f27654a.optBoolean(b9.a.f23513n, false);
    }
}
