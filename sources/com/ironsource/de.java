package com.ironsource;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class de {

    /* renamed from: b  reason: collision with root package name */
    public static final String f23997b = "userId";

    /* renamed from: c  reason: collision with root package name */
    public static final String f23998c = "appKey";

    /* renamed from: d  reason: collision with root package name */
    private static de f23999d;

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f24000a = new JSONObject();

    private de() {
    }

    public static synchronized de a() {
        de deVar;
        synchronized (de.class) {
            if (f23999d == null) {
                f23999d = new de();
            }
            deVar = f23999d;
        }
        return deVar;
    }

    public synchronized JSONObject b() {
        return this.f24000a;
    }

    public synchronized String a(String str) {
        return this.f24000a.optString(str);
    }

    public synchronized void a(String str, Object obj) {
        try {
            this.f24000a.put(str, obj);
        } catch (Exception e10) {
            o9.d().a(e10);
        }
    }

    public synchronized void a(Map<String, Object> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                a(str, map.get(str));
            }
        }
    }
}
