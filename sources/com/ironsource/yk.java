package com.ironsource;

import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class yk {

    /* renamed from: a  reason: collision with root package name */
    private static final int f28525a = 100;

    private static final boolean a(Object obj, Object obj2, int i10) {
        return ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) ? a((JSONObject) obj, (JSONObject) obj2, i10 + 1) : ((obj instanceof JSONArray) && (obj2 instanceof JSONArray)) ? a((JSONArray) obj, (JSONArray) obj2, i10 + 1) : ((obj instanceof Number) && (obj2 instanceof Number)) ? ((Number) obj).doubleValue() == ((Number) obj2).doubleValue() : kotlin.jvm.internal.r.b(obj, obj2);
    }

    public static final boolean a(JSONArray lhs, JSONArray rhs) {
        kotlin.jvm.internal.r.g(lhs, "lhs");
        kotlin.jvm.internal.r.g(rhs, "rhs");
        return a(lhs, rhs, 0);
    }

    private static final boolean a(JSONArray jSONArray, JSONArray jSONArray2, int i10) {
        if (jSONArray == jSONArray2) {
            return true;
        }
        if (jSONArray.length() == jSONArray2.length() && i10 <= 100) {
            ok.d l10 = ok.e.l(0, jSONArray.length());
            if (!(l10 instanceof Collection) || !((Collection) l10).isEmpty()) {
                Iterator<Integer> it2 = l10.iterator();
                while (it2.hasNext()) {
                    int a10 = ((yj.h0) it2).a();
                    if (!a(jSONArray.get(a10), jSONArray2.get(a10), i10)) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public static final boolean a(JSONObject lhs, JSONObject rhs) {
        kotlin.jvm.internal.r.g(lhs, "lhs");
        kotlin.jvm.internal.r.g(rhs, "rhs");
        return a(lhs, rhs, 0);
    }

    private static final boolean a(JSONObject jSONObject, JSONObject jSONObject2, int i10) {
        boolean z10;
        if (jSONObject == jSONObject2) {
            return true;
        }
        if (jSONObject.length() == jSONObject2.length() && i10 <= 100) {
            Iterator<String> keys = jSONObject.keys();
            kotlin.jvm.internal.r.f(keys, "lhs.keys()");
            for (String str : qk.g.c(keys)) {
                if (jSONObject2.has(str) && a(jSONObject.get(str), jSONObject2.get(str), i10)) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (!z10) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
