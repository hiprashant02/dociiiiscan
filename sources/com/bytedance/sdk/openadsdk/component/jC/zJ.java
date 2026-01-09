package com.bytedance.sdk.openadsdk.component.jC;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.kj;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.tU.Ry;
import y3.c;
/* loaded from: classes.dex */
public class zJ implements Ry.InterfaceC0248Ry {
    private tU LbE;
    private boolean QlQ = false;
    private Context Ry;
    private FrameLayout tU;
    private vv zJ;

    public zJ(Context context) {
        this.Ry = context.getApplicationContext();
    }

    public long AC() {
        tU tUVar = this.LbE;
        if (tUVar != null) {
            return tUVar.QlQ();
        }
        return 0L;
    }

    public void BOt() {
        tU tUVar = this.LbE;
        if (tUVar != null) {
            tUVar.tU();
        }
    }

    public void ISU() {
        try {
            if (LbE()) {
                this.LbE.Ry();
            }
        } catch (Throwable th2) {
            AC.Ry("TTAppOpenVideoManager", "open_ad", "AppOpenVideoManager onPause throw Exception :" + th2.getMessage());
        }
    }

    public boolean KN() {
        tU tUVar = this.LbE;
        if (tUVar != null && tUVar.pjf()) {
            return true;
        }
        return false;
    }

    public boolean LbE() {
        tU tUVar = this.LbE;
        if (tUVar != null && tUVar.AC() != null && this.LbE.AC().KN()) {
            return true;
        }
        return false;
    }

    public void QM() {
        tU tUVar = this.LbE;
        if (tUVar == null) {
            return;
        }
        tUVar.zJ();
        this.LbE = null;
    }

    public boolean QlQ() {
        tU tUVar = this.LbE;
        if (tUVar != null && tUVar.AC() != null && this.LbE.AC().ISU()) {
            return true;
        }
        return false;
    }

    public void Ry(FrameLayout frameLayout, vv vvVar) {
        this.tU = frameLayout;
        this.zJ = vvVar;
        this.LbE = new tU(this.Ry, frameLayout, vvVar);
    }

    public long fzd() {
        tU tUVar = this.LbE;
        if (tUVar != null) {
            return tUVar.jC() + this.LbE.KN();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.tU.Ry.InterfaceC0248Ry
    public long getVideoProgress() {
        return AC();
    }

    public void jC() {
        try {
            if (QlQ()) {
                BOt();
            }
        } catch (Throwable th2) {
            AC.Ry("TTAppOpenVideoManager", "onContinue throw Exception :" + th2.getMessage());
        }
    }

    public void jOT() {
        tU tUVar = this.LbE;
        if (tUVar == null) {
            return;
        }
        this.Ry = null;
        tUVar.zJ();
        this.LbE = null;
    }

    public boolean tU() {
        return this.QlQ;
    }

    public long yN() {
        tU tUVar = this.LbE;
        if (tUVar != null) {
            return tUVar.KN();
        }
        return 0L;
    }

    public boolean zJ() {
        tU tUVar = this.LbE;
        if (tUVar != null && tUVar.AC() != null && this.LbE.AC().tU()) {
            return true;
        }
        return false;
    }

    public boolean Ry() {
        com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry = vv.Ry(CacheDirFactory.getICacheDir(0).tU(), this.zJ);
        Ry.tU(this.zJ.FKK());
        Ry.Ry(this.tU.getWidth());
        Ry.tU(this.tU.getHeight());
        Ry.zJ(this.zJ.Cn());
        Ry.Ry(0L);
        Ry.Ry(true);
        return this.LbE.Ry(Ry);
    }

    public void Ry(boolean z10) {
        this.QlQ = z10;
    }

    public void Ry(c.b bVar) {
        tU tUVar = this.LbE;
        if (tUVar != null) {
            tUVar.Ry(bVar);
        }
    }

    public boolean Ry(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.Ry ry, vv vvVar) {
        Ry(frameLayout, vvVar);
        Ry(ry);
        try {
            return Ry();
        } catch (Throwable th2) {
            AC.Ry("TTAppOpenVideoManager", "open_ad", "ttAppOpenAd playVideo error: " + th2.getMessage());
            return false;
        }
    }

    public void Ry(int i10) {
        if (this.LbE != null) {
            kj.Ry ry = new kj.Ry();
            ry.Ry(AC());
            ry.zJ(fzd());
            ry.tU(yN());
            ry.zJ(i10);
            ry.LbE(this.LbE.ISU());
            this.LbE.Ry(ry);
        }
    }
}
