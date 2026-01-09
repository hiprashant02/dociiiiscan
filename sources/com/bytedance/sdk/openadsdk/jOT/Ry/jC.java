package com.bytedance.sdk.openadsdk.jOT.Ry;

import com.bytedance.sdk.component.Ry.FtF;
import com.bytedance.sdk.openadsdk.core.iy;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jC extends com.bytedance.sdk.component.Ry.QlQ<JSONObject, JSONObject> {
    private final iy Ry;
    private final String tU;

    public jC(iy iyVar, String str) {
        this.Ry = iyVar;
        this.tU = str;
    }

    public static void Ry(FtF ftF, iy iyVar) {
        ftF.Ry("endcardDynamicCreatives", new jC(iyVar, "endcardDynamicCreatives"));
        ftF.Ry("multiOpenCovert", new jC(iyVar, "multiOpenCovert"));
        ftF.Ry("skipToNextAd", new jC(iyVar, "skipToNextAd"));
    }

    @Override // com.bytedance.sdk.component.Ry.QlQ
    public JSONObject Ry(JSONObject jSONObject, com.bytedance.sdk.component.Ry.KN kn2) {
        if ("endcardDynamicCreatives".equals(this.tU)) {
            return this.Ry.ISU(jSONObject);
        }
        if ("multiOpenCovert".equals(this.tU)) {
            this.Ry.jC(jSONObject);
            return null;
        } else if ("skipToNextAd".equals(this.tU)) {
            this.Ry.Ry(jSONObject, this.tU);
            return null;
        } else {
            return null;
        }
    }
}
