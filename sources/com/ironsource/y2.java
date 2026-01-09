package com.ironsource;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class y2 {

    /* renamed from: b  reason: collision with root package name */
    public static final a f28452b = new a(null);

    /* renamed from: c  reason: collision with root package name */
    public static final String f28453c = "adUnits";

    /* renamed from: a  reason: collision with root package name */
    private final JSONObject f28454a;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public y2(JSONObject configurations) {
        kotlin.jvm.internal.r.g(configurations, "configurations");
        this.f28454a = configurations.optJSONObject(f28453c);
    }

    public final <T> Map<String, T> a(jk.l<? super JSONObject, ? extends T> valueExtractor) {
        Map<String, T> g10;
        qk.d c10;
        kotlin.jvm.internal.r.g(valueExtractor, "valueExtractor");
        JSONObject jSONObject = this.f28454a;
        if (jSONObject == null) {
            g10 = yj.m0.g();
            return g10;
        }
        Iterator<String> keys = jSONObject.keys();
        kotlin.jvm.internal.r.f(keys, "adUnits.keys()");
        c10 = qk.j.c(keys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t10 : c10) {
            JSONObject jSONObject2 = jSONObject.getJSONObject((String) t10);
            kotlin.jvm.internal.r.f(jSONObject2, "adUnits.getJSONObject(adUnitId)");
            linkedHashMap.put(t10, valueExtractor.invoke(jSONObject2));
        }
        return linkedHashMap;
    }
}
