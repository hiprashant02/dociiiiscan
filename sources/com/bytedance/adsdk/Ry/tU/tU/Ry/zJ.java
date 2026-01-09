package com.bytedance.adsdk.Ry.tU.tU.Ry;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ extends FtF {
    public zJ() {
        super(com.bytedance.adsdk.Ry.tU.LbE.zJ.DOUBLE_BAR);
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public Object Ry(Map<String, JSONObject> map) {
        boolean z10;
        if (!com.bytedance.adsdk.Ry.tU.QlQ.tU.Ry(this.Ry.Ry(map)) && !com.bytedance.adsdk.Ry.tU.QlQ.tU.Ry(this.tU.Ry(map))) {
            z10 = false;
        } else {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry.FtF
    public String toString() {
        return tU();
    }
}
