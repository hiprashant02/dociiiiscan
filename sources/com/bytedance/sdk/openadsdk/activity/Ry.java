package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import c4.c;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.LbE.tU;
import com.bytedance.sdk.openadsdk.activity.tU;
import com.bytedance.sdk.openadsdk.component.reward.Ry.FtF;
import com.bytedance.sdk.openadsdk.component.reward.Ry.QlQ;
import com.bytedance.sdk.openadsdk.component.reward.Ry.jOT;
import com.bytedance.sdk.openadsdk.component.reward.tU.ISU;
import com.bytedance.sdk.openadsdk.component.reward.view.jC;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.yN.LbE.Ry;
import com.bytedance.sdk.openadsdk.utils.eJ;
import com.bytedance.sdk.openadsdk.utils.yN;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import z3.b;
/* loaded from: classes.dex */
public abstract class Ry extends KN implements qv.Ry, QlQ.Ry, com.bytedance.sdk.openadsdk.core.yN.LbE.tU {
    private Bundle ISU;
    private int KN;
    protected int LbE;
    private final AtomicBoolean QlQ;
    protected final qv Ry;
    private boolean fzd;

    /* renamed from: kj  reason: collision with root package name */
    private boolean f10765kj;
    protected com.bytedance.sdk.openadsdk.component.reward.tU.tU tU;
    private int yN;
    protected com.bytedance.sdk.openadsdk.component.reward.Ry.Ry zJ;

    public Ry(tU tUVar, vv vvVar, int i10) {
        super(tUVar, vvVar, i10);
        this.Ry = new qv(Looper.getMainLooper(), this);
        this.QlQ = new AtomicBoolean(false);
        this.KN = 1;
        this.yN = 0;
        this.fzd = false;
    }

    private void MSB() {
        if (!this.jC.tU()) {
            if (pIU.ACI(this.zJ.tU)) {
                Ry(false, tU.C0219tU.zJ);
                return;
            }
            com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.tU;
            if (tUVar != null) {
                tUVar.Ry(this.zJ.NpP.KN());
                this.tU.utO();
            }
        }
    }

    private void gM() {
        this.tU.Ry(this.AC);
        this.LbE = (int) this.zJ.pIU.bi();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
        if (ry.XXD) {
            Ry(ry.f10822bi.QlQ());
            Ry(this.zJ.f10822bi.LbE());
        }
        zJ();
        MSB();
        if (this.zJ.tU.Sp() != null && this.zJ.tU.Sp().Ry() != null) {
            this.zJ.tU.Sp().Ry().Ry(0L);
        }
    }

    private boolean kV() {
        if (this.zJ.BOt.get() && this.zJ.ISU) {
            return false;
        }
        if (this.jC.tU()) {
            return this.zJ.BOt.get();
        }
        return true;
    }

    private void pIU() {
        this.zJ.MC.Ry(this.tU);
        this.tU.Ry(this, this.Ry);
        this.tU.jOT();
    }

    private void qi() {
        if (!this.jC.tU() || this.fzd) {
            return;
        }
        this.fzd = true;
        Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.Ry.2
            @Override // java.lang.Runnable
            public void run() {
                Ry ry = Ry.this;
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = ry.zJ;
                com.bytedance.sdk.openadsdk.component.reward.Ry.KN kn2 = ry2.iy;
                float[] Ry = ry2.VgX.Ry(ry.KN);
                Ry ry3 = Ry.this;
                kn2.Ry(Ry, ry3, ry3.tU);
            }
        });
    }

    public void ACI() {
        com.bytedance.sdk.openadsdk.core.yN.Ry.tU Ry = vv.Ry(CacheDirFactory.getICacheDir(this.jC.XJ()).Ry(), this.jC);
        Ry.Ry("material_meta", this.jC);
        Ry.Ry("ad_slot", this.jC.MSB());
        com.bytedance.sdk.openadsdk.core.yN.QlQ.Ry.Ry(Ry, new b() { // from class: com.bytedance.sdk.openadsdk.activity.Ry.3
            @Override // z3.a.InterfaceC0763a
            public void Ry(c cVar, int i10) {
            }

            @Override // z3.a.InterfaceC0763a
            public void Ry(c cVar, int i10, String str) {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public final View BOt() {
        return this.zJ.pIU.gM();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public void FtF() {
        super.FtF();
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.tU;
        if (tUVar != null) {
            tUVar.pIU();
        }
    }

    protected abstract void ISU();

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public final void KN() {
        if (!this.QlQ.compareAndSet(false, true)) {
            return;
        }
        eJ.Ry("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
        ISU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public final void LbE() {
        iy();
        this.zJ.tU.pz();
        this.zJ.tU.Ry(true);
        if (vv.QlQ(this.zJ.tU)) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
            vv vvVar = ry.tU;
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, ry.QlQ, vvVar.rEZ());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public final void QM() {
        this.zJ.pIU.iy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void QlQ() {
        Message message = new Message();
        message.what = 400;
        if (this.jC.LqB()) {
            Ry(10000);
        }
        this.Ry.sendMessageDelayed(message, 2000L);
    }

    public void Ry(int i10) {
    }

    public abstract void Ry(Bundle bundle);

    public void eJ() {
        qv().Ry(this, tU(tU.C0219tU.tU));
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public final void jC() {
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.tU;
        if (tUVar == null) {
            return;
        }
        tUVar.yN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public final void jOT() {
        if (this.zJ.fzd.getAndSet(true) && !pIU.zJ(this.zJ.tU)) {
            return;
        }
        this.zJ.f10822bi.Ry();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public void kj() {
        super.kj();
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.tU;
        if (tUVar == null) {
            return;
        }
        tUVar.kp();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public com.bytedance.sdk.openadsdk.component.reward.Ry.Ry kp() {
        return this.zJ;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.QlQ.Ry
    public void pjf() {
        zJ QlQ;
        tU qv = qv();
        if (qv != null && (QlQ = qv.QlQ()) != null) {
            QlQ.QlQ();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    protected String ri() {
        return this.zJ.Fyd;
    }

    protected abstract void tU();

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public final void tU(Activity activity) {
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar;
        super.tU(activity);
        if (this.zJ == null || (tUVar = this.tU) == null) {
            return;
        }
        tUVar.FtF();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
        ry.nvZ = true;
        ry.VgX.tU(this.Ry);
        if (kV()) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.zJ;
            ry2.xD.Ry(ry2.tU.GzA());
        }
        this.zJ.NpP.kj();
        this.zJ.f10827qi.kp();
        this.zJ.Gn.yN();
        if (this.tU.tU()) {
            this.zJ.pIU.Ry(this.tU);
            this.zJ.pIU.Ry(false, this, this.yN != 0);
        }
        this.yN++;
        qi();
        jC jCVar = this.zJ.utO;
        if (jCVar != null) {
            jCVar.ISU();
        }
        this.zJ.VgX.Ry(this.Ry);
        this.tU.vv();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public boolean vv() {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
        if (ry != null && ry.pIU.qv()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void yN() {
        this.Ry.removeMessages(400);
    }

    protected abstract void zJ();

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public void zJ(Activity activity) {
        super.zJ(activity);
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.tU;
        if (tUVar == null) {
            return;
        }
        tUVar.eJ();
    }

    public void Ry(boolean z10) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public final void Ry(Activity activity, Bundle bundle) {
        this.ISU = bundle;
        super.Ry(activity, bundle);
        Ry(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public final void LbE(Activity activity) {
        super.LbE(activity);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
        if (ry == null) {
            return;
        }
        ry.f10827qi.qi();
        com.bytedance.sdk.openadsdk.utils.zJ.Ry(activity, this.zJ.tU);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public final void QlQ(Activity activity) {
        super.QlQ(activity);
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.tU;
        if (tUVar == null) {
            return;
        }
        tUVar.ri();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public final View Ry() {
        return this.zJ.MC;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public void Ry(Activity activity, tU.QlQ qlQ) {
        super.Ry(activity, qlQ);
        this.KN = this.jC.il();
        Ry(this.jC, this.ISU);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
        if (ry.XXD && this.QM > 0) {
            ry.HVo = qlQ.LbE;
        }
        try {
            pIU();
            gM();
        } catch (Throwable th2) {
            AC.Ry("TTAD.AdScene", "onCreate: ", th2);
            com.bytedance.sdk.openadsdk.fzd.zJ.tU();
            utO();
        }
    }

    private void Ry(vv vvVar, Bundle bundle) {
        Activity Gn = Gn();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = new com.bytedance.sdk.openadsdk.component.reward.Ry.Ry(Gn, this.Ry, vvVar, this, 1);
        this.zJ = ry;
        ry.XXD = qv().Ry();
        this.zJ.akK = qv().jC();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.zJ;
        ry2.Cn = this;
        ry2.kV = qv().ACI();
        Intent intent = Gn.getIntent();
        com.bytedance.sdk.openadsdk.component.reward.Ry.tU.Ry(this.zJ, intent, bundle);
        if (intent != null) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.tU.Ry(intent, this.zJ);
            vvVar.Ry(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.zJ.WI) {
            tU();
        }
        com.bytedance.sdk.openadsdk.component.reward.tU.tU Ry = ISU.Ry(this.zJ);
        this.tU = Ry;
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = this.zJ;
        ry3.sI = Ry;
        ry3.uV.Ry(this);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry4 = this.zJ;
        if (ry4.XXD) {
            ry4.pIU.Ry(new Ry.InterfaceC0251Ry() { // from class: com.bytedance.sdk.openadsdk.activity.Ry.1
                @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.InterfaceC0251Ry
                public void Ry(int i10) {
                    tU qv = Ry.this.qv();
                    if (qv == null) {
                        return;
                    }
                    qv.Ry(i10);
                }
            });
            qv().jC().setShowSound(vv.QlQ(vvVar));
        }
        yN.Ry(this.zJ);
        Objects.toString(this.tU);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public tU.QlQ tU(int i10) {
        tU.QlQ qlQ = new tU.QlQ(i10, this.zJ);
        qlQ.LbE = this.zJ.HVo;
        return qlQ;
    }

    public void AC() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void fzd() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public void tU(boolean z10) {
        jOT jot;
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
        if (ry != null && (jot = ry.f10822bi) != null) {
            jot.tU(z10);
            this.zJ.f10822bi.zJ(z10);
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.zJ;
        if (ry2 != null) {
            com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = ry2.sI;
            if (tUVar instanceof com.bytedance.sdk.openadsdk.component.reward.tU.KN) {
                ((com.bytedance.sdk.openadsdk.component.reward.tU.KN) tUVar).tU(z10);
            }
        }
    }

    private void Ry(com.bytedance.sdk.openadsdk.core.tU.tU tUVar) {
        if (tUVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("ad_show_order", Integer.valueOf(this.QM + 1));
            tUVar.Ry(hashMap);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public void Ry(Activity activity) {
        super.Ry(activity);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
        if (ry == null) {
            return;
        }
        ry.VgX.Ry();
    }

    public final void Ry(boolean z10, int i10) {
        Ry(z10, false, i10);
    }

    public final void Ry(boolean z10, boolean z11, int i10) {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
        ry.uV.Ry(z10, z11, false, ry.sI, i10);
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public final void Ry(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.tU;
        if (tUVar == null) {
            return;
        }
        tUVar.Ry(message);
    }

    public void Ry(String str, JSONObject jSONObject) {
        if (str == null || !"skipToNextAd".equals(str) || qv() == null) {
            return;
        }
        qv().tU(this, tU(7));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.QlQ.Ry
    public void Ry(boolean z10, boolean z11, boolean z12, com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar, int i10) {
        Ry(z10, z11, z12, i10);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public void Ry(KN kn2, KN kn3, tU.QlQ qlQ) {
        super.Ry(kn2, kn3, qlQ);
        if (kn2 == this && (kn3 instanceof zJ)) {
            int i10 = qlQ.tU;
            if (i10 == 3) {
                FtF ftF = this.zJ.pIU;
                ftF.Ry(!ftF.VgX(), 2);
            } else if (i10 == 6) {
                FtF ftF2 = this.zJ.pIU;
                ftF2.Ry(!ftF2.VgX(), !this.zJ.pIU.VgX());
            } else if (i10 == 5 && !vv.QlQ(this.zJ.tU) && qlQ.QlQ) {
                this.zJ.pIU.Ry("skip", true);
            }
            this.zJ.xD.Ry(false);
            this.zJ.xD.LbE(false);
        }
        if (kn3.QM != 0 || this.QM == 0) {
            return;
        }
        this.jC.QM("0");
        Map<String, Object> Cps = this.jC.Cps();
        if (Cps != null) {
            Cps.put("price", "0");
        }
    }

    public void Ry(float f10) {
        tU qv = qv();
        if (qv == null) {
            return;
        }
        qv.Ry(f10);
        if (this.f10765kj || f10 < this.jC.XQ() / 100.0f) {
            return;
        }
        this.f10765kj = true;
        KN QM = qv.QM();
        if (QM instanceof Ry) {
            ((Ry) QM).ACI();
        }
    }
}
