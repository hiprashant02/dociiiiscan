package com.ironsource;

import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class tp {

    /* renamed from: b  reason: collision with root package name */
    public static final a f27828b = new a(null);

    /* renamed from: c  reason: collision with root package name */
    public static final String f27829c = "placements";

    /* renamed from: d  reason: collision with root package name */
    public static final String f27830d = "placementName";

    /* renamed from: a  reason: collision with root package name */
    private final JSONArray f27831a;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public tp(JSONObject configuration) {
        kotlin.jvm.internal.r.g(configuration, "configuration");
        this.f27831a = configuration.optJSONArray(f27829c);
    }

    public final <T> Map<String, T> a(jk.l<? super JSONObject, ? extends T> valueExtractor) {
        kotlin.jvm.internal.r.g(valueExtractor, "valueExtractor");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONArray jSONArray = this.f27831a;
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jsonObject = jSONArray.getJSONObject(i10);
                String key = jsonObject.optString(f27830d);
                kotlin.jvm.internal.r.f(jsonObject, "jsonObject");
                T invoke = valueExtractor.invoke(jsonObject);
                kotlin.jvm.internal.r.f(key, "key");
                linkedHashMap.put(key, invoke);
            }
        }
        return linkedHashMap;
    }
}
