package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class x3 {

    /* renamed from: a  reason: collision with root package name */
    private final Map<LevelPlay.AdFormat, q> f28333a;

    public x3(JSONObject applicationAuctionSettings) {
        int d10;
        int b10;
        kotlin.jvm.internal.r.g(applicationAuctionSettings, "applicationAuctionSettings");
        LevelPlay.AdFormat[] values = LevelPlay.AdFormat.values();
        d10 = yj.l0.d(values.length);
        b10 = ok.g.b(d10, 16);
        LinkedHashMap linkedHashMap = new LinkedHashMap(b10);
        for (LevelPlay.AdFormat adFormat : values) {
            JSONObject optJSONObject = applicationAuctionSettings.optJSONObject(wt.a(adFormat));
            if (optJSONObject == null) {
                optJSONObject = new JSONObject();
            } else {
                kotlin.jvm.internal.r.f(optJSONObject, "applicationAuctionSettin…ormatKey) ?: JSONObject()");
            }
            linkedHashMap.put(adFormat, new q(optJSONObject));
        }
        this.f28333a = linkedHashMap;
    }

    public final Map<LevelPlay.AdFormat, q> a() {
        return this.f28333a;
    }
}
