package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class h8 {

    /* renamed from: a  reason: collision with root package name */
    private final Boolean f24645a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f24646b;

    /* renamed from: c  reason: collision with root package name */
    private final m8 f24647c;

    public h8(JSONObject features) {
        Boolean bool;
        Integer num;
        kotlin.jvm.internal.r.g(features, "features");
        if (features.has("enabled")) {
            bool = Boolean.valueOf(features.getBoolean("enabled"));
        } else {
            bool = null;
        }
        this.f24645a = bool;
        if (features.has("maxImpressions")) {
            num = Integer.valueOf(features.getInt("maxImpressions"));
        } else {
            num = null;
        }
        this.f24646b = num;
        this.f24647c = features.has("unit") ? m8.f25322c.a(features.optString("unit")) : null;
    }

    public final Boolean a() {
        return this.f24645a;
    }

    public final Integer b() {
        return this.f24646b;
    }

    public final m8 c() {
        return this.f24647c;
    }
}
