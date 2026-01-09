package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ISU {
    private String Ry;
    private List<String> tU;

    public ISU(String str) {
        HashMap<String, Object> Ry;
        this.Ry = "";
        this.tU = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            Ry = new HashMap<>();
        } else {
            Ry = Ry(str);
        }
        try {
            this.Ry = (String) Ry.get("auto_test_param");
            JSONArray jSONArray = new JSONArray((String) Ry.get("auto_test_hosts"));
            this.tU = new ArrayList();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                this.tU.add(jSONArray.optString(i10));
            }
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("AutoTestModel", e10.getMessage());
        }
    }

    public String Ry() {
        return this.Ry;
    }

    public List<String> tU() {
        return this.tU;
    }

    private static final HashMap<String, Object> Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                hashMap.put(optJSONObject.optString("name"), optJSONObject.optString("value"));
            }
            return hashMap;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }
}
