package com.bytedance.sdk.openadsdk.core.AC;

import com.bytedance.sdk.openadsdk.core.AC.zJ.Ry;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU extends zJ {
    private long BOt;
    private long jOT;

    public tU(int i10, int i11, long j10, long j11, Ry.EnumC0230Ry enumC0230Ry, Ry.tU tUVar, String str, List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list, List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list2, String str2) {
        super(i10, i11, enumC0230Ry, tUVar, str, list, list2, str2);
        this.BOt = j10;
        this.jOT = j11;
        this.QM = "icon_click";
    }

    @Override // com.bytedance.sdk.openadsdk.core.AC.zJ
    public JSONObject Ry() {
        JSONObject Ry = super.Ry();
        if (Ry != null) {
            Ry.put("offset", this.BOt);
            Ry.put(IronSourceConstants.EVENTS_DURATION, this.jOT);
        }
        return Ry;
    }

    public static tU Ry(JSONObject jSONObject) {
        zJ tU = zJ.tU(jSONObject);
        if (tU == null) {
            return null;
        }
        return new tU(tU.Ry, tU.tU, jSONObject.optLong("offset", -1L), jSONObject.optLong(IronSourceConstants.EVENTS_DURATION, -1L), tU.zJ, tU.LbE, tU.QlQ, tU.KN, tU.ISU, tU.jC);
    }
}
