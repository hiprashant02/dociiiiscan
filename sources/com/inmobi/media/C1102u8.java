package com.inmobi.media;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.u8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C1102u8 {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f23026f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final int f23027a;

    /* renamed from: b  reason: collision with root package name */
    public final String f23028b;

    /* renamed from: c  reason: collision with root package name */
    public Map f23029c;

    /* renamed from: d  reason: collision with root package name */
    public final String f23030d;

    /* renamed from: e  reason: collision with root package name */
    public HashMap f23031e;

    public C1102u8(String url, int i10, String eventType, HashMap hashMap) {
        int i11;
        boolean z10;
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(eventType, "eventType");
        kotlin.jvm.internal.r.g("url_ping", "trackerType");
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(eventType, "eventType");
        this.f23027a = i10;
        this.f23028b = eventType;
        this.f23029c = hashMap;
        int length = url.length() - 1;
        int i12 = 0;
        boolean z11 = false;
        while (i12 <= length) {
            if (!z11) {
                i11 = i12;
            } else {
                i11 = length;
            }
            if (kotlin.jvm.internal.r.i(url.charAt(i11), 32) <= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z11) {
                if (!z10) {
                    z11 = true;
                } else {
                    i12++;
                }
            } else if (!z10) {
                break;
            } else {
                length--;
            }
        }
        this.f23030d = AbstractC0926i7.a(length, 1, url, i12);
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "url_ping");
            jSONObject.put("url", this.f23030d);
            jSONObject.put("eventType", this.f23028b);
            jSONObject.put("eventId", this.f23027a);
            boolean z10 = C1033p9.f22826a;
            Map map = this.f23029c;
            if (map == null) {
                map = new HashMap();
            }
            jSONObject.put("extras", C1033p9.a(SchemaConstants.SEPARATOR_COMMA, map));
            String jSONObject2 = jSONObject.toString();
            kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
            return jSONObject2;
        } catch (JSONException e10) {
            kotlin.jvm.internal.r.f("u8", "TAG");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            return "";
        }
    }
}
