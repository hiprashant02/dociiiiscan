package com.bytedance.adsdk.ugeno.LbE;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    private Ry Ry;
    private List<Ry> tU;

    /* loaded from: classes.dex */
    public static class Ry {
        private String Ry = "global";
        private String tU;
        private Map<String, String> zJ;

        public String Ry() {
            return this.Ry;
        }

        public String tU() {
            return this.tU;
        }

        public String toString() {
            return "Action{scheme='" + this.Ry + "', name='" + this.tU + "', params=" + this.zJ + '}';
        }

        public Map<String, String> zJ() {
            return this.zJ;
        }

        public void Ry(String str) {
            this.Ry = str;
        }

        public void tU(String str) {
            this.tU = str;
        }

        public void Ry(Map<String, String> map) {
            this.zJ = map;
        }
    }

    public Ry Ry() {
        return this.Ry;
    }

    public List<Ry> tU() {
        return this.tU;
    }

    public static tU Ry(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        tU tUVar = new tU();
        String optString = jSONObject.optString("on");
        JSONArray optJSONArray = jSONObject.optJSONArray("handlers");
        tUVar.Ry = jC.Ry(optString, jSONObject2);
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
            Ry Ry2 = jC.Ry(optJSONArray.optString(i10), jSONObject2);
            if (Ry2 != null) {
                arrayList.add(Ry2);
            }
        }
        tUVar.tU = arrayList;
        return tUVar;
    }
}
