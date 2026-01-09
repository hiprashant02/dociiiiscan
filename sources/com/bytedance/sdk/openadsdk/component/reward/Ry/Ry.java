package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.utils.ISU;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class Ry {
    public com.bytedance.sdk.openadsdk.activity.KN Cn;
    public boolean FGr;
    public boolean FKK;
    public int FQj;
    public String Fyd;
    public final jC Gn;
    public boolean HVo;
    public final boolean ISU;
    public final boolean Jl;
    public final int KN;
    public final boolean LbE;
    public final com.bytedance.sdk.openadsdk.component.reward.view.ISU MC;
    public final kj MSB;
    public final com.bytedance.sdk.openadsdk.component.reward.view.BOt NpP;
    public boolean OgT;
    public final String QlQ;
    public final int Ry;
    private long SaP;
    public boolean Un;
    public final AC VgX;
    public boolean WI;
    public boolean XXD;
    public final qv YrO;
    public com.bytedance.sdk.openadsdk.component.reward.top.zJ akK;

    /* renamed from: bi  reason: collision with root package name */
    public final jOT f10822bi;
    public final Context cD;

    /* renamed from: cm  reason: collision with root package name */
    public final Activity f10823cm;
    public int fEc;
    public final zJ gM;
    public final KN iy;
    public com.bytedance.sdk.openadsdk.utils.AC jM;
    public com.bytedance.sdk.openadsdk.AC.jC kV;

    /* renamed from: ka  reason: collision with root package name */
    public com.bytedance.sdk.openadsdk.common.yN f10824ka;
    public final FtF pIU;
    public float pNK;
    public boolean qH;

    /* renamed from: qi  reason: collision with root package name */
    public final ACI f10827qi;
    public final LbE qv;

    /* renamed from: rn  reason: collision with root package name */
    public int f10829rn;
    public com.bytedance.sdk.openadsdk.component.reward.tU.tU sI;
    public final com.bytedance.sdk.openadsdk.core.model.vv tU;
    public final QlQ uV;
    public final com.bytedance.sdk.openadsdk.component.reward.view.jC utO;
    private long wJ;

    /* renamed from: wb  reason: collision with root package name */
    public final com.bytedance.sdk.openadsdk.core.yN.LbE.tU f10830wb;
    public final fzd xD;
    public final boolean zJ;
    public int jC = 0;
    public int QM = 0;
    public final AtomicBoolean BOt = new AtomicBoolean(false);
    public final AtomicBoolean jOT = new AtomicBoolean(false);
    public final AtomicBoolean AC = new AtomicBoolean(false);
    public final AtomicBoolean yN = new AtomicBoolean(false);
    public final AtomicBoolean fzd = new AtomicBoolean(false);

    /* renamed from: kj  reason: collision with root package name */
    public final AtomicBoolean f10825kj = new AtomicBoolean(false);
    public final AtomicBoolean pjf = new AtomicBoolean(false);
    public final AtomicBoolean FtF = new AtomicBoolean(false);
    public final AtomicBoolean ACI = new AtomicBoolean(false);
    public final AtomicBoolean vv = new AtomicBoolean(false);

    /* renamed from: ri  reason: collision with root package name */
    public final AtomicBoolean f10828ri = new AtomicBoolean(false);
    public final AtomicBoolean eJ = new AtomicBoolean(false);

    /* renamed from: kp  reason: collision with root package name */
    public final AtomicBoolean f10826kp = new AtomicBoolean(false);
    public boolean nvZ = false;
    public int FBi = 1;
    public long ZRY = 0;

    public Ry(Activity activity, qv qvVar, com.bytedance.sdk.openadsdk.core.model.vv vvVar, com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar, int i10) {
        boolean z10;
        boolean z11;
        String str;
        AC ac2;
        com.bytedance.sdk.openadsdk.component.reward.view.BOt qm2;
        this.f10823cm = activity;
        this.f10830wb = tUVar;
        Context Ry = com.bytedance.sdk.openadsdk.core.FtF.Ry();
        this.cD = Ry;
        this.tU = vvVar;
        this.Ry = i10;
        if (i10 != 0 && i10 != 2) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.Jl = z10;
        if (i10 != 0 && i10 != 1) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.FKK = z11;
        this.YrO = qvVar;
        boolean z12 = vvVar.MSB().getDurationSlotType() == 7;
        this.LbE = z12;
        if (z12) {
            str = "rewarded_video";
        } else {
            str = "fullscreen_interstitial_ad";
        }
        this.QlQ = str;
        this.OgT = vvVar.tU();
        this.ISU = com.bytedance.sdk.openadsdk.core.model.FtF.BOt(vvVar);
        int UMT = vvVar.UMT();
        this.KN = UMT;
        this.HVo = com.bytedance.sdk.openadsdk.core.FtF.LbE().FtF(String.valueOf(UMT));
        this.zJ = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().fzd(String.valueOf(UMT));
        if (i10 == 2) {
            ac2 = new yN(this);
        } else {
            ac2 = new AC(this);
        }
        this.VgX = ac2;
        if (i10 == 2) {
            qm2 = new com.bytedance.sdk.openadsdk.component.reward.view.jOT(this);
        } else if (vvVar.tU()) {
            qm2 = new com.bytedance.sdk.openadsdk.component.reward.view.BOt(this);
        } else {
            qm2 = new com.bytedance.sdk.openadsdk.component.reward.view.QM(this);
        }
        this.NpP = qm2;
        this.MC = new com.bytedance.sdk.openadsdk.component.reward.view.ISU(this);
        this.pIU = new FtF(this);
        this.qv = new LbE(this);
        this.Gn = new jC(this, vvVar);
        this.utO = new com.bytedance.sdk.openadsdk.component.reward.view.jC(this);
        this.f10827qi = new ACI(this);
        this.MSB = new kj(this);
        this.xD = new fzd(this);
        this.uV = new QlQ(this);
        this.f10822bi = new jOT(this);
        this.iy = new KN(this);
        this.gM = new zJ(this);
        this.kV = new com.bytedance.sdk.openadsdk.AC.jC(Ry);
        this.jM = com.bytedance.sdk.openadsdk.utils.ISU.Ry(activity, new ISU.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.Ry.1
            @Override // com.bytedance.sdk.openadsdk.utils.ISU.Ry
            public View Ry() {
                com.bytedance.sdk.openadsdk.component.reward.view.BOt bOt = Ry.this.NpP;
                if (bOt != null) {
                    return bOt.BOt();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.ISU.Ry
            public void tU() {
                fzd fzdVar = Ry.this.xD;
                if (fzdVar != null) {
                    fzdVar.KN();
                }
            }
        });
    }

    public void Ry(boolean z10) {
        this.WI = z10;
        this.xD.LbE(z10);
    }

    public void tU() {
        if (this.wJ <= 0) {
            this.wJ = SystemClock.elapsedRealtime();
        }
        this.SaP += SystemClock.elapsedRealtime() - this.wJ;
    }

    public long zJ() {
        return this.SaP + (SystemClock.elapsedRealtime() - this.wJ);
    }

    public void Ry() {
        this.wJ = SystemClock.elapsedRealtime();
    }
}
