package com.inmobi.media;

import android.net.Uri;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.l  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0963l {
    public static String a(C0933j asset, File file, long j10, long j11) {
        String G;
        kotlin.jvm.internal.r.g(asset, "asset");
        kotlin.jvm.internal.r.g(file, "file");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", asset.f22591b);
            jSONObject.put("saved_url", Uri.fromFile(file));
            jSONObject.put("size_in_bytes", file.length());
            jSONObject.put("download_started_at", j10);
            jSONObject.put("download_ended_at", j11);
        } catch (JSONException e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
        G = kotlin.text.u.G(jSONObject2, "\"", "\\\"", false, 4, null);
        return G;
    }
}
