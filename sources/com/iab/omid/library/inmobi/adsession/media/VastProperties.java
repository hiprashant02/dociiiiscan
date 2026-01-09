package com.iab.omid.library.inmobi.adsession.media;

import com.iab.omid.library.inmobi.utils.d;
import com.iab.omid.library.inmobi.utils.g;
import com.ironsource.b9;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class VastProperties {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f20821a;

    /* renamed from: b  reason: collision with root package name */
    private final Float f20822b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f20823c;

    /* renamed from: d  reason: collision with root package name */
    private final Position f20824d;

    private VastProperties(boolean z10, Float f10, boolean z11, Position position) {
        this.f20821a = z10;
        this.f20822b = f10;
        this.f20823c = z11;
        this.f20824d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z10, Position position) {
        g.a(position, "Position is null");
        return new VastProperties(false, null, z10, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f10, boolean z10, Position position) {
        g.a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f10), z10, position);
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f20821a);
            if (this.f20821a) {
                jSONObject.put("skipOffset", this.f20822b);
            }
            jSONObject.put("autoPlay", this.f20823c);
            jSONObject.put(b9.h.L, this.f20824d);
        } catch (JSONException e10) {
            d.a("VastProperties: JSON error", e10);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f20824d;
    }

    public Float getSkipOffset() {
        return this.f20822b;
    }

    public boolean isAutoPlay() {
        return this.f20823c;
    }

    public boolean isSkippable() {
        return this.f20821a;
    }
}
