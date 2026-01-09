package com.apm.insight.runtime;

import java.util.HashMap;
import org.json.JSONObject;
/* compiled from: ConfigAid.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static HashMap<String, d> f9216a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f9217b = null;

    /* renamed from: c  reason: collision with root package name */
    private JSONObject f9218c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f9219d = false;

    /* renamed from: e  reason: collision with root package name */
    private String f9220e;

    private d(JSONObject jSONObject, String str) {
        this.f9220e = str;
        a(jSONObject);
        f9216a.put(this.f9220e, this);
        com.apm.insight.a.a((Object) "after update aid ".concat(String.valueOf(str)));
    }

    private void a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        this.f9217b = jSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("error_module")) == null) {
            return;
        }
        boolean z10 = true;
        this.f9219d = (optJSONObject.optInt("switcher") == 1 && optJSONObject.optInt("err_sampling_rate") == 1) ? false : false;
    }

    public static JSONObject b(String str) {
        d dVar = f9216a.get(str);
        if (dVar != null) {
            return dVar.f9217b;
        }
        return null;
    }

    public static d c(String str) {
        return f9216a.get(str);
    }

    public static long d(String str) {
        d dVar = f9216a.get(str);
        if (dVar == null) {
            return 3600000L;
        }
        try {
            return Long.decode(com.apm.insight.a.a(dVar.f9217b, "over_all", "get_settings_interval")).longValue() * 1000;
        } catch (Throwable unused) {
            return 3600000L;
        }
    }

    public static boolean e(String str) {
        boolean z10;
        d dVar = f9216a.get(str);
        if (dVar != null) {
            JSONObject jSONObject = dVar.f9217b;
            if (jSONObject != null && 1 == com.apm.insight.a.a(jSONObject, 0, "crash_module", "switcher")) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(String str) {
        boolean z10;
        d dVar = f9216a.get(str);
        if (dVar != null) {
            JSONObject jSONObject = dVar.f9217b;
            if (jSONObject != null && 1 == com.apm.insight.a.a(jSONObject, 0, "crash_module", "switcher")) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(String str) {
        boolean z10;
        d dVar = f9216a.get(str);
        if (dVar != null) {
            JSONObject jSONObject = dVar.f9217b;
            if (jSONObject != null && 1 == com.apm.insight.a.a(jSONObject, 0, "crash_module", "switcher")) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public final boolean a() {
        if (this.f9217b == null) {
            return false;
        }
        return this.f9219d;
    }

    public static boolean a(String str) {
        return f9216a.get(str) != null;
    }

    public static void a(String str, JSONObject jSONObject) {
        d dVar = f9216a.get(str);
        if (dVar != null) {
            dVar.a(jSONObject);
        } else {
            new d(jSONObject, str);
        }
    }
}
