package com.bytedance.adsdk.Ry.tU.tU.Ry;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class fzd extends FtF {
    public fzd() {
        super(com.bytedance.adsdk.Ry.tU.LbE.zJ.NOT_EQ);
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public Object Ry(Map<String, JSONObject> map) {
        Object Ry = this.Ry.Ry(map);
        Object Ry2 = this.tU.Ry(map);
        if (Ry == null && Ry2 == null) {
            return Boolean.FALSE;
        }
        if (Ry == null && Ry2 != null) {
            return Boolean.TRUE;
        }
        if (Ry != null && Ry2 == null) {
            return Boolean.TRUE;
        }
        if ((Ry instanceof Number) && (Ry2 instanceof Number)) {
            return Boolean.valueOf(!com.bytedance.adsdk.Ry.tU.QlQ.Ry.tU.Ry((Number) Ry, (Number) Ry2));
        }
        return Boolean.valueOf(!Ry.equals(Ry2));
    }
}
