package com.bytedance.adsdk.ugeno.core;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class BOt {
    private BOt LbE;
    private BOt QlQ;
    private com.bytedance.adsdk.ugeno.tU.zJ Ry;
    private int tU;
    private JSONObject zJ;

    public BOt LbE() {
        return this.LbE;
    }

    public com.bytedance.adsdk.ugeno.tU.zJ Ry() {
        return this.Ry;
    }

    public int tU() {
        return this.tU;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.Ry + ", mEventType=" + this.tU + ", mEvent=" + this.zJ + '}';
    }

    public JSONObject zJ() {
        return this.zJ;
    }

    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        this.Ry = zJVar;
    }

    public void tU(BOt bOt) {
        this.QlQ = bOt;
    }

    public void Ry(int i10) {
        this.tU = i10;
    }

    public void Ry(JSONObject jSONObject) {
        this.zJ = jSONObject;
    }

    public void Ry(BOt bOt) {
        this.LbE = bOt;
    }
}
