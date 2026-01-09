package com.bytedance.adsdk.Ry.tU.tU.Ry;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class kj implements com.bytedance.adsdk.Ry.tU.tU.Ry {
    private Number Ry;

    public kj(String str) {
        if (str.indexOf(46) >= 0) {
            Float valueOf = Float.valueOf(str);
            this.Ry = valueOf;
            if (Float.isInfinite(valueOf.floatValue())) {
                this.Ry = Double.valueOf(str);
                return;
            }
            return;
        }
        try {
            this.Ry = Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            this.Ry = Long.valueOf(str);
        }
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public Object Ry(Map<String, JSONObject> map) {
        return this.Ry;
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public String tU() {
        return this.Ry.toString();
    }

    public String toString() {
        return tU();
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public com.bytedance.adsdk.Ry.tU.LbE.QlQ Ry() {
        return com.bytedance.adsdk.Ry.tU.LbE.KN.NUMBER;
    }
}
