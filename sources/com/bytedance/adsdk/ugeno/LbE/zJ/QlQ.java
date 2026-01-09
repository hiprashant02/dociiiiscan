package com.bytedance.adsdk.ugeno.LbE.zJ;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bytedance.adsdk.ugeno.ISU.QM;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
/* loaded from: classes.dex */
public class QlQ extends Ry implements QM.Ry {
    private int AC;
    private int BOt;
    private int QM;
    private Handler jOT;

    public QlQ(Context context) {
        super(context);
        this.BOt = 0;
        this.jOT = new QM(Looper.getMainLooper(), this);
        this.AC = 0;
    }

    @Override // com.bytedance.adsdk.ugeno.LbE.zJ.Ry
    public boolean Ry(Object... objArr) {
        Map<String, String> map = this.QlQ;
        if (map != null) {
            int Ry = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(map.get("loop"), 0);
            this.QM = Ry;
            if (Ry <= 0) {
                this.AC = -1;
            } else {
                this.AC = Ry;
            }
            this.BOt = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(this.QlQ.get(IronSourceConstants.EVENTS_DURATION), 0);
        }
        this.jOT.sendEmptyMessageDelayed(1001, this.BOt);
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.ISU.QM.Ry
    public void Ry(Message message) {
        int i10;
        int i11;
        if (message.what != 1001) {
            return;
        }
        Log.d("UGBaseEventMonitor", "handleMsg: execute timer event" + this.AC);
        this.Ry.Ry(this.tU, this.KN, this.zJ.tU());
        int i12 = this.AC + (-1);
        this.AC = i12;
        if (i12 < 0 && (i11 = this.BOt) != 0) {
            this.jOT.sendEmptyMessageDelayed(1001, i11);
        } else if (i12 > 0 && (i10 = this.BOt) != 0) {
            this.jOT.sendEmptyMessageDelayed(1001, i10);
        } else {
            this.jOT.removeMessages(1001);
        }
    }
}
