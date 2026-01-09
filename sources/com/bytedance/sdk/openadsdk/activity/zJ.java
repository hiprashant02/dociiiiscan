package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.activity.tU;
import com.bytedance.sdk.openadsdk.component.reward.Ry.jOT;
import com.bytedance.sdk.openadsdk.component.reward.tU.ISU;
import com.bytedance.sdk.openadsdk.component.reward.view.jC;
import com.bytedance.sdk.openadsdk.core.model.FtF;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.ri;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.core.widget.tU;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.Objects;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ extends KN implements qv.Ry, com.bytedance.sdk.openadsdk.core.yN.LbE.tU {
    private static String ISU;
    private static String KN;
    private static String LbE;
    private static String QlQ;
    private static String yN;
    private String ACI;
    private boolean FtF;
    protected final qv Ry;
    private Bundle fzd;

    /* renamed from: kj  reason: collision with root package name */
    private int f10799kj;
    private tU.QlQ pjf;

    /* renamed from: ri  reason: collision with root package name */
    private boolean f10800ri;
    protected com.bytedance.sdk.openadsdk.component.reward.tU.tU tU;
    private String vv;
    protected com.bytedance.sdk.openadsdk.component.reward.Ry.Ry zJ;

    public zJ(tU tUVar, vv vvVar, int i10) {
        super(tUVar, vvVar, i10);
        this.Ry = new qv(Looper.getMainLooper(), this);
        this.f10799kj = 0;
        this.f10800ri = true;
        Ry(vvVar, this.fzd);
        try {
            pjf();
        } catch (Throwable th2) {
            AC.Ry("TTAD.EndCardScene", "onCreate: ", th2);
            utO();
        }
    }

    private void ACI() {
        if (this.FtF) {
            return;
        }
        this.FtF = true;
        this.tU.Ry(this.AC);
        eJ();
    }

    private void eJ() {
        final View BOt = this.zJ.NpP.BOt();
        if (BOt != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.zJ.1
                /* JADX WARN: Removed duplicated region for block: B:31:0x00e3 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:32:0x00e4  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onClick(android.view.View r5) {
                    /*
                        Method dump skipped, instructions count: 282
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.zJ.AnonymousClass1.onClick(android.view.View):void");
                }
            };
            BOt.setOnClickListener(onClickListener);
            BOt.setTag(BOt.getId(), onClickListener);
        }
        this.zJ.xD.Ry(new com.bytedance.sdk.openadsdk.component.reward.top.tU() { // from class: com.bytedance.sdk.openadsdk.activity.zJ.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void LbE(View view) {
                View view2 = BOt;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void Ry(View view) {
                zJ zJVar = zJ.this;
                if (zJVar.Ry(pIU.zJ(zJVar.zJ.tU), false)) {
                    return;
                }
                if (pIU.QlQ(zJ.this.zJ.tU)) {
                    if (pIU.BOt(zJ.this.zJ.tU)) {
                        zJ.this.zJ.Gn.FtF();
                        return;
                    }
                    View view2 = BOt;
                    if (view2 != null) {
                        view2.performClick();
                    } else {
                        zJ.this.utO();
                    }
                } else if (pIU.jC(zJ.this.zJ.tU)) {
                    if (zJ.this.zJ.Gn.Ry()) {
                        zJ.this.zJ.Gn.Ry(5);
                    } else {
                        zJ.this.zJ.f10827qi.jC();
                    }
                } else if (!pIU.ACI(zJ.this.zJ.tU) && (!FtF.Ry(zJ.this.zJ.tU) || zJ.this.zJ.pjf.get())) {
                    zJ.this.utO();
                } else {
                    if (!pIU.jC(zJ.this.zJ.tU) && zJ.this.zJ.Gn.Ry()) {
                        zJ.this.zJ.Gn.Ry(4);
                    }
                    zJ.this.utO();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void tU(View view) {
                com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = zJ.this.tU;
                if (tUVar != null && tUVar.LbE() != null) {
                    zJ.this.tU.LbE().Ry(zJ.this.zJ.HVo);
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = zJ.this.zJ;
                ry.HVo = !ry.HVo;
                StringBuilder sb2 = new StringBuilder("will set is Mute ");
                sb2.append(zJ.this.zJ.HVo);
                sb2.append(" mLastVolume=");
                sb2.append(zJ.this.zJ.kV.Ry());
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = zJ.this.zJ;
                ry2.pIU.tU(ry2.HVo);
                if (pIU.vv(zJ.this.zJ.tU) && !zJ.this.zJ.BOt.get()) {
                    return;
                }
                if (pIU.ISU(zJ.this.zJ.tU)) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = zJ.this.zJ;
                    ry3.kV.Ry(ry3.HVo, true);
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry4 = zJ.this.zJ;
                ry4.f10827qi.LbE(ry4.HVo);
                vv vvVar = zJ.this.zJ.tU;
                if (vvVar != null && vvVar.Sp() != null && zJ.this.zJ.tU.Sp().Ry() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry5 = zJ.this.zJ;
                    if (ry5.pIU != null) {
                        if (ry5.HVo) {
                            ry5.tU.Sp().Ry().jC(zJ.this.zJ.pIU.ISU());
                        } else {
                            ry5.tU.Sp().Ry().QM(zJ.this.zJ.pIU.ISU());
                        }
                    }
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry6 = zJ.this.zJ;
                ry6.Gn.KN(ry6.HVo);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void zJ(View view) {
                zJ zJVar = zJ.this;
                zJVar.zJ.gM.Ry(zJVar.tU);
            }
        });
    }

    private JSONObject gM() {
        JSONObject jSONObject = new JSONObject();
        int ri2 = (int) this.zJ.pIU.ri();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("reward_name", this.zJ.tU.kp());
            jSONObject.put("reward_amount", this.zJ.tU.pIU());
            jSONObject.put("network", kj.zJ(this.zJ.cD));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int MC = this.zJ.tU.MC();
            String str = "unKnow";
            if (MC == 2) {
                str = xD.tU();
            } else if (MC == 1) {
                str = xD.zJ();
            }
            jSONObject.put("user_agent", str);
            jSONObject.put("extra", this.zJ.tU.mPR());
            jSONObject.put("media_extra", this.vv);
            jSONObject.put("video_duration", this.zJ.tU.Jl().h());
            jSONObject.put("play_start_ts", 0);
            jSONObject.put("play_end_ts", 0);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, ri2);
            jSONObject.put("user_id", this.ACI);
            jSONObject.put("trans_id", com.bytedance.sdk.openadsdk.utils.pIU.Ry().replace(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR, ""));
            return jSONObject;
        } catch (Throwable th2) {
            AC.Ry("TTAD.EndCardScene", "", th2);
            return null;
        }
    }

    private boolean pIU() {
        if (this.zJ.BOt.get() && this.zJ.ISU) {
            return false;
        }
        if (this.jC.tU()) {
            return this.zJ.BOt.get();
        }
        return true;
    }

    private void pjf() {
        this.zJ.MC.Ry(this.tU);
        this.tU.Ry(this, this.Ry);
        this.tU.jOT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void AC() {
        zJ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public final View BOt() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public void FtF() {
        super.FtF();
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.tU;
        if (tUVar != null) {
            tUVar.pIU();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public final void KN() {
        bi();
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

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public final void QlQ(Activity activity) {
        super.QlQ(activity);
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.tU;
        if (tUVar == null) {
            return;
        }
        tUVar.ri();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(int i10) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    protected boolean a_() {
        return this.zJ.LbE;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public String b_() {
        return this.zJ.QlQ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void c_() {
        iy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void fzd() {
        boolean z10;
        boolean z11 = true;
        boolean z12 = false;
        if ((1.0f - (this.zJ.Gn.tU() / this.zJ.tU.ib())) * 100.0f >= com.bytedance.sdk.openadsdk.core.FtF.LbE().VgX(String.valueOf(this.zJ.KN)).KN) {
            z10 = true;
        } else {
            z10 = false;
        }
        int Ry = com.bytedance.sdk.openadsdk.core.FtF.LbE().Ry(String.valueOf(this.zJ.KN));
        if (Ry == 0) {
            boolean QlQ2 = this.zJ.f10827qi.AC().QlQ();
            if (this.zJ.Gn.zJ()) {
                QlQ2 = true;
            }
            if (!z10 || !QlQ2) {
                z11 = false;
            }
            z12 = z11;
        } else if (Ry == 1) {
            z12 = z10;
        }
        if (z12) {
            zJ();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public final void jC() {
        if (qv() == null) {
            return;
        }
        this.zJ.uV.Ry(this.pjf.Ry.getBoolean("isSkip", false), this.pjf.Ry.getBoolean("force", false), this.pjf.Ry.getBoolean("isFromLandingPage", false), this.tU, this.pjf.tU);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public final void jOT() {
        if (this.zJ.fzd.getAndSet(true) && !pIU.ACI(this.zJ.tU)) {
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

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    protected String ri() {
        return this.zJ.Fyd;
    }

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
        if (pIU()) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.zJ;
            ry2.xD.Ry(ry2.tU.GzA());
        }
        this.zJ.NpP.kj();
        this.zJ.f10827qi.kp();
        this.zJ.Gn.yN();
        if (this.tU.tU()) {
            this.zJ.pIU.Ry(this.tU);
            this.zJ.pIU.Ry(false, this, this.f10799kj != 0);
        }
        this.f10799kj++;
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

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public void zJ(Activity activity) {
        super.zJ(activity);
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.tU;
        if (tUVar == null) {
            return;
        }
        tUVar.eJ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(String str, JSONObject jSONObject) {
    }

    public void QlQ() {
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.tU;
        if (tUVar == null) {
            return;
        }
        tUVar.VgX();
        this.zJ.uV.tU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public boolean Ry(long j10, boolean z10) {
        return false;
    }

    public void zJ() {
        if (qv().BOt().getBoolean("reward_verify", false) || qv().fzd()) {
            return;
        }
        qv().BOt().putBoolean("reward_verify", true);
        if (com.bytedance.sdk.openadsdk.core.FtF.LbE().pjf(String.valueOf(this.zJ.KN))) {
            Ry(true, this.zJ.tU.pIU(), this.zJ.tU.kp(), 0, "");
            return;
        }
        com.bytedance.sdk.openadsdk.core.FtF.zJ().Ry(gM(), new vv.tU() { // from class: com.bytedance.sdk.openadsdk.activity.zJ.3
            @Override // com.bytedance.sdk.openadsdk.core.vv.tU
            public void Ry(int i10, String str) {
                zJ.this.Ry(false, 0, "", i10, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.vv.tU
            public void Ry(ri.tU tUVar) {
                zJ.this.Ry(tUVar.tU, tUVar.zJ.Ry(), tUVar.zJ.tU(), 0, "");
            }
        });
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
    public final void Ry(Activity activity, Bundle bundle) {
        this.fzd = bundle;
        super.Ry(activity, bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public final View Ry() {
        return this.zJ.MC;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public void Ry(Activity activity, tU.QlQ qlQ) {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry;
        super.Ry(activity, qlQ);
        this.pjf = qlQ;
        Intent intent = activity.getIntent();
        this.vv = intent.getStringExtra("media_extra");
        this.ACI = intent.getStringExtra("user_id");
        try {
            if (ISU == null) {
                ISU = com.bytedance.sdk.component.utils.vv.Ry(this.zJ.cD, "tt_reward_msg");
                LbE = com.bytedance.sdk.component.utils.vv.Ry(this.zJ.cD, "tt_msgPlayable");
                KN = com.bytedance.sdk.component.utils.vv.Ry(this.zJ.cD, "tt_negtiveBtnBtnText");
                yN = com.bytedance.sdk.component.utils.vv.Ry(this.zJ.cD, "tt_postiveBtnText");
                QlQ = com.bytedance.sdk.component.utils.vv.Ry(this.zJ.cD, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th2) {
            AC.Ry("TTAD.EndCardScene", th2.getMessage());
        }
        if (qlQ != null && (ry = qlQ.zJ) != null) {
            this.zJ.yN.set(ry.yN.get());
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.zJ;
            ry2.ZRY = ry.ZRY;
            ry2.fzd.set(ry.fzd.get());
            this.zJ.pIU.Ry(ry.pIU.Ry());
        }
        ACI();
        jC();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public void tU(boolean z10) {
        jOT jot;
        long j10 = this.f10800ri ? this.zJ.ZRY : 0L;
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
        if (ry != null && (jot = ry.f10822bi) != null) {
            jot.tU(z10);
            this.zJ.f10822bi.zJ(z10);
            if (z10 && j10 > 0) {
                this.zJ.ZRY = j10;
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.zJ;
        if (ry2 != null) {
            com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = ry2.sI;
            if (tUVar instanceof com.bytedance.sdk.openadsdk.component.reward.tU.KN) {
                ((com.bytedance.sdk.openadsdk.component.reward.tU.KN) tUVar).tU(z10);
            }
        }
        if (z10) {
            this.f10800ri = false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public final void QM() {
    }

    private void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, Bundle bundle) {
        Activity Gn = Gn();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = new com.bytedance.sdk.openadsdk.component.reward.Ry.Ry(Gn, this.Ry, vvVar, this, 2);
        this.zJ = ry;
        ry.XXD = qv().Ry();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.zJ;
        ry2.Cn = this;
        ry2.kV = qv().ACI();
        com.bytedance.sdk.openadsdk.component.reward.Ry.tU.Ry(this.zJ, Gn.getIntent(), bundle);
        com.bytedance.sdk.openadsdk.component.reward.tU.tU Ry = ISU.Ry(this.zJ);
        this.tU = Ry;
        this.zJ.sI = Ry;
        Objects.toString(this.tU);
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public final void Ry(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.tU;
        if (tUVar == null) {
            return;
        }
        tUVar.Ry(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(boolean z10) {
        if (z10) {
            zJ();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public void Ry(KN kn2, KN kn3, tU.QlQ qlQ) {
        super.Ry(kn2, kn3, qlQ);
        if (kn2 != null || kn3 == this) {
            return;
        }
        if (pIU.ISU(this.zJ.tU) || com.bytedance.sdk.openadsdk.ri.Ry.Ry("ivrv_new_arch_endcard_view_add_at_first", 0) == 1) {
            qv().Ry(Ry());
        }
        ACI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ry(final boolean z10, boolean z11) {
        if (!this.zJ.LbE || qv().BOt().getBoolean("reward_verify", false) || qv().fzd()) {
            return false;
        }
        if (z11 || !qv().BOt().getBoolean("user_has_give_up_reward", false)) {
            if (!com.bytedance.sdk.openadsdk.core.FtF.LbE().jC(String.valueOf(this.zJ.KN))) {
                if (!z11) {
                    return false;
                }
                if (z10) {
                    utO();
                    return true;
                }
            }
            this.zJ.f10828ri.set(true);
            if (z10) {
                this.zJ.Gn.fzd();
            }
            final com.bytedance.sdk.openadsdk.core.widget.tU tUVar = new com.bytedance.sdk.openadsdk.core.widget.tU(this.zJ.f10823cm);
            this.tU.yN = tUVar;
            if (z10) {
                tUVar.Ry(LbE).tU(QlQ).zJ(KN);
            } else {
                tUVar.Ry(ISU).tU(yN).zJ(KN);
            }
            this.tU.yN.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.zJ.4
                @Override // com.bytedance.sdk.openadsdk.core.widget.tU.Ry
                public void Ry() {
                    if (z10) {
                        zJ.this.zJ.Gn.QlQ(1000);
                    }
                    tUVar.dismiss();
                    zJ.this.zJ.f10828ri.set(false);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.tU.Ry
                public void tU() {
                    tUVar.dismiss();
                    zJ.this.qv().BOt().putBoolean("user_has_give_up_reward", true);
                    zJ.this.zJ.f10828ri.set(false);
                    zJ.this.zJ.Gn.KN(Integer.MAX_VALUE);
                    if (z10) {
                        if (pIU.jC(zJ.this.zJ.tU)) {
                            if (zJ.this.zJ.Gn.Ry()) {
                                zJ.this.zJ.Gn.Ry(5);
                                return;
                            } else {
                                zJ.this.zJ.f10827qi.jC();
                                return;
                            }
                        }
                        zJ.this.zJ.f10822bi.KN();
                        if (zJ.this.zJ.Gn.Ry()) {
                            zJ.this.zJ.Gn.Ry(4);
                        }
                        zJ.this.utO();
                    }
                }
            }).show();
            return true;
        }
        return false;
    }
}
