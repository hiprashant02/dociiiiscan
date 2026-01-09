package com.iab.omid.library.bytedance2.adsession.media;

import com.iab.omid.library.bytedance2.utils.d;
import com.iab.omid.library.bytedance2.utils.g;
import com.ironsource.b9;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class VastProperties {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f20692a;

    /* renamed from: b  reason: collision with root package name */
    private final Float f20693b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f20694c;

    /* renamed from: d  reason: collision with root package name */
    private final Position f20695d;

    private VastProperties(boolean z10, Float f10, boolean z11, Position position) {
        this.f20692a = z10;
        this.f20693b = f10;
        this.f20694c = z11;
        this.f20695d = position;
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
            jSONObject.put("skippable", this.f20692a);
            if (this.f20692a) {
                jSONObject.put("skipOffset", this.f20693b);
            }
            jSONObject.put("autoPlay", this.f20694c);
            jSONObject.put(b9.h.L, this.f20695d);
        } catch (JSONException e10) {
            d.a("VastProperties: JSON error", e10);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f20695d;
    }

    public Float getSkipOffset() {
        return this.f20693b;
    }

    public boolean isAutoPlay() {
        return this.f20694c;
    }

    public boolean isSkippable() {
        return this.f20692a;
    }
}
