package com.bytedance.sdk.openadsdk.component.reward.tU;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.kj;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.HashMap;
import java.util.List;
/* loaded from: classes.dex */
public class jC extends tU {
    private String ACI;
    private com.bytedance.sdk.openadsdk.component.reward.view.QlQ FtF;

    /* renamed from: kj  reason: collision with root package name */
    private final int f10834kj;
    private ViewGroup pjf;

    public jC(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        super(ry);
        this.ACI = "fullscreen_interstitial_ad";
        this.f10834kj = this.tU.wJ();
    }

    private void Ry(ImageView imageView) {
        List<kj> fEc;
        kj kjVar;
        vv vvVar = this.tU;
        if (vvVar == null || (fEc = vvVar.fEc()) == null || fEc.size() <= 0 || (kjVar = fEc.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.QM.LbE.Ry(fEc.get(0)).zJ(2).Ry(com.bytedance.sdk.openadsdk.QM.zJ.Ry(this.tU, kjVar.Ry(), imageView));
    }

    private void gM() {
        if (this.pjf == null) {
            return;
        }
        Ry((View) this.FtF);
    }

    private void iy() {
        FrameLayout.LayoutParams layoutParams;
        FrameLayout frameLayout = new FrameLayout(this.Ry.f10823cm);
        this.pjf = frameLayout;
        frameLayout.setId(fzd.jw);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        this.pjf.setLayoutParams(layoutParams2);
        View jOT = this.Ry.NpP.jOT();
        if (jOT != null) {
            layoutParams2.bottomMargin = jOT.getHeight();
        }
        com.bytedance.sdk.openadsdk.component.reward.view.QlQ qlQ = new com.bytedance.sdk.openadsdk.component.reward.view.QlQ(this.Ry.f10823cm);
        this.FtF = qlQ;
        qlQ.setId(fzd.Qd);
        if (this.Ry.tU.il() == 1) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -1);
        }
        layoutParams.gravity = 17;
        this.FtF.setLayoutParams(layoutParams);
        this.pjf.addView(this.FtF);
        gM();
    }

    private void kV() {
        kj kjVar;
        List<kj> fEc = this.tU.fEc();
        if (fEc != null && fEc.size() > 0 && (kjVar = fEc.get(0)) != null) {
            try {
                int tU = kjVar.tU();
                int zJ = kjVar.zJ();
                if (tU != 0 && zJ != 0) {
                    this.FtF.setRatio(tU / zJ);
                    return;
                }
                int i10 = this.f10834kj;
                if (i10 == 33) {
                    this.FtF.setRatio(1.0f);
                } else if (i10 == 3) {
                    this.FtF.setRatio(1.91f);
                } else {
                    this.FtF.setRatio(0.56f);
                }
            } catch (Exception e10) {
                AC.Ry("TTAD.RFTI", e10.getMessage());
            }
        }
    }

    private boolean qi() {
        vv vvVar = this.tU;
        if (vvVar == null || vvVar.qv() != 2) {
            return false;
        }
        return true;
    }

    private void tU(vv vvVar) {
        if (vvVar != null && this.FtF != null) {
            kV();
            Ry((ImageView) this.FtF);
        }
    }

    private com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN zJ(vv vvVar) {
        if (vvVar.HVo() == 4) {
            return new com.bytedance.sdk.openadsdk.ACI.Ry.Ry.LbE(FtF.Ry(), vvVar, this.ACI);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void ISU() {
        boolean z10;
        if (com.bytedance.sdk.openadsdk.core.model.FtF.tU(this.tU)) {
            this.KN.tU(8);
        }
        this.jC.zJ(false);
        this.jC.LbE(false);
        if (this.tU.qv() == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.jC.Ry(false);
            this.KN.QlQ(8);
            return;
        }
        this.jC.Ry(this.tU.GzA());
        if (this.Ry.FKK) {
            Message obtain = Message.obtain();
            obtain.what = 900;
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
            int bi2 = (int) (ry.pIU.bi() * 1000.0d);
            ry.QM = bi2;
            obtain.arg1 = bi2;
            this.Ry.YrO.sendMessage(obtain);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public boolean KN() {
        return qi();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public boolean QlQ() {
        if (!qi() && !pIU.ISU(this.tU)) {
            return false;
        }
        return true;
    }

    protected void Ry(View view) {
        if (view == null || this.Ry.f10823cm == null || this.tU == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.tU.tU tUVar = this.AC;
        if (tUVar == null) {
            Activity activity = this.Ry.f10823cm;
            vv vvVar = this.tU;
            String str = this.ACI;
            tUVar = new com.bytedance.sdk.openadsdk.core.tU.Ry(activity, vvVar, str, xD.Ry(str));
            tUVar.Ry(zJ(this.tU));
            HashMap hashMap = new HashMap();
            if (pIU.ACI(this.tU)) {
                hashMap.put("click_scence", 3);
            } else {
                hashMap.put("click_scence", 1);
            }
            tUVar.Ry(hashMap);
        }
        Activity activity2 = this.Ry.f10823cm;
        if (activity2 != null) {
            tUVar.Ry(activity2);
        }
        view.setOnTouchListener(tUVar);
        view.setOnClickListener(tUVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void Ry(FrameLayout frameLayout) {
        try {
            iy();
            tU(this.tU);
            frameLayout.addView(this.pjf);
        } catch (Exception e10) {
            Log.e("TTAD.RFTI", "bindAd: ", e10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void Ry(com.bytedance.sdk.openadsdk.component.reward.view.ISU isu) {
        if (com.bytedance.sdk.openadsdk.core.model.FtF.tU(this.tU)) {
            LbE.tU(isu);
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
            ry.jM.Ry((long) (ry.pIU.bi() * 1000.0d));
        } else if (!com.bytedance.sdk.openadsdk.core.model.FtF.LbE(this.tU) && !com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(this.tU)) {
            super.Ry(isu);
        } else {
            LbE.zJ(isu);
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.Ry;
            ry2.jM.Ry((long) (ry2.pIU.bi() * 1000.0d));
        }
    }

    public static boolean Ry(vv vvVar) {
        return !vv.QlQ(vvVar) && vvVar.Kk() == 100.0f;
    }
}
