package com.bytedance.sdk.openadsdk.LbE.Ry;

import android.content.Context;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jOT implements com.bytedance.sdk.component.KN.Ry.QlQ {
    private final String Ry = "[6509]";

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public com.bytedance.sdk.component.KN.Ry.ISU AC() {
        return null;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public com.bytedance.sdk.component.KN.Ry.QlQ.zJ BOt() {
        return new ISU();
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public boolean ISU() {
        return false;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public int KN() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public Executor LbE() {
        return qi.zJ();
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public String QM() {
        return xD.zJ();
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public Executor QlQ() {
        return qi.ISU();
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public com.bytedance.sdk.component.KN.Ry.LbE.Ry Ry(JSONObject jSONObject) {
        return null;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public boolean fzd() {
        return BinderPoolService.Ry;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public boolean jC() {
        return true;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public com.bytedance.sdk.component.KN.Ry.KN jOT() {
        com.bytedance.sdk.component.KN.Ry.KN Ry;
        synchronized (this) {
            Ry = com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(FtF.Ry());
        }
        return Ry;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public long kj() {
        long Ry = com.bytedance.sdk.openadsdk.ri.Ry.Ry("log_queue_timeout", 40000);
        if (Ry < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL || Ry > 120000) {
            return 40000L;
        }
        return Ry;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public boolean tU() {
        return false;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public void yN() {
        Ry.Ry(Ry.KN);
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public boolean zJ() {
        return true;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public boolean Ry() {
        return false;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public String tU(String str) {
        return com.bytedance.sdk.component.LbE.Ry.Ry(str, com.bytedance.sdk.openadsdk.core.Ry.Ry());
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public int zJ(String str) {
        return pjf.vIB().CD().Ry(str);
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public boolean Ry(Context context) {
        return kj.Ry(context);
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public String Ry(String str) {
        return com.bytedance.sdk.component.LbE.Ry.tU(str, com.bytedance.sdk.openadsdk.core.Ry.Ry());
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public void Ry(boolean z10, int i10, long j10, com.bytedance.sdk.component.KN.Ry.KN.LbE lbE) {
        Runnable Ry;
        if (lbE == null) {
            return;
        }
        Ry.Ry(Ry.zJ, z10, i10, j10);
        if (z10) {
            com.bytedance.sdk.openadsdk.fzd.zJ.Ry("track_link_result", false, (com.bytedance.sdk.openadsdk.fzd.tU) new yN(true, lbE));
            return;
        }
        fzd CD = pjf.vIB().CD();
        if (CD != null && lbE.LbE() < CD.Ry(lbE.KN())) {
            if (!CD.Ry() || (Ry = lbE.Ry(com.bytedance.sdk.openadsdk.core.AC.Ry(FtF.Ry()), null)) == null) {
                return;
            }
            qi.Ry().schedule(Ry, CD.tU(lbE.KN()), TimeUnit.SECONDS);
            return;
        }
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("track_link_result", false, (com.bytedance.sdk.openadsdk.fzd.tU) new yN(false, lbE));
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ
    public void Ry(boolean z10) {
        Ry.Ry(Ry.KN, z10);
    }
}
