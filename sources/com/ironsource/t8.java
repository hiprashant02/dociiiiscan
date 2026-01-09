package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class t8 {

    /* renamed from: a  reason: collision with root package name */
    private final t f27752a;

    /* renamed from: b  reason: collision with root package name */
    private final t f27753b;

    /* renamed from: c  reason: collision with root package name */
    private final t6 f27754c;

    /* renamed from: d  reason: collision with root package name */
    private final tm f27755d;

    /* renamed from: e  reason: collision with root package name */
    private final z3 f27756e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<LevelPlay.AdFormat, t> f27757f;

    public t8(JSONObject configurations) {
        kotlin.jvm.internal.r.g(configurations, "configurations");
        t tVar = new t(a(configurations, "rewarded"));
        this.f27752a = tVar;
        t tVar2 = new t(a(configurations, "interstitial"));
        this.f27753b = tVar2;
        this.f27754c = new t6(a(configurations, "banner"));
        this.f27755d = new tm(a(configurations, "nativeAd"));
        JSONObject optJSONObject = configurations.optJSONObject("application");
        this.f27756e = new z3(optJSONObject == null ? new JSONObject() : optJSONObject);
        this.f27757f = yj.j0.j(xj.u.a(LevelPlay.AdFormat.INTERSTITIAL, tVar2), xj.u.a(LevelPlay.AdFormat.REWARDED, tVar));
    }

    public final Map<LevelPlay.AdFormat, t> a() {
        return this.f27757f;
    }

    public final z3 b() {
        return this.f27756e;
    }

    public final t6 c() {
        return this.f27754c;
    }

    public final tm d() {
        return this.f27755d;
    }

    private final JSONObject a(JSONObject jSONObject, String str) {
        JSONObject optJSONObject = jSONObject.optJSONObject("adFormats");
        JSONObject optJSONObject2 = optJSONObject != null ? optJSONObject.optJSONObject(str) : null;
        return optJSONObject2 == null ? new JSONObject() : optJSONObject2;
    }
}
