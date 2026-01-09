package com.bytedance.adsdk.Ry.tU.tU.Ry;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jC extends FtF {
    public jC() {
        super(com.bytedance.adsdk.Ry.tU.LbE.zJ.LT_EQ);
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public Object Ry(Map<String, JSONObject> map) {
        Object Ry;
        Object Ry2 = this.Ry.Ry(map);
        if (Ry2 == null || (Ry = this.tU.Ry(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.Ry.tU.QlQ.Ry.zJ.Ry(Ry2, (Number) Ry)).booleanValue());
    }
}
