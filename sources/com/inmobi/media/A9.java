package com.inmobi.media;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class A9 extends C1102u8 {

    /* renamed from: g  reason: collision with root package name */
    public final String f21308g;

    /* renamed from: h  reason: collision with root package name */
    public final String f21309h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A9(String vendorKey, String str, String url, HashMap hashMap) {
        super(url, 0, "OMID_VIEWABILITY", hashMap);
        kotlin.jvm.internal.r.g(vendorKey, "vendorKey");
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g("OMID_VIEWABILITY", "eventType");
        this.f21309h = vendorKey;
        this.f21308g = str;
    }

    @Override // com.inmobi.media.C1102u8
    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "url_ping");
            jSONObject.put("url", this.f23030d);
            jSONObject.put("eventType", this.f23028b);
            jSONObject.put("eventId", this.f23027a);
            if (AbstractC1152y2.a(this.f21309h)) {
                jSONObject.put("vendorKey", this.f21309h);
            }
            if (AbstractC1152y2.a(this.f21308g)) {
                jSONObject.put("verificationParams", this.f21308g);
            }
            Map map = this.f23029c;
            boolean z10 = C1033p9.f22826a;
            if (map == null) {
                map = new HashMap();
            }
            jSONObject.put("extras", C1033p9.a(SchemaConstants.SEPARATOR_COMMA, map));
            String jSONObject2 = jSONObject.toString();
            kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
            return jSONObject2;
        } catch (JSONException e10) {
            kotlin.jvm.internal.r.f("A9", "TAG");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            return "";
        }
    }
}
