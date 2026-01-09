package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class dp {

    /* renamed from: a  reason: collision with root package name */
    private final Boolean f24007a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f24008b;

    /* renamed from: c  reason: collision with root package name */
    private final m8 f24009c;

    public dp(JSONObject features) {
        Boolean bool;
        kotlin.jvm.internal.r.g(features, "features");
        if (features.has("enabled")) {
            bool = Boolean.valueOf(features.getBoolean("enabled"));
        } else {
            bool = null;
        }
        this.f24007a = bool;
        this.f24008b = features.has("numOfSeconds") ? Integer.valueOf(features.getInt("numOfSeconds")) : null;
        this.f24009c = m8.Second;
    }

    public final Boolean a() {
        return this.f24007a;
    }

    public final Integer b() {
        return this.f24008b;
    }

    public final m8 c() {
        return this.f24009c;
    }
}
