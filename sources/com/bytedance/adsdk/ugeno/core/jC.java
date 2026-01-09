package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jC {
    private Map<String, Object> LbE;
    private Context Ry;
    private JSONObject tU;
    private JSONObject zJ;

    public void Ry(Context context) {
        this.Ry = context;
    }

    public void tU(JSONObject jSONObject) {
        this.zJ = jSONObject;
    }

    public void Ry(JSONObject jSONObject) {
        this.tU = jSONObject;
    }

    public Map<String, Object> tU() {
        return this.LbE;
    }

    public JSONObject Ry() {
        return this.zJ;
    }

    public void Ry(Map<String, Object> map) {
        this.LbE = map;
    }
}
