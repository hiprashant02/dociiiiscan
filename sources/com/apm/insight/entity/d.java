package com.apm.insight.entity;

import android.os.Environment;
import com.apm.insight.e;
import com.apm.insight.l.f;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: HeaderCombiner.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static String f8917a;

    /* renamed from: b  reason: collision with root package name */
    private static JSONObject f8918b;

    private static void a() {
        if (f8917a == null) {
            f8917a = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/" + e.g().getPackageName() + "/AutomationTestInfo.json";
        }
        if (f8918b == null) {
            try {
                f8918b = new JSONObject(f.a(f8917a, "\n"));
            } catch (IOException unused) {
                f8918b = new JSONObject();
            } catch (JSONException unused2) {
                f8918b = new JSONObject();
            }
        }
    }

    public static void b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            a();
            JSONObject jSONObject2 = f8918b;
            if (jSONObject2 != null) {
                JSONObject optJSONObject = jSONObject2.optJSONObject("slardar_filter");
                if (!com.apm.insight.a.a(optJSONObject)) {
                    JSONObject optJSONObject2 = jSONObject.optJSONObject("filters");
                    if (optJSONObject2 == null) {
                        optJSONObject2 = new JSONObject();
                        try {
                            jSONObject.put("filters", optJSONObject2);
                        } catch (JSONException unused) {
                        }
                    }
                    a.b(optJSONObject2, optJSONObject);
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public static void a(JSONObject jSONObject) {
        Object opt;
        if (jSONObject == null) {
            return;
        }
        try {
            a();
            JSONObject jSONObject2 = f8918b;
            if (jSONObject2 != null) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!"slardar_filter".equals(next) && (opt = f8918b.opt(next)) != null) {
                        try {
                            jSONObject.put(next, opt);
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }
}
