package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.jC.fzd;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.uV;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jC {
    private final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry BOt;
    private final vv ISU;
    private final Activity KN;
    private tU QM;
    com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN Ry;
    private final String jC;
    private boolean jOT;
    Handler tU;
    boolean zJ = false;
    boolean LbE = false;
    boolean QlQ = false;

    public jC(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        this.BOt = ry;
        this.KN = ry.f10823cm;
        this.ISU = ry.tU;
        this.jC = ry.QlQ;
    }

    public void AC() {
        if (vv.QlQ(this.ISU) && this.ISU.gM() == 3 && this.ISU.kV() == 0) {
            try {
                if (this.ISU.il() == 1) {
                    int zJ = uV.zJ(FtF.Ry(), 90.0f);
                    FrameLayout frameLayout = (FrameLayout) this.QM.getBackupContainerBackgroundView();
                    if (frameLayout != null) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                        layoutParams.bottomMargin = zJ;
                        frameLayout.setLayoutParams(layoutParams);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void BOt() {
        tU tUVar = this.QM;
        if (tUVar == null) {
            return;
        }
        tUVar.jC();
    }

    public void ISU() {
        tU tUVar = this.QM;
        if (tUVar != null) {
            tUVar.BOt();
        }
    }

    public void KN() {
        if (this.jOT) {
            return;
        }
        this.jOT = true;
        tU tUVar = this.QM;
        if (tUVar != null) {
            tUVar.jOT();
        }
        Handler handler = this.tU;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public boolean LbE() {
        return this.LbE;
    }

    public int QM() {
        tU tUVar = this.QM;
        if (tUVar != null) {
            return tUVar.getDynamicShowType();
        }
        return 0;
    }

    public Handler QlQ() {
        if (this.tU == null) {
            this.tU = new Handler(Looper.getMainLooper());
        }
        return this.tU;
    }

    public void Ry(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.FtF ftF) {
        if (this.QlQ) {
            return;
        }
        this.QlQ = true;
        tU tUVar = new tU(this.BOt, adSlot, this.jC);
        this.QM = tUVar;
        ftF.Ry(tUVar, tUVar.getVideoFrameLayout());
    }

    public boolean jC() {
        tU tUVar = this.QM;
        if (tUVar == null) {
            return false;
        }
        return tUVar.yN();
    }

    public void jOT() {
        tU tUVar = this.QM;
        if (tUVar == null) {
            return;
        }
        tUVar.QM();
        this.QM.BOt();
    }

    public FrameLayout tU() {
        tU tUVar = this.QM;
        if (tUVar != null) {
            FrameLayout videoFrameLayout = tUVar.getVideoFrameLayout();
            if (this.QM.yN()) {
                AC();
            }
            return videoFrameLayout;
        }
        return null;
    }

    public boolean zJ() {
        return this.zJ;
    }

    public tU Ry() {
        return this.QM;
    }

    public void tU(boolean z10) {
        this.LbE = z10;
    }

    public void Ry(boolean z10) {
        this.zJ = z10;
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.jC.QM qm2, com.bytedance.sdk.openadsdk.core.jC.jC jCVar) {
        vv vvVar;
        if (this.QM == null || (vvVar = this.ISU) == null) {
            return;
        }
        this.Ry = Ry(vvVar);
        qm2.Ry(this.QM);
        qm2.Ry(this.Ry);
        this.QM.setClickListener(qm2);
        jCVar.Ry((View) this.QM);
        jCVar.Ry(this.Ry);
        this.QM.setClickCreativeListener(jCVar);
    }

    private com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN Ry(vv vvVar) {
        if (vvVar.HVo() == 4) {
            return com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU.Ry(this.KN, vvVar, this.jC);
        }
        return null;
    }

    public void Ry(fzd fzdVar) {
        tU tUVar = this.QM;
        if (tUVar == null) {
            return;
        }
        tUVar.setExpressVideoListenerProxy(fzdVar);
    }

    public void Ry(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        tU tUVar = this.QM;
        if (tUVar == null) {
            return;
        }
        tUVar.setExpressInteractionListener(pAGExpressAdWrapperListener);
    }

    public JSONObject Ry(JSONObject jSONObject) {
        tU tUVar = this.QM;
        if (tUVar != null) {
            return tUVar.Ry(jSONObject, this.BOt.tU);
        }
        return null;
    }

    public void Ry(int i10, boolean z10) {
        tU tUVar = this.QM;
        if (tUVar != null) {
            tUVar.Ry(i10, z10, false);
        }
    }

    public void Ry(int i10, String str) {
        tU tUVar = this.QM;
        if (tUVar != null) {
            tUVar.tU(i10, str);
        }
    }
}
