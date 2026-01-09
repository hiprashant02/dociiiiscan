package com.iab.omid.library.vungle.adsession.media;

import com.iab.omid.library.vungle.utils.d;
import com.iab.omid.library.vungle.utils.g;
import com.ironsource.b9;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class VastProperties {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f21091a;

    /* renamed from: b  reason: collision with root package name */
    private final Float f21092b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f21093c;

    /* renamed from: d  reason: collision with root package name */
    private final Position f21094d;

    private VastProperties(boolean z10, Float f10, boolean z11, Position position) {
        this.f21091a = z10;
        this.f21092b = f10;
        this.f21093c = z11;
        this.f21094d = position;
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
            jSONObject.put("skippable", this.f21091a);
            if (this.f21091a) {
                jSONObject.put("skipOffset", this.f21092b);
            }
            jSONObject.put("autoPlay", this.f21093c);
            jSONObject.put(b9.h.L, this.f21094d);
        } catch (JSONException e10) {
            d.a("VastProperties: JSON error", e10);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f21094d;
    }

    public Float getSkipOffset() {
        return this.f21092b;
    }

    public boolean isAutoPlay() {
        return this.f21093c;
    }

    public boolean isSkippable() {
        return this.f21091a;
    }
}
