package com.bytedance.adsdk.Ry.tU.tU.Ry;

import com.ironsource.b9;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ISU implements com.bytedance.adsdk.Ry.tU.tU.Ry {
    private final Object Ry;

    public ISU(String str) {
        if (str.equalsIgnoreCase("true")) {
            this.Ry = Boolean.TRUE;
        } else if (str.equalsIgnoreCase(TelemetryEventStrings.Value.FALSE)) {
            this.Ry = Boolean.FALSE;
        } else if (str.equalsIgnoreCase("null")) {
            this.Ry = null;
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public Object Ry(Map<String, JSONObject> map) {
        return this.Ry;
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public String tU() {
        Object obj = this.Ry;
        if (obj != null) {
            return obj.toString();
        }
        return "NULL";
    }

    public String toString() {
        return "KeywordNode [keywordValue=" + this.Ry + b9.i.f23668e;
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public com.bytedance.adsdk.Ry.tU.LbE.QlQ Ry() {
        return com.bytedance.adsdk.Ry.tU.LbE.KN.CONSTANT;
    }
}
