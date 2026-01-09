package com.bytedance.adsdk.ugeno.LbE.zJ;

import android.content.Context;
import android.util.Log;
/* loaded from: classes.dex */
public class tU extends Ry implements com.bytedance.adsdk.ugeno.LbE.Ry.LbE {
    private com.bytedance.adsdk.ugeno.LbE.Ry.zJ QM;

    public tU(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.LbE.zJ.Ry
    public boolean Ry(Object... objArr) {
        com.bytedance.adsdk.ugeno.LbE.Ry.Ry NpP = this.tU.NpP();
        if (NpP != null) {
            com.bytedance.adsdk.ugeno.LbE.Ry.zJ Ry = NpP.Ry(this.KN);
            this.QM = Ry;
            if (Ry != null) {
                Ry.Ry(this);
                return false;
            }
            NpP.Ry(this.KN, new com.bytedance.adsdk.ugeno.LbE.Ry.tU());
            return false;
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.LbE.Ry.LbE
    public void Ry(String str) {
        Log.d("UGBaseEventMonitor", "receive: ");
        this.Ry.Ry(this.tU, this.KN, this.zJ.tU());
    }
}
