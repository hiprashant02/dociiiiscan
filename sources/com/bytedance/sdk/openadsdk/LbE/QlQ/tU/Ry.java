package com.bytedance.sdk.openadsdk.LbE.QlQ.tU;

import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.zJ;
import com.bytedance.sdk.openadsdk.core.model.vv;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry<T extends zJ> {
    private T LbE;
    private boolean QlQ = false;
    private vv Ry;
    private String tU;
    private JSONObject zJ;

    public Ry(vv vvVar, String str, JSONObject jSONObject, T t10) {
        this.Ry = vvVar;
        this.tU = str;
        this.zJ = jSONObject;
        this.LbE = t10;
    }

    public T LbE() {
        return this.LbE;
    }

    public boolean QlQ() {
        return this.QlQ;
    }

    public vv Ry() {
        return this.Ry;
    }

    public String tU() {
        return this.tU;
    }

    public JSONObject zJ() {
        if (this.zJ == null) {
            this.zJ = new JSONObject();
        }
        return this.zJ;
    }

    public void Ry(boolean z10) {
        this.QlQ = z10;
    }
}
