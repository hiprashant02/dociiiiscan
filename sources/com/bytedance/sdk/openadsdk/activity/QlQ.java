package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.LbE.ISU;
import com.bytedance.sdk.openadsdk.activity.tU;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.view.jC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.ri;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.core.widget.tU;
import com.bytedance.sdk.openadsdk.utils.pIU;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.bytedance.sdk.openadsdk.utils.yN;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import y3.c;
/* loaded from: classes.dex */
public class QlQ extends Ry {
    private static String FtF;
    private static String fzd;

    /* renamed from: kj  reason: collision with root package name */
    private static String f10763kj;
    private static String pjf;
    private static String yN;
    private String ACI;
    int ISU;
    protected int KN;
    protected int QlQ;

    /* renamed from: ri  reason: collision with root package name */
    private int f10764ri;
    private String vv;

    public QlQ(tU tUVar, vv vvVar, int i10) {
        super(tUVar, vvVar, i10);
        this.f10764ri = -1;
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
            jSONObject.put("play_start_ts", this.KN);
            jSONObject.put("play_end_ts", this.QlQ);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, ri2);
            jSONObject.put("user_id", this.ACI);
            jSONObject.put("trans_id", pIU.Ry().replace(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR, ""));
            return jSONObject;
        } catch (Throwable th2) {
            AC.Ry("TTAD.RewardAdScene", "", th2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0076, code lost:
        if (r3.zJ.pjf.get() == false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void kV() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.LbE.QlQ.tU.kj$Ry r0 = new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.kj$Ry
            r0.<init>()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r3.zJ
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            long r1 = r1.ISU()
            r0.Ry(r1)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r3.zJ
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            long r1 = r1.vv()
            r0.zJ(r1)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r3.zJ
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            long r1 = r1.jOT()
            r0.tU(r1)
            r1 = 3
            r0.zJ(r1)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r3.zJ
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            int r1 = r1.ACI()
            r0.LbE(r1)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r3.zJ
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            b4.a r1 = r1.zJ()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r2 = r3.zJ
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r2 = r2.pIU
            com.bytedance.sdk.openadsdk.LbE.ISU r2 = r2.Ry()
            com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(r1, r0, r2)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.zJ
            int r0 = r0.KN
            com.bytedance.sdk.openadsdk.core.pIU.zJ(r0)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.zJ
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r0 = r0.pIU
            java.lang.String r1 = "skip"
            r2 = 0
            r0.Ry(r1, r2)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.zJ
            boolean r0 = r0.zJ
            if (r0 == 0) goto L78
            r0 = 1
            r1 = 4
            r3.Ry(r0, r1)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.zJ
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r0.tU
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.FtF.Ry(r0)
            if (r0 == 0) goto L7b
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.zJ
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.pjf
            boolean r0 = r0.get()
            if (r0 != 0) goto L7b
        L78:
            r3.utO()
        L7b:
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.zJ
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r0.tU
            com.bytedance.sdk.openadsdk.core.AC.Ry r0 = r0.Sp()
            if (r0 == 0) goto L97
            com.bytedance.sdk.openadsdk.core.AC.LbE r0 = r0.Ry()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r3.zJ
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            long r1 = r1.ISU()
            r0.KN(r1)
            r0.QlQ(r1)
        L97:
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.zJ
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r0.tU
            r1 = 5
            com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.QlQ.kV():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void AC() {
        pIU();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry
    protected void ISU() {
        bi();
        if (this.jC.tU()) {
            this.zJ.utO.BOt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    protected boolean a_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public String b_() {
        return "rewarded_video";
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void c_() {
        iy();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x008b, code lost:
        if (r1 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x003c, code lost:
        if (((1.0d - (r8.ISU / r8.zJ.pIU.bi())) * 100.0d) >= r0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003e, code lost:
        r2 = true;
     */
    @Override // com.bytedance.sdk.openadsdk.activity.Ry, com.bytedance.sdk.openadsdk.activity.KN, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void fzd() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r8.jC
            boolean r0 = r0.LqB()
            if (r0 != 0) goto L9
            return
        L9:
            com.bytedance.sdk.openadsdk.core.settings.KN r0 = com.bytedance.sdk.openadsdk.core.FtF.LbE()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r8.zJ
            int r1 = r1.KN
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.bytedance.sdk.openadsdk.core.settings.tU r0 = r0.VgX(r1)
            int r0 = r0.KN
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r8.zJ
            com.bytedance.sdk.openadsdk.core.model.vv r1 = r1.tU
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.pIU.vv(r1)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L40
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r8.zJ
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            double r4 = r1.bi()
            int r1 = r8.ISU
            double r6 = (double) r1
            double r6 = r6 / r4
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r6
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r6
            double r0 = (double) r0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L91
        L3e:
            r2 = r3
            goto L91
        L40:
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r8.zJ
            com.bytedance.sdk.openadsdk.core.model.vv r1 = r1.tU
            int r1 = r1.ib()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r4 = r8.zJ
            com.bytedance.sdk.openadsdk.component.reward.Ry.jC r4 = r4.Gn
            float r4 = r4.tU()
            float r1 = (float) r1
            float r4 = r4 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 - r4
            r4 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r4
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L5f
            r0 = r3
            goto L60
        L5f:
            r0 = r2
        L60:
            com.bytedance.sdk.openadsdk.core.settings.KN r1 = com.bytedance.sdk.openadsdk.core.FtF.LbE()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r4 = r8.zJ
            int r4 = r4.KN
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r1 = r1.Ry(r4)
            if (r1 != 0) goto L8e
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r8.zJ
            com.bytedance.sdk.openadsdk.component.reward.Ry.ACI r1 = r1.f10827qi
            com.bytedance.sdk.openadsdk.core.iy r1 = r1.AC()
            boolean r1 = r1.QlQ()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r4 = r8.zJ
            com.bytedance.sdk.openadsdk.component.reward.Ry.jC r4 = r4.Gn
            boolean r4 = r4.zJ()
            if (r4 == 0) goto L89
            r1 = r3
        L89:
            if (r0 == 0) goto L91
            if (r1 == 0) goto L91
            goto L3e
        L8e:
            if (r1 != r3) goto L91
            r2 = r0
        L91:
            if (r2 == 0) goto L96
            r8.pIU()
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.QlQ.fzd():void");
    }

    public void pIU() {
        if (!qv().BOt().getBoolean("reward_verify", false) && !qv().fzd()) {
            qv().BOt().putBoolean("reward_verify", true);
            if (FtF.LbE().pjf(String.valueOf(this.zJ.KN))) {
                Ry(true, this.zJ.tU.pIU(), this.zJ.tU.kp(), 0, "");
                return;
            }
            FtF.zJ().Ry(gM(), new vv.tU() { // from class: com.bytedance.sdk.openadsdk.activity.QlQ.6
                @Override // com.bytedance.sdk.openadsdk.core.vv.tU
                public void Ry(int i10, String str) {
                    QlQ.this.Ry(false, 0, "", i10, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.vv.tU
                public void Ry(ri.tU tUVar) {
                    boolean z10 = tUVar.tU;
                    QlQ.this.Ry(tUVar.tU, tUVar.zJ.Ry(), tUVar.zJ.tU(), 0, "");
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry
    protected void tU() {
        this.zJ.xD.Ry(null, TTAdDislikeToast.getSkipText());
        this.zJ.xD.QlQ(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry
    protected void zJ() {
        final View BOt = this.zJ.NpP.BOt();
        if (BOt != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.QlQ.1
                /* JADX WARN: Removed duplicated region for block: B:30:0x00d8 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:31:0x00d9  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onClick(android.view.View r5) {
                    /*
                        Method dump skipped, instructions count: 269
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.QlQ.AnonymousClass1.onClick(android.view.View):void");
                }
            };
            BOt.setOnClickListener(onClickListener);
            BOt.setTag(BOt.getId(), onClickListener);
        }
        this.zJ.xD.Ry(new com.bytedance.sdk.openadsdk.component.reward.top.tU() { // from class: com.bytedance.sdk.openadsdk.activity.QlQ.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void LbE(View view) {
                View view2 = BOt;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void Ry(View view) {
                if (QlQ.this.zJ.tU.thC()) {
                    if (QlQ.this.zJ.NpP.jOT() != null) {
                        QlQ.this.zJ.tU.MSB(2);
                        QlQ.this.zJ.NpP.FtF();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = QlQ.this.zJ;
                if (!ry.zJ && ry.tU.LG() && !QlQ.this.zJ.tU.OT()) {
                    QlQ.this.zJ.tU.MSB(13);
                    try {
                        QlQ.this.zJ.NpP.FtF();
                        return;
                    } catch (Exception unused) {
                    }
                }
                QlQ qlQ = QlQ.this;
                qlQ.Ry(com.bytedance.sdk.openadsdk.core.model.pIU.zJ(qlQ.zJ.tU), false, (Runnable) null);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void tU(View view) {
                com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = QlQ.this.tU;
                if (tUVar != null && tUVar.LbE() != null) {
                    QlQ.this.tU.LbE().Ry(QlQ.this.zJ.HVo);
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = QlQ.this.zJ;
                ry.HVo = !ry.HVo;
                StringBuilder sb2 = new StringBuilder("will set is Mute ");
                sb2.append(QlQ.this.zJ.HVo);
                sb2.append(" mLastVolume=");
                sb2.append(QlQ.this.zJ.kV.Ry());
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = QlQ.this.zJ;
                ry2.pIU.tU(ry2.HVo);
                if (com.bytedance.sdk.openadsdk.core.model.pIU.vv(QlQ.this.zJ.tU) && !QlQ.this.zJ.BOt.get()) {
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.pIU.ISU(QlQ.this.zJ.tU)) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = QlQ.this.zJ;
                    ry3.kV.Ry(ry3.HVo, true);
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry4 = QlQ.this.zJ;
                ry4.f10827qi.LbE(ry4.HVo);
                com.bytedance.sdk.openadsdk.core.model.vv vvVar = QlQ.this.zJ.tU;
                if (vvVar != null && vvVar.Sp() != null && QlQ.this.zJ.tU.Sp().Ry() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry5 = QlQ.this.zJ;
                    if (ry5.pIU != null) {
                        if (ry5.HVo) {
                            ry5.tU.Sp().Ry().jC(QlQ.this.zJ.pIU.ISU());
                        } else {
                            ry5.tU.Sp().Ry().QM(QlQ.this.zJ.pIU.ISU());
                        }
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void zJ(View view) {
                QlQ qlQ = QlQ.this;
                qlQ.zJ.gM.Ry(qlQ.tU);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(boolean z10) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry, com.bytedance.sdk.openadsdk.activity.KN
    public void Ry(Activity activity, tU.QlQ qlQ) {
        super.Ry(activity, qlQ);
        if (activity.isFinishing()) {
            return;
        }
        Intent intent = activity.getIntent();
        this.vv = intent.getStringExtra("media_extra");
        this.ACI = intent.getStringExtra("user_id");
        try {
            if (pjf == null) {
                pjf = com.bytedance.sdk.component.utils.vv.Ry(this.zJ.cD, "tt_reward_msg");
                yN = com.bytedance.sdk.component.utils.vv.Ry(this.zJ.cD, "tt_msgPlayable");
                f10763kj = com.bytedance.sdk.component.utils.vv.Ry(this.zJ.cD, "tt_negtiveBtnBtnText");
                FtF = com.bytedance.sdk.component.utils.vv.Ry(this.zJ.cD, "tt_postiveBtnText");
                fzd = com.bytedance.sdk.component.utils.vv.Ry(this.zJ.cD, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th2) {
            AC.Ry("TTAD.RewardAdScene", th2.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(int i10) {
        if (i10 == 10000) {
            pIU();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public boolean Ry(long j10, boolean z10) {
        ISU isu;
        if (this.jC.tU()) {
            jC jCVar = this.zJ.utO;
            if (jCVar != null && jCVar.Ry() != null) {
                isu = this.zJ.utO.Ry().getAdShowTime();
            } else {
                isu = new ISU();
            }
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
            ry.pIU.Ry(ry.utO.tU(), isu);
            HashMap hashMap = new HashMap();
            jC jCVar2 = this.zJ.utO;
            if (jCVar2 != null) {
                hashMap.put("dynamic_show_type", Integer.valueOf(jCVar2.QM()));
                JSONObject Ry = this.zJ.utO.Ry((JSONObject) null);
                if (Ry != null) {
                    Iterator<String> keys = Ry.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        try {
                            hashMap.put(next, Ry.get(next));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
            this.zJ.pIU.Ry(new c.b() { // from class: com.bytedance.sdk.openadsdk.activity.QlQ.3
                boolean Ry;

                @Override // y3.c.b
                public void Ry(long j11, int i10) {
                    if (this.Ry) {
                        return;
                    }
                    this.Ry = true;
                    ((Ry) QlQ.this).Ry.removeMessages(300);
                    QlQ.this.yN();
                    QlQ.this.zJ.pIU.Ry(j11, j11);
                    QlQ.this.zJ.utO.tU(true);
                    if (QlQ.this.zJ.tU.ACI() == 36) {
                        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = QlQ.this.zJ;
                        if (ry2.zJ) {
                            ry2.qv.zJ().LbE();
                            yN.tU();
                        }
                    }
                    if (QlQ.this.zJ.tU.ACI() == 21 && !QlQ.this.zJ.tU.QlQ()) {
                        QlQ.this.zJ.tU.tU(true);
                        QlQ.this.zJ.NpP.FtF();
                    }
                    QlQ qlQ = QlQ.this;
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = qlQ.zJ;
                    if (ry3.XXD) {
                        tU qv = qlQ.qv();
                        QlQ qlQ2 = QlQ.this;
                        qv.Ry(qlQ2, qlQ2.tU(5));
                    } else if (ry3.zJ) {
                        if (ry3.tU.Pcd()) {
                            if (QlQ.this.zJ.utO.QM() == 1) {
                                QlQ.this.zJ.xD.zJ();
                            }
                        } else {
                            QlQ.this.Ry(false, 5);
                            if (!com.bytedance.sdk.openadsdk.core.model.vv.QlQ(QlQ.this.zJ.tU)) {
                                QlQ.this.zJ.pIU.Ry("skip", true);
                            }
                        }
                    } else if (ry3.tU.Pcd()) {
                        if (QlQ.this.zJ.utO.QM() == 1) {
                            QlQ.this.zJ.xD.zJ();
                        }
                    } else {
                        if (!com.bytedance.sdk.openadsdk.core.model.vv.QlQ(QlQ.this.zJ.tU)) {
                            QlQ.this.zJ.pIU.Ry("skip", true);
                        }
                        QlQ.this.utO();
                    }
                    QlQ.this.QlQ = (int) (System.currentTimeMillis() / 1000);
                    QlQ qlQ3 = QlQ.this;
                    if (qlQ3.zJ.XXD) {
                        return;
                    }
                    qlQ3.pIU();
                }

                @Override // y3.c.b
                public void tU(long j11, int i10) {
                    ((Ry) QlQ.this).Ry.removeMessages(300);
                    if (QlQ.this.zJ.pIU.tU()) {
                        QlQ.this.QlQ();
                        return;
                    }
                    QlQ.this.pIU();
                    QlQ.this.zJ.pIU.yN();
                    QlQ.this.zJ.utO.Ry(true);
                    tU qv = QlQ.this.qv();
                    QlQ qlQ = QlQ.this;
                    qv.Ry(qlQ, qlQ.tU(3));
                }

                @Override // y3.c.b
                public void Ry() {
                    ((Ry) QlQ.this).Ry.removeMessages(300);
                    QlQ.this.yN();
                    QlQ.this.pIU();
                    tU qv = QlQ.this.qv();
                    QlQ qlQ = QlQ.this;
                    qv.Ry(qlQ, qlQ.tU(6));
                }

                @Override // y3.c.b
                public void Ry(long j11, long j12) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = QlQ.this.zJ;
                    if (!ry2.nvZ && ry2.pIU.tU()) {
                        QlQ.this.zJ.pIU.kj();
                    }
                    if (QlQ.this.zJ.BOt.get()) {
                        return;
                    }
                    ((Ry) QlQ.this).Ry.removeMessages(300);
                    if (j11 != QlQ.this.zJ.pIU.jC()) {
                        QlQ.this.yN();
                    }
                    if (QlQ.this.zJ.pIU.tU()) {
                        QlQ.this.zJ.pIU.Ry(j11, j12);
                        int BOt = FtF.LbE().BOt(String.valueOf(QlQ.this.zJ.KN));
                        boolean z11 = QlQ.this.zJ.utO.jC() && BOt != -1 && BOt >= 0;
                        QlQ qlQ = QlQ.this;
                        long j13 = j11 / 1000;
                        qlQ.ISU = (int) (qlQ.zJ.pIU.bi() - j13);
                        int i10 = (int) j13;
                        if ((QlQ.this.zJ.f10828ri.get() || QlQ.this.zJ.jOT.get()) && QlQ.this.zJ.pIU.tU()) {
                            QlQ.this.zJ.pIU.kj();
                        }
                        QlQ qlQ2 = QlQ.this;
                        int i11 = qlQ2.ISU;
                        if (i11 >= 0) {
                            qlQ2.zJ.xD.Ry(String.valueOf(i11), null);
                        }
                        QlQ.this.zJ.NpP.LbE(i10);
                        QlQ.this.Ry(j11, j12);
                        jC jCVar3 = QlQ.this.zJ.utO;
                        if (jCVar3 != null && jCVar3.Ry() != null) {
                            QlQ.this.zJ.utO.Ry().setTime(String.valueOf(QlQ.this.ISU), i10, 0, false);
                        }
                        QlQ.this.Ry((((float) j11) * 1.0f) / ((float) j12));
                        QlQ qlQ3 = QlQ.this;
                        if (qlQ3.ISU > 0) {
                            if (z11 && i10 >= BOt && qlQ3.zJ.tU.ACI() != 5) {
                                QlQ.this.zJ.Ry(true);
                                QlQ qlQ4 = QlQ.this;
                                qlQ4.zJ.xD.Ry(String.valueOf(qlQ4.ISU), TTAdDislikeToast.getSkipText());
                                QlQ.this.zJ.xD.QlQ(true);
                                return;
                            }
                            QlQ qlQ5 = QlQ.this;
                            qlQ5.zJ.xD.Ry(String.valueOf(qlQ5.ISU), null);
                        }
                    }
                }
            });
            boolean Ry2 = this.zJ.pIU.Ry(j10, z10, hashMap, this.tU);
            if (Ry2 && !z10) {
                this.KN = (int) (System.currentTimeMillis() / 1000);
            }
            return Ry2;
        }
        ISU isu2 = new ISU();
        isu2.Ry(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.zJ;
        ry2.pIU.Ry(ry2.NpP.KN(), isu2);
        c.b bVar = new c.b() { // from class: com.bytedance.sdk.openadsdk.activity.QlQ.4
            boolean Ry;

            @Override // y3.c.b
            public void Ry(long j11, int i10) {
                com.bytedance.sdk.openadsdk.utils.AC ac2;
                if (this.Ry) {
                    return;
                }
                this.Ry = true;
                ((Ry) QlQ.this).Ry.removeMessages(300);
                QlQ.this.yN();
                QlQ qlQ = QlQ.this;
                if (!qlQ.zJ.XXD) {
                    qlQ.pIU();
                }
                QlQ.this.zJ.pIU.Ry(j11, j11);
                QlQ.this.zJ.vv.set(true);
                if (QlQ.this.zJ.tU.ai()) {
                    QlQ.this.zJ.tU.MSB(1);
                    QlQ.this.zJ.NpP.FtF();
                }
                if (QlQ.this.zJ.tU.ACI() == 21 && !QlQ.this.zJ.tU.QlQ()) {
                    QlQ.this.zJ.tU.tU(true);
                    QlQ.this.zJ.NpP.FtF();
                }
                QlQ.this.QlQ = (int) (System.currentTimeMillis() / 1000);
                QlQ qlQ2 = QlQ.this;
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = qlQ2.zJ;
                if (ry3.XXD) {
                    tU.QlQ tU = qlQ2.tU(5);
                    tU.QlQ = true;
                    QlQ.this.qv().Ry(QlQ.this, tU);
                } else if (!com.bytedance.sdk.openadsdk.core.model.FtF.LbE(ry3.tU) && !com.bytedance.sdk.openadsdk.core.model.FtF.tU(QlQ.this.zJ.tU) && !com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(QlQ.this.zJ.tU)) {
                    if (com.bytedance.sdk.openadsdk.core.model.FtF.Ry(QlQ.this.zJ.tU) && !QlQ.this.zJ.pjf.get()) {
                        QlQ.this.zJ.Ry(true);
                        QlQ.this.zJ.xD.QlQ(true);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry4 = QlQ.this.zJ;
                    if (ry4.zJ) {
                        if (ry4.tU.Pcd()) {
                            QlQ.this.zJ.xD.zJ();
                            return;
                        }
                        QlQ.this.Ry(false, 5);
                        if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(QlQ.this.zJ.tU)) {
                            return;
                        }
                        QlQ.this.zJ.pIU.Ry("skip", true);
                    } else if (ry4.tU.Pcd()) {
                        QlQ.this.zJ.xD.zJ();
                    } else {
                        if (!com.bytedance.sdk.openadsdk.core.model.vv.QlQ(QlQ.this.zJ.tU)) {
                            QlQ.this.zJ.pIU.Ry("skip", true);
                        }
                        QlQ.this.utO();
                    }
                } else {
                    QlQ.this.Ry(false, 5);
                    if (!com.bytedance.sdk.openadsdk.core.model.FtF.tU(QlQ.this.zJ.tU) || (ac2 = QlQ.this.zJ.jM) == null) {
                        return;
                    }
                    ac2.Ry(0L);
                }
            }

            @Override // y3.c.b
            public void tU(long j11, int i10) {
                ((Ry) QlQ.this).Ry.removeMessages(300);
                if (QlQ.this.zJ.pIU.tU()) {
                    QlQ.this.QlQ();
                    return;
                }
                QlQ.this.zJ.pIU.yN();
                QlQ.this.pIU();
                tU qv = QlQ.this.qv();
                QlQ qlQ = QlQ.this;
                qv.Ry(qlQ, qlQ.tU(3));
            }

            @Override // y3.c.b
            public void Ry() {
                ((Ry) QlQ.this).Ry.removeMessages(300);
                QlQ.this.yN();
                QlQ.this.pIU();
                tU qv = QlQ.this.qv();
                QlQ qlQ = QlQ.this;
                qv.Ry(qlQ, qlQ.tU(6));
            }

            @Override // y3.c.b
            public void Ry(long j11, long j12) {
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = QlQ.this.zJ;
                if (!ry3.nvZ && ry3.pIU.tU()) {
                    QlQ.this.zJ.pIU.kj();
                }
                if (QlQ.this.zJ.BOt.get()) {
                    return;
                }
                ((Ry) QlQ.this).Ry.removeMessages(300);
                if (j11 != QlQ.this.zJ.pIU.jC()) {
                    QlQ.this.yN();
                }
                QlQ.this.zJ.pIU.Ry(j11, j12);
                QlQ qlQ = QlQ.this;
                long j13 = j11 / 1000;
                double d10 = j13;
                qlQ.ISU = (int) (qlQ.zJ.pIU.bi() - d10);
                QlQ qlQ2 = QlQ.this;
                int i10 = qlQ2.ISU;
                if (i10 >= 0) {
                    qlQ2.zJ.xD.Ry(String.valueOf(i10), null);
                }
                QlQ qlQ3 = QlQ.this;
                qlQ3.ISU = (int) (qlQ3.zJ.pIU.bi() - d10);
                int i11 = (int) j13;
                int BOt = FtF.LbE().BOt(String.valueOf(QlQ.this.zJ.KN));
                boolean z11 = BOt >= 0;
                if ((QlQ.this.zJ.f10828ri.get() || QlQ.this.zJ.jOT.get()) && QlQ.this.zJ.pIU.tU()) {
                    QlQ.this.zJ.pIU.kj();
                }
                QlQ.this.zJ.NpP.LbE(i11);
                QlQ.this.Ry(j11, j12);
                QlQ.this.Ry((((float) j11) * 1.0f) / ((float) j12));
                QlQ qlQ4 = QlQ.this;
                if (qlQ4.ISU > 0) {
                    qlQ4.zJ.xD.LbE(true);
                    if (z11 && i11 >= BOt) {
                        QlQ.this.zJ.Ry(true);
                        QlQ qlQ5 = QlQ.this;
                        qlQ5.zJ.xD.Ry(String.valueOf(qlQ5.ISU), TTAdDislikeToast.getSkipText());
                        QlQ.this.zJ.xD.QlQ(true);
                        return;
                    }
                    QlQ qlQ6 = QlQ.this;
                    qlQ6.zJ.xD.Ry(String.valueOf(qlQ6.ISU), null);
                }
            }
        };
        this.zJ.pIU.Ry(bVar);
        com.bytedance.sdk.openadsdk.core.model.FtF ftF = this.zJ.NpP.f10836kj;
        if (ftF != null) {
            ftF.Ry(bVar);
        }
        boolean Ry3 = this.zJ.pIU.Ry(j10, z10, null, this.tU);
        if (Ry3 && !z10) {
            this.KN = (int) (System.currentTimeMillis() / 1000);
        }
        return Ry3;
    }

    public void Ry(long j10, long j11) {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
        if (ry.XXD) {
            return;
        }
        long j12 = j10 + (ry.FQj * 1000);
        if (this.f10764ri == -1) {
            this.f10764ri = FtF.LbE().VgX(String.valueOf(this.zJ.KN)).KN;
        }
        if (j11 <= 0) {
            return;
        }
        if (j11 >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL && j12 >= 27000) {
            pIU();
        } else if (((float) (j12 * 100)) / ((float) j11) >= this.f10764ri) {
            pIU();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ry(final boolean z10, boolean z11, final Runnable runnable) {
        if (!z11 && qv().BOt().getBoolean("user_has_give_up_reward", false) && (com.bytedance.sdk.openadsdk.core.model.pIU.jC(this.zJ.tU) || runnable != null)) {
            if (runnable == null) {
                kV();
            }
            return false;
        } else if (!FtF.LbE().jC(String.valueOf(this.zJ.KN))) {
            if (runnable == null) {
                if (z10) {
                    utO();
                    return false;
                }
                kV();
            }
            return false;
        } else if (qv().BOt().getBoolean("reward_verify", false)) {
            if (runnable == null) {
                if (com.bytedance.sdk.openadsdk.core.model.pIU.jC(this.zJ.tU)) {
                    kV();
                    return false;
                } else if (z10) {
                    utO();
                    return false;
                } else {
                    kV();
                }
            }
            return false;
        } else {
            this.zJ.f10828ri.set(true);
            this.zJ.pIU.kj();
            if (z10) {
                this.zJ.Gn.fzd();
            }
            final com.bytedance.sdk.openadsdk.core.widget.tU tUVar = new com.bytedance.sdk.openadsdk.core.widget.tU(Gn());
            this.tU.yN = tUVar;
            if (z10) {
                tUVar.Ry(yN).tU(fzd).zJ(f10763kj);
            } else {
                tUVar.Ry(pjf).tU(FtF).zJ(f10763kj);
            }
            this.tU.yN.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.QlQ.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.tU.Ry
                public void Ry() {
                    QlQ.this.zJ.pIU.fzd();
                    if (z10) {
                        QlQ.this.zJ.Gn.QlQ(1000);
                    }
                    tUVar.dismiss();
                    QlQ.this.zJ.f10828ri.set(false);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.tU.Ry
                public void tU() {
                    tUVar.dismiss();
                    QlQ.this.qv().BOt().putBoolean("user_has_give_up_reward", true);
                    QlQ.this.zJ.f10828ri.set(false);
                    QlQ.this.zJ.Gn.KN(Integer.MAX_VALUE);
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    } else if (!z10) {
                        QlQ.this.kV();
                    } else if (com.bytedance.sdk.openadsdk.core.model.pIU.jC(QlQ.this.zJ.tU)) {
                        if (!QlQ.this.zJ.Gn.Ry()) {
                            QlQ.this.kV();
                        } else {
                            QlQ.this.zJ.Gn.Ry(5);
                        }
                    } else {
                        QlQ.this.zJ.f10822bi.KN();
                        if (QlQ.this.zJ.Gn.Ry()) {
                            QlQ.this.zJ.Gn.Ry(4);
                        }
                        QlQ.this.utO();
                    }
                }
            }).show();
            return true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(final String str, final JSONObject jSONObject) {
        if ("skipToNextAd".equals(str) && this.zJ.Cn != null && qv().KN() == null && Ry(com.bytedance.sdk.openadsdk.core.model.pIU.zJ(this.zJ.tU), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.QlQ.7
            @Override // java.lang.Runnable
            public void run() {
                QlQ.super.Ry(str, jSONObject);
            }
        })) {
            return;
        }
        super.Ry(str, jSONObject);
    }
}
