package com.inmobi.media;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class Zc {

    /* renamed from: a  reason: collision with root package name */
    public final byte f22215a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22216b;

    public Zc(byte b10, String str) {
        this.f22215a = b10;
        this.f22216b = str;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            byte b10 = this.f22215a;
            String str = "unknown";
            if (b10 != 0) {
                if (b10 == 1) {
                    str = "static";
                } else if (b10 == 2) {
                    str = "html";
                } else if (b10 == 3) {
                    str = "iframe";
                }
            }
            jSONObject.put("type", str);
            jSONObject.put("content", this.f22216b);
            String jSONObject2 = jSONObject.toString();
            kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
            return jSONObject2;
        } catch (JSONException e10) {
            List list = C0812ad.f22242h;
            kotlin.jvm.internal.r.f("ad", "access$getTAG$cp(...)");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            return "";
        }
    }
}
