package com.bytedance.sdk.openadsdk.core.settings;

import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public interface QlQ {
    public static final tU<JSONObject> Ry = new tU<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.QlQ.1
        @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.tU
        /* renamed from: Ry */
        public JSONObject tU(String str) {
            try {
                return new JSONObject(str);
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("ISettingsDataRepository", "", e10);
                return null;
            }
        }
    };
    public static final tU<Set<String>> tU = new tU<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.QlQ.2
        @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.tU
        /* renamed from: Ry */
        public Set<String> tU(String str) {
            HashSet hashSet = new HashSet();
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    hashSet.add(jSONArray.getString(i10));
                }
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("ISettingsDataRepository", "", e10);
            }
            return hashSet;
        }
    };

    /* loaded from: classes.dex */
    public interface Ry {
        Ry Ry(String str);

        Ry Ry(String str, float f10);

        Ry Ry(String str, int i10);

        Ry Ry(String str, long j10);

        Ry Ry(String str, String str2);

        Ry Ry(String str, boolean z10);

        void Ry();
    }

    /* loaded from: classes.dex */
    public interface tU<T> {
        T tU(String str);
    }

    void Ry(JSONObject jSONObject);
}
