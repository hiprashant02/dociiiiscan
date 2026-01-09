package com.bytedance.adsdk.Ry.tU.tU.Ry;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class BOt implements com.bytedance.adsdk.Ry.tU.tU.Ry {
    private com.bytedance.adsdk.Ry.tU.tU.Ry[] Ry;
    private String tU;
    private com.bytedance.adsdk.Ry.tU.Ry.Ry zJ;

    public BOt(String str) {
        this.tU = str;
    }

    public void Ry(com.bytedance.adsdk.Ry.tU.tU.Ry[] ryArr) {
        this.Ry = ryArr;
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public String tU() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.tU);
        sb2.append("(");
        com.bytedance.adsdk.Ry.tU.tU.Ry[] ryArr = this.Ry;
        if (ryArr != null && ryArr.length > 0) {
            int i10 = 0;
            while (true) {
                com.bytedance.adsdk.Ry.tU.tU.Ry[] ryArr2 = this.Ry;
                if (i10 >= ryArr2.length) {
                    break;
                }
                sb2.append(ryArr2[i10].tU());
                sb2.append(SchemaConstants.SEPARATOR_COMMA);
                i10++;
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public Object Ry(Map<String, JSONObject> map) {
        com.bytedance.adsdk.Ry.tU.Ry.Ry ry = new com.bytedance.adsdk.Ry.tU.Ry.Ry();
        this.zJ = ry;
        ry.Ry(this.tU);
        Object[] objArr = new Object[this.Ry.length];
        int i10 = 0;
        while (true) {
            com.bytedance.adsdk.Ry.tU.tU.Ry[] ryArr = this.Ry;
            if (i10 < ryArr.length) {
                com.bytedance.adsdk.Ry.tU.tU.Ry ry2 = ryArr[i10];
                if (ry2 != null) {
                    objArr[i10] = ry2.Ry(map);
                }
                i10++;
            } else {
                this.zJ.Ry(objArr);
                return com.bytedance.adsdk.Ry.ISU.Ry(this.tU).Ry(map.get("default_key"), objArr);
            }
        }
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public com.bytedance.adsdk.Ry.tU.LbE.QlQ Ry() {
        return com.bytedance.adsdk.Ry.tU.LbE.tU.METHOD;
    }
}
