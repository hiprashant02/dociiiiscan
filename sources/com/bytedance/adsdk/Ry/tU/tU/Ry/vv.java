package com.bytedance.adsdk.Ry.tU.tU.Ry;

import com.microsoft.identity.client.internal.MsalUtils;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class vv implements com.bytedance.adsdk.Ry.tU.tU.tU {
    private com.bytedance.adsdk.Ry.tU.tU.Ry Ry;
    private com.bytedance.adsdk.Ry.tU.tU.Ry tU;
    private com.bytedance.adsdk.Ry.tU.tU.Ry zJ;

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public Object Ry(Map<String, JSONObject> map) {
        Object Ry = this.Ry.Ry(map);
        if (Ry == null) {
            return null;
        }
        if (((Boolean) Ry).booleanValue()) {
            return this.tU.Ry(map);
        }
        return this.zJ.Ry(map);
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.tU
    public void tU(com.bytedance.adsdk.Ry.tU.tU.Ry ry) {
        this.tU = ry;
    }

    public String toString() {
        return tU();
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.tU
    public void zJ(com.bytedance.adsdk.Ry.tU.tU.Ry ry) {
        this.zJ = ry;
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public String tU() {
        return this.Ry.tU() + MsalUtils.QUERY_STRING_SYMBOL + this.tU.tU() + ":" + this.zJ.tU();
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public com.bytedance.adsdk.Ry.tU.LbE.QlQ Ry() {
        return com.bytedance.adsdk.Ry.tU.LbE.KN.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.tU
    public void Ry(com.bytedance.adsdk.Ry.tU.tU.Ry ry) {
        this.Ry = ry;
    }
}
