package com.ironsource;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class gr {

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f24604a;

    public gr() {
        this.f24604a = new JSONObject();
    }

    public static Object b(Object obj) {
        if (!(obj instanceof Map)) {
            if (obj instanceof Iterable) {
                JSONArray jSONArray = new JSONArray();
                for (Object obj2 : (Iterable) obj) {
                    jSONArray.put(obj2);
                }
                return jSONArray;
            }
            return obj;
        }
        JSONObject jSONObject = new JSONObject();
        Map map = (Map) obj;
        for (Object obj3 : map.keySet()) {
            if (obj3 != null) {
                jSONObject.put(obj3.toString(), b(map.get(obj3)));
            }
        }
        return jSONObject;
    }

    private void f(String str) {
        try {
            this.f24604a = new JSONObject(str);
        } catch (Exception e10) {
            o9.d().a(e10);
            this.f24604a = new JSONObject();
        }
    }

    public int a(String str, int i10) {
        return this.f24604a.optInt(str, i10);
    }

    public boolean c(String str) {
        return this.f24604a.optBoolean(str);
    }

    public String d(String str) {
        return this.f24604a.optString(str, null);
    }

    public boolean e(String str) {
        return a().isNull(str);
    }

    public String toString() {
        JSONObject jSONObject = this.f24604a;
        if (jSONObject == null) {
            return "";
        }
        return jSONObject.toString();
    }

    public gr(String str) {
        f(str);
    }

    private Object a(Object obj) {
        if (obj == JSONObject.NULL) {
            return null;
        }
        return obj instanceof JSONObject ? b((JSONObject) obj) : obj instanceof JSONArray ? a((JSONArray) obj) : obj;
    }

    public Object b(String str) {
        try {
            return a().get(str);
        } catch (JSONException e10) {
            o9.d().a(e10);
            return null;
        }
    }

    private Map<String, Object> b(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, a(jSONObject.get(next)));
        }
        return hashMap;
    }

    public String a(String str, String str2) {
        return this.f24604a.optString(str, str2);
    }

    public List a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            arrayList.add(a(jSONArray.get(i10)));
        }
        return arrayList;
    }

    public void b(String str, String str2) {
        try {
            this.f24604a.put(str, str2);
        } catch (Exception e10) {
            o9.d().a(e10);
        }
    }

    public JSONObject a() {
        return this.f24604a;
    }

    public void a(String str, JSONObject jSONObject) {
        try {
            this.f24604a.put(str, jSONObject);
        } catch (Exception e10) {
            o9.d().a(e10);
        }
    }

    public boolean a(String str) {
        return a().has(str);
    }

    public static boolean a(JSONObject jSONObject) {
        return jSONObject.names() == null;
    }
}
