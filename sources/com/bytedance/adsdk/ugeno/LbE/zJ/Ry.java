package com.bytedance.adsdk.ugeno.LbE.zJ;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.LbE.ISU;
import com.bytedance.adsdk.ugeno.LbE.KN;
import com.bytedance.adsdk.ugeno.LbE.tU;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class Ry {
    protected String ISU;
    protected String KN;
    protected tU.Ry LbE;
    protected Map<String, String> QlQ;
    protected ISU Ry;
    protected Context jC;
    protected com.bytedance.adsdk.ugeno.tU.zJ tU;
    protected com.bytedance.adsdk.ugeno.LbE.tU zJ;

    /* renamed from: com.bytedance.adsdk.ugeno.LbE.zJ.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0175Ry {
        public static Ry Ry(Context context, com.bytedance.adsdk.ugeno.tU.zJ zJVar, JSONObject jSONObject, JSONObject jSONObject2) {
            com.bytedance.adsdk.ugeno.LbE.tU Ry;
            tU.Ry Ry2;
            if (zJVar == null || jSONObject == null || (Ry = com.bytedance.adsdk.ugeno.LbE.tU.Ry(jSONObject, jSONObject2)) == null || (Ry2 = Ry.Ry()) == null) {
                return null;
            }
            if (TextUtils.equals(Ry2.Ry(), "custom")) {
                tU tUVar = new tU(context);
                tUVar.Ry(zJVar);
                tUVar.Ry(Ry);
                tUVar.Ry();
                return tUVar;
            }
            com.bytedance.adsdk.ugeno.LbE.zJ Ry3 = KN.Ry(Ry2.tU());
            if (Ry3 == null) {
                return null;
            }
            Ry Ry4 = Ry3.Ry(context);
            Ry4.Ry(zJVar);
            Ry4.Ry(Ry);
            Ry4.Ry();
            return Ry4;
        }
    }

    public Ry(Context context) {
        this.jC = context;
    }

    public void Ry() {
        this.LbE = this.zJ.Ry();
        com.bytedance.adsdk.ugeno.LbE.tU tUVar = this.zJ;
        if (tUVar == null) {
            return;
        }
        tU.Ry Ry = tUVar.Ry();
        this.LbE = Ry;
        if (Ry == null) {
            return;
        }
        this.QlQ = Ry.zJ();
        this.KN = this.LbE.tU();
        this.ISU = this.LbE.Ry();
    }

    public abstract boolean Ry(Object... objArr);

    public String tU() {
        return this.KN;
    }

    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        this.tU = zJVar;
    }

    public void Ry(com.bytedance.adsdk.ugeno.LbE.tU tUVar) {
        this.zJ = tUVar;
    }

    public void Ry(ISU isu) {
        this.Ry = isu;
    }
}
