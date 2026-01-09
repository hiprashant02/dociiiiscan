package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class aq {

    /* renamed from: a  reason: collision with root package name */
    private final Map<LevelPlay.AdFormat, a> f23342a;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, b> f23343a;

        public a(JSONObject adFormatProviderOrder) {
            int t10;
            int b10;
            kotlin.jvm.internal.r.g(adFormatProviderOrder, "adFormatProviderOrder");
            List<String> b11 = nk.b(adFormatProviderOrder.names());
            b11 = b11 == null ? yj.r.j() : b11;
            t10 = yj.s.t(b11, 10);
            b10 = ok.g.b(yj.j0.d(t10), 16);
            LinkedHashMap linkedHashMap = new LinkedHashMap(b10);
            for (Object obj : b11) {
                JSONArray optJSONArray = adFormatProviderOrder.optJSONArray((String) obj);
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                } else {
                    kotlin.jvm.internal.r.f(optJSONArray, "adFormatProviderOrder.op…(adUnitId) ?: JSONArray()");
                }
                linkedHashMap.put(obj, new b(optJSONArray));
            }
            this.f23343a = linkedHashMap;
        }

        public final Map<String, b> a() {
            return this.f23343a;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f23344a;

        public b(JSONArray providerOrder) {
            kotlin.jvm.internal.r.g(providerOrder, "providerOrder");
            List<String> b10 = nk.b(providerOrder);
            kotlin.jvm.internal.r.f(b10, "jsonArrayToStringList(providerOrder)");
            this.f23344a = b10;
        }

        public final List<String> a() {
            return this.f23344a;
        }
    }

    public aq(JSONObject providerOrder) {
        int b10;
        kotlin.jvm.internal.r.g(providerOrder, "providerOrder");
        LevelPlay.AdFormat[] values = LevelPlay.AdFormat.values();
        b10 = ok.g.b(yj.j0.d(values.length), 16);
        LinkedHashMap linkedHashMap = new LinkedHashMap(b10);
        for (LevelPlay.AdFormat adFormat : values) {
            JSONObject optJSONObject = providerOrder.optJSONObject(wt.a(adFormat));
            if (optJSONObject == null) {
                optJSONObject = new JSONObject();
            } else {
                kotlin.jvm.internal.r.f(optJSONObject, "providerOrder.optJSONObj…dFormat)) ?: JSONObject()");
            }
            linkedHashMap.put(adFormat, new a(optJSONObject));
        }
        this.f23342a = linkedHashMap;
    }

    public final Map<LevelPlay.AdFormat, a> a() {
        return this.f23342a;
    }
}
