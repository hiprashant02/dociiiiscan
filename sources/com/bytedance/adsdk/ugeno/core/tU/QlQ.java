package com.bytedance.adsdk.ugeno.core.tU;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.ugeno.ISU.QM;
import com.bytedance.adsdk.ugeno.core.AC;
import com.bytedance.adsdk.ugeno.core.BOt;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationResponse;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ implements QM.Ry {
    private Handler ISU = new QM(Looper.getMainLooper(), this);
    private com.bytedance.adsdk.ugeno.tU.zJ KN;
    private Context LbE;
    private BOt QlQ;
    private boolean Ry;
    private int tU;
    private AC zJ;

    public QlQ(Context context, BOt bOt, com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        this.LbE = context;
        this.QlQ = bOt;
        this.KN = zJVar;
    }

    public void Ry(AC ac2) {
        this.zJ = ac2;
    }

    public void Ry() {
        BOt bOt = this.QlQ;
        if (bOt == null) {
            return;
        }
        JSONObject zJ = bOt.zJ();
        try {
            this.tU = Integer.parseInt(com.bytedance.adsdk.ugeno.zJ.tU.Ry(zJ.optString(MicrosoftAuthorizationResponse.INTERVAL, "8000"), this.KN.BOt()));
            this.Ry = zJ.optBoolean("repeat");
            this.ISU.sendEmptyMessageDelayed(1001, this.tU);
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ISU.QM.Ry
    public void Ry(Message message) {
        if (message.what != 1001) {
            return;
        }
        AC ac2 = this.zJ;
        if (ac2 != null) {
            BOt bOt = this.QlQ;
            com.bytedance.adsdk.ugeno.tU.zJ zJVar = this.KN;
            ac2.Ry(bOt, zJVar, zJVar);
        }
        if (this.Ry) {
            this.ISU.sendEmptyMessageDelayed(1001, this.tU);
        } else {
            this.ISU.removeMessages(1001);
        }
    }
}
