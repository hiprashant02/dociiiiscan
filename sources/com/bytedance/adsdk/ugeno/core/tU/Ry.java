package com.bytedance.adsdk.ugeno.core.tU;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.ISU.QM;
import com.bytedance.adsdk.ugeno.core.AC;
import com.bytedance.adsdk.ugeno.core.BOt;
import com.bytedance.adsdk.ugeno.core.ISU;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry implements QM.Ry {
    private Handler KN = new QM(Looper.getMainLooper(), this);
    private BOt LbE;
    private com.bytedance.adsdk.ugeno.tU.zJ QlQ;
    private int Ry;
    private AC tU;
    private Context zJ;

    public Ry(Context context, BOt bOt, com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        this.zJ = context;
        this.LbE = bOt;
        this.QlQ = zJVar;
    }

    public void Ry(AC ac2) {
        this.tU = ac2;
    }

    public void Ry() {
        BOt bOt = this.LbE;
        if (bOt == null) {
            return;
        }
        try {
            int parseInt = Integer.parseInt(com.bytedance.adsdk.ugeno.zJ.tU.Ry(bOt.zJ().optString("delay"), this.QlQ.BOt()));
            this.Ry = parseInt;
            this.KN.sendEmptyMessageDelayed(1001, parseInt);
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ISU.QM.Ry
    public void Ry(Message message) {
        if (message.what != 1001) {
            return;
        }
        JSONObject zJ = this.LbE.zJ();
        if (TextUtils.equals(zJ.optString("type"), "onAnimation")) {
            String optString = zJ.optString("nodeId");
            com.bytedance.adsdk.ugeno.tU.zJ zJVar = this.QlQ;
            com.bytedance.adsdk.ugeno.tU.zJ zJ2 = zJVar.tU(zJVar).zJ(optString);
            new ISU(zJ2.QM(), com.bytedance.adsdk.ugeno.core.Ry.Ry(zJ.optJSONObject("animatorSet"), zJ2)).Ry();
        } else {
            AC ac2 = this.tU;
            if (ac2 != null) {
                BOt bOt = this.LbE;
                com.bytedance.adsdk.ugeno.tU.zJ zJVar2 = this.QlQ;
                ac2.Ry(bOt, zJVar2, zJVar2);
            }
        }
        this.KN.removeMessages(1001);
    }
}
