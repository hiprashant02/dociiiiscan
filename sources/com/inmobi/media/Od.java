package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class Od {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f21796a = new ConcurrentHashMap();

    public final JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : this.f21796a.entrySet()) {
                jSONObject.put(String.valueOf(J9.a((I9) entry.getKey())), ((Nd) entry.getValue()).a());
            }
            return jSONObject;
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return new JSONObject();
        }
    }
}
