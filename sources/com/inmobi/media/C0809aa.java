package com.inmobi.media;

import android.content.Context;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.media.C0809aa;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.aa  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0809aa {

    /* renamed from: c  reason: collision with root package name */
    public static U9 f22240c;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ pk.j[] f22239b = {kotlin.jvm.internal.g0.g(new kotlin.jvm.internal.b0(C0809aa.class, "cachedJson", "getCachedJson()Lorg/json/JSONObject;", 0))};

    /* renamed from: a  reason: collision with root package name */
    public static final C0809aa f22238a = new C0809aa();

    /* renamed from: d  reason: collision with root package name */
    public static final C1109v1 f22241d = new C1109v1((Object) new JSONObject(), (jk.a) Z9.f22209a, true, true);

    public static void b() {
        final Context d10 = Kb.d();
        if (d10 != null) {
            Kb.a(new Runnable() { // from class: af.w4
                @Override // java.lang.Runnable
                public final void run() {
                    C0809aa.a(d10);
                }
            });
        }
    }

    public final LinkedHashMap a() {
        String str;
        JSONObject jSONObject;
        JSONObject jSONObject2 = (JSONObject) f22241d.getValue(this, f22239b[0]);
        LinkedHashMap linkedHashMap = K2.f21604a;
        SignalsConfig.PublisherConfig publisherConfig = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getPublisherConfig();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, String> entry : publisherConfig.getGeneralKeys().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (jSONObject2.has(key)) {
                int hashCode = value.hashCode();
                if (hashCode != -1325958191) {
                    if (hashCode != -891985903) {
                        if (hashCode != 104431) {
                            if (hashCode == 3029738 && value.equals("bool")) {
                                linkedHashMap2.put(key, Boolean.valueOf(jSONObject2.optBoolean(key)));
                            }
                        } else if (value.equals("int")) {
                            linkedHashMap2.put(key, Integer.valueOf(jSONObject2.optInt(key)));
                        }
                    } else if (value.equals("string")) {
                        String optString = jSONObject2.optString(key);
                        kotlin.jvm.internal.r.f(optString, "optString(...)");
                        linkedHashMap2.put(key, optString);
                    }
                } else if (value.equals("double")) {
                    linkedHashMap2.put(key, Double.valueOf(jSONObject2.optDouble(key)));
                }
            }
        }
        for (Map.Entry<String, String> entry2 : publisherConfig.getAdSpecificKeys().entrySet()) {
            String key2 = entry2.getKey();
            String value2 = entry2.getValue();
            JSONArray optJSONArray = jSONObject2.optJSONArray(key2);
            if (optJSONArray != null) {
                int length = optJSONArray.length();
                int i10 = 0;
                while (i10 < length) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(key2);
                    sb2.append('_');
                    if (i10 == 0) {
                        str = "ban";
                    } else if (i10 == 1) {
                        str = "int";
                    } else if (i10 == 2) {
                        str = "rew";
                    } else if (i10 != 3) {
                        jSONObject = jSONObject2;
                        i10++;
                        jSONObject2 = jSONObject;
                    } else {
                        str = "nat";
                    }
                    sb2.append(str);
                    String sb3 = sb2.toString();
                    int hashCode2 = value2.hashCode();
                    jSONObject = jSONObject2;
                    if (hashCode2 != -1325958191) {
                        if (hashCode2 != -891985903) {
                            if (hashCode2 != 104431) {
                                if (hashCode2 == 3029738 && value2.equals("bool")) {
                                    linkedHashMap2.put(sb3, Boolean.valueOf(optJSONArray.optBoolean(i10)));
                                }
                            } else if (value2.equals("int")) {
                                linkedHashMap2.put(sb3, Integer.valueOf(optJSONArray.optInt(i10)));
                            }
                        } else if (value2.equals("string")) {
                            String optString2 = optJSONArray.optString(i10);
                            kotlin.jvm.internal.r.f(optString2, "optString(...)");
                            linkedHashMap2.put(sb3, optString2);
                        }
                    } else if (value2.equals("double")) {
                        linkedHashMap2.put(sb3, Double.valueOf(optJSONArray.optDouble(i10)));
                    }
                    i10++;
                    jSONObject2 = jSONObject;
                }
            }
        }
        return linkedHashMap2;
    }

    public static final void b(JSONObject this_saveSignalsToPersistentCache) {
        kotlin.jvm.internal.r.g(this_saveSignalsToPersistentCache, "$this_saveSignalsToPersistentCache");
        Context d10 = Kb.d();
        if (d10 != null) {
            f22238a.getClass();
            if (f22240c == null) {
                f22240c = new U9(d10, "pub_signals_store");
            }
            U9 u92 = f22240c;
            if (u92 == null) {
                kotlin.jvm.internal.r.x("prefDao");
                u92 = null;
            }
            String jSONObject = this_saveSignalsToPersistentCache.toString();
            kotlin.jvm.internal.r.f(jSONObject, "toString(...)");
            u92.a("saved_signals", jSONObject);
            f22241d.a();
            I6.a((byte) 2, "PubSignalsStore", "Publisher Signals saved successfully.");
        }
    }

    public static final void a(Context context) {
        kotlin.jvm.internal.r.g(context, "$context");
        try {
            f22238a.getClass();
            if (f22240c == null) {
                f22240c = new U9(context, "pub_signals_store");
            }
            U9 u92 = f22240c;
            if (u92 == null) {
                kotlin.jvm.internal.r.x("prefDao");
                u92 = null;
            }
            u92.c("saved_signals");
            f22241d.a();
        } catch (Exception e10) {
            I6.a((byte) 1, "PubSignalsStore", "Publisher signals could not be reset.");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e7, code lost:
        r1.remove(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.LinkedHashMap a(java.util.LinkedHashMap r13, com.inmobi.commons.core.configs.SignalsConfig.PublisherConfig r14) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0809aa.a(java.util.LinkedHashMap, com.inmobi.commons.core.configs.SignalsConfig$PublisherConfig):java.util.LinkedHashMap");
    }

    public static Object a(Object obj, String str) {
        int hashCode = str.hashCode();
        if (hashCode != -1325958191) {
            if (hashCode != -891985903) {
                if (hashCode != 104431) {
                    if (hashCode == 3029738 && str.equals("bool") && (obj instanceof Boolean)) {
                        return (Boolean) obj;
                    }
                } else if (str.equals("int") && (obj instanceof Integer)) {
                    return (Integer) obj;
                }
            } else if (str.equals("string") && (obj instanceof String)) {
                return (String) obj;
            }
        } else if (str.equals("double")) {
            if (obj instanceof Double) {
                return (Double) obj;
            }
            if (obj instanceof Integer) {
                return Double.valueOf(((Number) obj).intValue());
            }
            if (obj instanceof Float) {
                return Double.valueOf(((Number) obj).floatValue());
            }
        }
        return null;
    }

    public static Object a(String str) {
        int hashCode = str.hashCode();
        if (hashCode == -1325958191) {
            return !str.equals("double") ? "-1" : Double.valueOf(Double.parseDouble("-1"));
        } else if (hashCode == -891985903) {
            str.equals("string");
            return "-1";
        } else if (hashCode == 104431) {
            return !str.equals("int") ? "-1" : Integer.valueOf(Integer.parseInt("-1"));
        } else if (hashCode != 3029738) {
            return "-1";
        } else {
            str.equals("bool");
            return "-1";
        }
    }

    public static JSONObject a(LinkedHashMap linkedHashMap) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                jSONObject.put(str, value);
            } else if (value instanceof Integer) {
                jSONObject.put(str, ((Number) value).intValue());
            } else if (value instanceof Boolean) {
                jSONObject.put(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Double) {
                jSONObject.put(str, ((Number) value).doubleValue());
            } else if (value instanceof JSONArray) {
                jSONObject.put(str, value);
            }
        }
        return jSONObject;
    }

    public static void a(final JSONObject jSONObject) {
        Kb.a(new Runnable() { // from class: af.v4
            @Override // java.lang.Runnable
            public final void run() {
                C0809aa.b(jSONObject);
            }
        });
    }

    public static JSONObject a(JSONObject jSONObject, SignalsConfig.PublisherConfig publisherConfig) {
        if (jSONObject.toString().length() > publisherConfig.getPayloadSize()) {
            I6.a((byte) 1, "PubSignalsStore", "Publisher Signal payload size exceeded.");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(new IllegalStateException("Publisher signals size exceeds the limit"));
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
            return null;
        }
        return jSONObject;
    }
}
