package com.bytedance.sdk.component.adexpress.dynamic.LbE;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE {
    public String LbE;
    public List<Ry> Ry;
    public String tU;
    public String zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        public int Ry;
        public JSONObject tU;
    }

    public static LbE Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        LbE lbE = new LbE();
        String optString = jSONObject.optString("custom_components");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(optString);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                if (optJSONObject != null) {
                    Ry ry = new Ry();
                    ry.Ry = optJSONObject.optInt("id");
                    ry.tU = new JSONObject(optJSONObject.optString("componentLayout"));
                    arrayList.add(ry);
                }
            }
        } catch (JSONException unused) {
        }
        lbE.Ry = arrayList;
        lbE.tU = jSONObject.optString("diff_data");
        lbE.zJ = jSONObject.optString("style_diff");
        lbE.LbE = jSONObject.optString("tag_diff");
        return lbE;
    }
}
