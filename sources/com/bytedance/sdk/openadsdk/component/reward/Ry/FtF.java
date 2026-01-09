package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import c4.b;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.kj;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.yN.LbE.Ry;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;
import v3.a;
import y3.c;
/* loaded from: classes.dex */
public class FtF {
    private long AC;
    private boolean ACI;
    private final String BOt;
    private final Ry FtF;
    private final Activity ISU;
    c KN;
    final boolean LbE;
    private FrameLayout QM;
    private String fzd;
    private final com.bytedance.sdk.openadsdk.core.model.vv jC;
    private long jOT;
    private boolean pjf;

    /* renamed from: ri  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.LbE.ISU f10818ri;
    private Ry.InterfaceC0251Ry vv;
    boolean zJ;
    protected boolean Ry = false;
    boolean tU = false;
    protected boolean QlQ = false;
    private int yN = -1;

    /* renamed from: kj  reason: collision with root package name */
    private HashSet<String> f10817kj = new HashSet<>();

    public FtF(Ry ry) {
        this.FtF = ry;
        this.ISU = ry.f10823cm;
        this.jC = ry.tU;
        this.LbE = ry.LbE;
        this.BOt = ry.QlQ;
    }

    private void MSB() {
        c cVar = this.KN;
        if (cVar != null && cVar.AC() != null) {
            this.jOT = this.KN.QlQ();
            if (this.KN.AC().zJ() || !this.KN.AC().tU()) {
                this.KN.Ry();
                this.KN.zJ();
                this.Ry = true;
            }
        }
    }

    public void AC() {
        c cVar = this.KN;
        if (cVar == null) {
            return;
        }
        cVar.zJ();
        this.KN = null;
    }

    public int ACI() {
        c cVar = this.KN;
        if (cVar != null) {
            return cVar.ISU();
        }
        return 0;
    }

    public void BOt() {
        try {
            if (tU()) {
                this.KN.Ry();
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.tU("RewardFullVideoPlayerManager onPause throw Exception :" + th2.getMessage());
        }
    }

    public int FtF() {
        c cVar = this.KN;
        if (cVar != null) {
            return cVar.BOt();
        }
        return 0;
    }

    public void Gn() {
        AC();
    }

    public long ISU() {
        c cVar = this.KN;
        if (cVar != null) {
            return cVar.QlQ();
        }
        return this.jOT;
    }

    public boolean KN() {
        return this.Ry;
    }

    public boolean LbE() {
        c cVar = this.KN;
        return (cVar == null || cVar.AC() == null || !this.KN.AC().ISU()) ? false : true;
    }

    public long QM() {
        return this.jOT;
    }

    public boolean QlQ() {
        c cVar = this.KN;
        if (cVar != null && cVar.pjf()) {
            return true;
        }
        return false;
    }

    public boolean VgX() {
        c cVar = this.KN;
        if (cVar != null && cVar.AC() != null) {
            return this.KN.AC().Ry();
        }
        return false;
    }

    public double bi() {
        long LbE;
        com.bytedance.sdk.openadsdk.core.model.ACI BOt = this.jC.BOt();
        if (com.bytedance.sdk.openadsdk.core.model.FtF.LbE(this.jC) && BOt != null) {
            LbE = BOt.tU();
        } else if (com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(this.jC) && BOt != null) {
            LbE = BOt.LbE();
        } else {
            b Jl = this.jC.Jl();
            if (Jl != null) {
                return Jl.h() * Jl.D();
            }
            return 0.0d;
        }
        return LbE;
    }

    public boolean eJ() {
        c cVar = this.KN;
        if (cVar != null) {
            if (cVar.AC() != null) {
                a AC = this.KN.AC();
                if (AC.ISU() || AC.jC()) {
                    c cVar2 = this.KN;
                    if (cVar2 instanceof com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) {
                        ((com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) cVar2).MSB();
                    }
                    return true;
                }
            } else if (KN()) {
                Ry(false);
                c cVar3 = this.KN;
                if (cVar3 instanceof com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) {
                    ((com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) cVar3).MSB();
                }
                return true;
            }
        }
        return false;
    }

    public void fzd() {
        c cVar = this.KN;
        if (cVar != null) {
            cVar.tU();
        }
    }

    public View gM() {
        c cVar = this.KN;
        if (cVar instanceof com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) {
            return (View) ((com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) cVar).xD();
        }
        return null;
    }

    public void iy() {
        c cVar = this.KN;
        if (cVar instanceof com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) {
            ((com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) cVar).qi();
        }
    }

    public long jC() {
        return this.AC;
    }

    public long jOT() {
        c cVar = this.KN;
        if (cVar != null) {
            return cVar.KN();
        }
        return 0L;
    }

    public void kV() {
        c cVar = this.KN;
        if (cVar instanceof com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) {
            ((com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) cVar).uV();
        }
    }

    public void kj() {
        c cVar = this.KN;
        if (cVar != null) {
            cVar.Ry();
        }
    }

    public boolean kp() {
        if (this.KN != null) {
            return true;
        }
        return false;
    }

    public boolean pIU() {
        c cVar = this.KN;
        if (cVar != null && cVar.AC() == null) {
            return true;
        }
        return false;
    }

    public long pjf() {
        c cVar = this.KN;
        if (cVar != null) {
            return cVar.jC();
        }
        return 0L;
    }

    public void qi() {
        c cVar = this.KN;
        if (cVar instanceof com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) {
            ((com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) cVar).NpP();
        }
    }

    public boolean qv() {
        return this.zJ;
    }

    public long ri() {
        c cVar = this.KN;
        if (cVar != null) {
            return cVar.jC();
        }
        return 0L;
    }

    public void utO() {
        try {
            if (tU()) {
                this.QlQ = true;
                kj();
            }
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e10.getMessage());
        }
    }

    public long vv() {
        c cVar = this.KN;
        if (cVar != null) {
            return cVar.jC() + this.KN.KN();
        }
        return 0L;
    }

    public void yN() {
        c cVar = this.KN;
        if (cVar != null) {
            cVar.LbE();
        }
    }

    public void LbE(boolean z10) {
        this.ACI = z10;
        if (this.KN instanceof com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) {
            if (z10) {
                ((com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) this.KN).tU(this.jC.Jl().D());
                return;
            }
            this.jC.Jl().d(1);
            ((com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) this.KN).tU(1);
        }
    }

    public com.bytedance.sdk.openadsdk.LbE.ISU Ry() {
        return this.f10818ri;
    }

    public boolean tU() {
        c cVar = this.KN;
        return (cVar == null || cVar.AC() == null || !this.KN.AC().KN()) ? false : true;
    }

    public b4.a zJ() {
        c cVar = this.KN;
        if (cVar != null) {
            if (cVar instanceof com.bytedance.sdk.openadsdk.component.reward.zJ) {
                return ((com.bytedance.sdk.openadsdk.component.reward.zJ) cVar).ACI();
            }
            return cVar.yN();
        }
        return null;
    }

    private void tU(long j10, long j11) {
        int abs = (int) Math.abs(this.yN - j10);
        int i10 = this.yN;
        if (i10 < 0 || abs > 500 || i10 > j11 || abs >= 500 || this.f10817kj.contains(this.fzd)) {
            return;
        }
        if (this.yN > j10) {
            com.bytedance.sdk.openadsdk.core.fzd.zJ().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.FtF.1
                @Override // java.lang.Runnable
                public void run() {
                    FtF.this.utO();
                    FtF.this.FtF.utO.Ry(FtF.this.yN, FtF.this.fzd);
                }
            }, abs);
        } else {
            utO();
            this.FtF.utO.Ry(this.yN, this.fzd);
        }
        this.f10817kj.add(this.fzd);
    }

    public void Ry(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.LbE.ISU isu) {
        if (this.pjf) {
            return;
        }
        this.pjf = true;
        this.QM = frameLayout;
        this.f10818ri = isu;
        if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.jC)) {
            this.KN = new com.bytedance.sdk.openadsdk.core.yN.LbE.Ry(this.ISU, this.QM, this.jC, isu);
            LbE(this.ACI);
            Ry.InterfaceC0251Ry interfaceC0251Ry = this.vv;
            if (interfaceC0251Ry != null) {
                ((com.bytedance.sdk.openadsdk.core.yN.LbE.Ry) this.KN).Ry(interfaceC0251Ry);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.zJ zJVar = new com.bytedance.sdk.openadsdk.component.reward.zJ(this.jC, isu);
        this.KN = zJVar;
        Ry.InterfaceC0251Ry interfaceC0251Ry2 = this.vv;
        if (interfaceC0251Ry2 != null) {
            zJVar.Ry(interfaceC0251Ry2);
        }
    }

    public void zJ(boolean z10) {
        this.zJ = z10;
    }

    public void tU(boolean z10) {
        c cVar = this.KN;
        if (cVar != null) {
            cVar.tU(z10);
        }
    }

    protected void tU(com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar) {
        if (!eJ() || tUVar == null) {
            return;
        }
        tUVar.Ry(QM(), true);
    }

    public void Ry(com.bytedance.sdk.openadsdk.LbE.ISU isu) {
        this.f10818ri = isu;
    }

    public void Ry(long j10, long j11) {
        this.AC = j10;
        tU(j10, j11);
    }

    public void Ry(int i10, String str) {
        this.yN = i10;
        this.fzd = str;
    }

    public void Ry(long j10) {
        this.jOT = j10;
    }

    public void Ry(boolean z10) {
        this.Ry = z10;
    }

    public void Ry(int i10, int i11) {
        if (this.KN != null) {
            kj.Ry ry = new kj.Ry();
            ry.tU(jOT());
            ry.zJ(vv());
            ry.Ry(ISU());
            ry.Ry(i10);
            ry.tU(i11);
            com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.LbE(this.KN.yN(), ry);
        }
    }

    public void Ry(c.b bVar) {
        c cVar = this.KN;
        if (cVar != null) {
            cVar.Ry(bVar);
        }
    }

    public void Ry(String str, boolean z10) {
        if (this.KN != null) {
            long ISU = ISU();
            if (this.jC.Pcd()) {
                ISU = this.FtF.zJ();
            }
            long j10 = ISU;
            JSONObject Ry = xD.Ry(this.jC, this.KN.KN(), this.KN.AC());
            try {
                Ry.put("auto_click", z10);
            } catch (Exception unused) {
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.jC, this.BOt, str, j10, FtF(), Ry, this.f10818ri);
            vv();
            FtF();
        }
        kV();
    }

    public boolean Ry(long j10, boolean z10, Map<String, Object> map, com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar) {
        boolean z11 = false;
        if (kp()) {
            if (com.bytedance.sdk.openadsdk.core.model.FtF.LbE(this.FtF.tU) || com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(this.FtF.tU)) {
                return true;
            }
            if (!z10 || !pIU()) {
                Ry(tUVar);
            }
            try {
                z11 = Ry(j10, this.FtF.HVo);
            } catch (Exception e10) {
                Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e10);
            }
            if (z11 && !z10) {
                this.FtF.f10822bi.Ry(map);
            }
            return z11;
        }
        return false;
    }

    public void Ry(com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar) {
        if (this.FtF.BOt.get()) {
            return;
        }
        Ry ry = this.FtF;
        if (!ry.nvZ || pIU.zJ(ry.tU)) {
            return;
        }
        if ((!com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.FtF.tU) && com.bytedance.sdk.openadsdk.core.FtF.LbE().yN(String.valueOf(this.FtF.KN)) == 1 && this.FtF.utO.LbE()) || com.bytedance.sdk.openadsdk.core.model.FtF.LbE(this.FtF.tU) || com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(this.FtF.tU) || this.QlQ || !tUVar.KN()) {
            return;
        }
        this.FtF.YrO.removeMessages(300);
        Message obtain = Message.obtain();
        obtain.what = 300;
        this.FtF.YrO.sendMessageDelayed(obtain, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
    }

    private boolean Ry(long j10, boolean z10) {
        if (this.KN == null || this.jC.Jl() == null) {
            return false;
        }
        String Ry = CacheDirFactory.getICacheDir(this.jC.XJ()).Ry();
        File file = new File(Ry, this.jC.Jl().y());
        if (file.exists() && file.length() > 0) {
            this.tU = true;
        }
        com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry2 = com.bytedance.sdk.openadsdk.core.model.vv.Ry(Ry, this.jC);
        Ry2.tU(this.jC.FKK());
        Ry2.Ry(this.QM.getWidth());
        Ry2.tU(this.QM.getHeight());
        Ry2.zJ(this.jC.Cn());
        Ry2.Ry(j10);
        Ry2.Ry(z10);
        if (this.FtF.tU.tU() && !this.FtF.utO.jC() && com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.jC)) {
            Ry2.LbE = 1;
        }
        return this.KN.Ry(Ry2);
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar) {
        try {
            this.QlQ = false;
            if (KN()) {
                MSB();
                tU(tUVar);
            } else if (LbE()) {
                fzd();
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th2.getMessage());
        }
    }

    public void Ry(boolean z10, com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar, boolean z11) {
        if (!z11 || z10 || this.QlQ) {
            return;
        }
        if (LbE()) {
            fzd();
            Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: continue play");
            return;
        }
        MSB();
        tU(tUVar);
        Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: recreate video player & exec play");
    }

    public void Ry(Ry.InterfaceC0251Ry interfaceC0251Ry) {
        this.vv = interfaceC0251Ry;
    }
}
