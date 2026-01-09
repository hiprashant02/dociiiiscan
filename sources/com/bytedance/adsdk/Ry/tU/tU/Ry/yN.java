package com.bytedance.adsdk.Ry.tU.tU.Ry;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class yN extends FtF {
    public yN() {
        super(com.bytedance.adsdk.Ry.tU.LbE.zJ.MULTI);
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public Object Ry(Map<String, JSONObject> map) {
        Object Ry;
        Object Ry2 = this.Ry.Ry(map);
        if (Ry2 == null || (Ry = this.tU.Ry(map)) == null) {
            return null;
        }
        return com.bytedance.adsdk.Ry.tU.QlQ.Ry.ISU.Ry((Number) Ry2, (Number) Ry);
    }
}
