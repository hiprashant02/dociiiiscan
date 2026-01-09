package com.inmobi.media;

import com.inmobi.media.Pc;
import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class Pc {
    /* JADX WARN: Removed duplicated region for block: B:60:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.inmobi.media.Qc a() {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Pc.a():com.inmobi.media.Qc");
    }

    public static final void b(InMobiUnifiedIdInterface inMobiUnifiedIdInterface, JSONObject jSONObject, Error error) {
        if (inMobiUnifiedIdInterface != null) {
            inMobiUnifiedIdInterface.onFetchCompleted(jSONObject, error);
        }
    }

    public static void a(final InMobiUnifiedIdInterface inMobiUnifiedIdInterface, final JSONObject jSONObject, final Error error) {
        short s10;
        Map k10;
        String message = error != null ? error.getMessage() : null;
        if (kotlin.jvm.internal.r.b(message, InMobiUnifiedIdInterface.NETWORK_FAILURE_AND_NO_LOCAL_DATA_PRESENT)) {
            s10 = 93;
        } else {
            s10 = kotlin.jvm.internal.r.b(message, InMobiUnifiedIdInterface.NO_LOCAL_DATA_PRESENT) ? (short) 94 : (short) -1;
        }
        if (s10 >= 0) {
            k10 = yj.m0.k(xj.u.a("errorCode", Short.valueOf(s10)));
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("FetchCallbackFailure", k10, EnumC0991mc.f22736a);
        }
        AbstractC0886fc.a(new Runnable() { // from class: af.d2
            @Override // java.lang.Runnable
            public final void run() {
                Pc.b(InMobiUnifiedIdInterface.this, jSONObject, error);
            }
        });
    }

    public static JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (jSONObject != null) {
            try {
                if (jSONObject.has("ufids")) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("ufids");
                    int length = jSONArray2.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i10);
                        if (System.currentTimeMillis() < jSONObject3.getLong("expiry")) {
                            jSONArray.put(jSONObject3);
                        }
                    }
                }
            } catch (JSONException unused) {
                return null;
            }
        }
        if (jSONArray.length() > 0) {
            jSONObject2.put("ufids", jSONArray);
            return jSONObject2;
        }
        return null;
    }

    public static JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        HashMap hashMap = new HashMap();
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (jSONObject2 != null) {
            try {
                if (jSONObject2.has("ufids")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("ufids");
                    int length = jSONArray2.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        String string = jSONArray2.getJSONObject(i10).getString("src");
                        kotlin.jvm.internal.r.d(string);
                        JSONObject jSONObject4 = jSONArray2.getJSONObject(i10);
                        kotlin.jvm.internal.r.f(jSONObject4, "getJSONObject(...)");
                        hashMap.put(string, jSONObject4);
                    }
                }
            } catch (JSONException unused) {
                Objects.toString(jSONObject2);
                Objects.toString(jSONObject);
            }
        }
        if (jSONObject != null && jSONObject.has("ufids")) {
            JSONArray jSONArray3 = jSONObject.getJSONArray("ufids");
            int length2 = jSONArray3.length();
            for (int i11 = 0; i11 < length2; i11++) {
                String string2 = jSONArray3.getJSONObject(i11).getString("src");
                kotlin.jvm.internal.r.d(string2);
                JSONObject jSONObject5 = jSONArray3.getJSONObject(i11);
                kotlin.jvm.internal.r.f(jSONObject5, "getJSONObject(...)");
                hashMap.put(string2, jSONObject5);
            }
        }
        Collection<JSONObject> values = hashMap.values();
        kotlin.jvm.internal.r.f(values, "<get-values>(...)");
        for (JSONObject jSONObject6 : values) {
            jSONArray.put(jSONObject6);
        }
        jSONObject3.put("ufids", jSONArray);
        return jSONObject3;
    }
}
