package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.LbE.ISU;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.Ry.jOT;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.qv;
import com.bytedance.sdk.openadsdk.core.ri;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.core.widget.tU;
import com.bytedance.sdk.openadsdk.utils.eJ;
import com.bytedance.sdk.openadsdk.utils.pIU;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.bytedance.sdk.openadsdk.utils.yN;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import y3.c;
/* loaded from: classes.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static String ACI;
    private static String FtF;
    private static com.bytedance.sdk.openadsdk.Ry.QlQ.Ry eJ;
    private static String fzd;

    /* renamed from: kj  reason: collision with root package name */
    private static String f10783kj;
    private static String pjf;
    protected int AC;
    protected int jOT;

    /* renamed from: kp  reason: collision with root package name */
    private final AtomicBoolean f10784kp = new AtomicBoolean(false);
    private int pIU = -1;
    private boolean qv;

    /* renamed from: ri  reason: collision with root package name */
    private String f10785ri;
    private String vv;
    protected com.bytedance.sdk.openadsdk.Ry.QlQ.Ry yN;

    /* JADX INFO: Access modifiers changed from: private */
    public void eJ() {
        eJ.Ry("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.Ry.QlQ.Ry ry = this.yN;
        if (ry != null) {
            ry.onAdClicked();
        }
    }

    private JSONObject kp() {
        JSONObject jSONObject = new JSONObject();
        int ri2 = (int) this.tU.pIU.ri();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("reward_name", this.tU.tU.kp());
            jSONObject.put("reward_amount", this.tU.tU.pIU());
            jSONObject.put("network", kj.zJ(getApplicationContext()));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int MC = this.tU.tU.MC();
            String str = "unKnow";
            if (MC == 2) {
                str = xD.tU();
            } else if (MC == 1) {
                str = xD.zJ();
            }
            jSONObject.put("user_agent", str);
            jSONObject.put("extra", this.tU.tU.mPR());
            jSONObject.put("media_extra", this.vv);
            jSONObject.put("video_duration", this.tU.tU.Jl().h());
            jSONObject.put("play_start_ts", this.jOT);
            jSONObject.put("play_end_ts", this.AC);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, ri2);
            jSONObject.put("user_id", this.f10785ri);
            jSONObject.put("trans_id", pIU.Ry().replace(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR, ""));
            return jSONObject;
        } catch (Throwable th2) {
            AC.Ry("TTAD.RVA", "", th2);
            return null;
        }
    }

    private void pIU() {
        if (!this.jC) {
            this.jC = true;
            eJ.Ry("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                Ry("onAdClose");
                return;
            }
            com.bytedance.sdk.openadsdk.Ry.QlQ.Ry ry = this.yN;
            if (ry != null) {
                ry.tU();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0094, code lost:
        if (r3.tU.pjf.get() == false) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ri() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.LbE.QlQ.tU.kj$Ry r0 = new com.bytedance.sdk.openadsdk.LbE.QlQ.tU.kj$Ry
            r0.<init>()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r3.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            long r1 = r1.ISU()
            r0.Ry(r1)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r3.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            long r1 = r1.vv()
            r0.zJ(r1)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r3.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            long r1 = r1.jOT()
            r0.tU(r1)
            r1 = 3
            r0.zJ(r1)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r3.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            int r1 = r1.ACI()
            r0.LbE(r1)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r3.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            b4.a r1 = r1.zJ()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r2 = r3.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r2 = r2.pIU
            com.bytedance.sdk.openadsdk.LbE.ISU r2 = r2.Ry()
            com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(r1, r0, r2)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.tU
            int r0 = r0.KN
            com.bytedance.sdk.openadsdk.core.pIU.zJ(r0)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r0 = r0.pIU
            java.lang.String r1 = "skip"
            r2 = 0
            r0.Ry(r1, r2)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.tU
            boolean r1 = r0.zJ
            if (r1 == 0) goto L96
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r0.tU
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.FtF.zJ(r0)
            r1 = 4
            r2 = 1
            if (r0 == 0) goto L7f
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.tU
            com.bytedance.sdk.openadsdk.component.reward.view.jC r0 = r0.utO
            com.bytedance.sdk.openadsdk.component.reward.view.tU r0 = r0.Ry()
            if (r0 == 0) goto L7b
            int r0 = r0.LbE
            if (r0 != 0) goto L7b
            r3.finish()
            goto L82
        L7b:
            r3.Ry(r2, r1)
            goto L82
        L7f:
            r3.Ry(r2, r1)
        L82:
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.tU
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r0.tU
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.FtF.Ry(r0)
            if (r0 == 0) goto L99
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.tU
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.pjf
            boolean r0 = r0.get()
            if (r0 != 0) goto L99
        L96:
            r3.finish()
        L99:
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.tU
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r0.tU
            com.bytedance.sdk.openadsdk.core.AC.Ry r0 = r0.Sp()
            if (r0 == 0) goto Lb5
            com.bytedance.sdk.openadsdk.core.AC.LbE r0 = r0.Ry()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r3.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            long r1 = r1.ISU()
            r0.KN(r1)
            r0.QlQ(r1)
        Lb5:
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r3.tU
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r0.tU
            r1 = 5
            com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.ri():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void AC() {
        vv();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean FtF() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void LbE() {
        eJ();
        this.tU.tU.pz();
        this.tU.tU.Ry(true);
        if (vv.QlQ(this.tU.tU)) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
            vv vvVar = ry.tU;
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, ry.QlQ, vvVar.rEZ());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void QlQ() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.Ry.QlQ.Ry ry = this.yN;
            if (ry != null) {
                ry.Ry();
            }
        }
        if (ACI()) {
            this.tU.utO.BOt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void c_() {
        eJ();
    }

    protected void finalize() {
        super.finalize();
        eJ = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.tU != null) {
            com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry("videoForceBreak", this.tU.tU);
        }
        pIU();
        super.finish();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0084, code lost:
        if (r1 != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0033, code lost:
        if (((1.0d - (r8.KN / r8.tU.pIU.bi())) * 100.0d) >= r0) goto L6;
     */
    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void fzd() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.core.settings.KN r0 = com.bytedance.sdk.openadsdk.core.FtF.LbE()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r8.tU
            int r1 = r1.KN
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.bytedance.sdk.openadsdk.core.settings.tU r0 = r0.VgX(r1)
            int r0 = r0.KN
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r8.tU
            com.bytedance.sdk.openadsdk.core.model.vv r1 = r1.tU
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.pIU.vv(r1)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L39
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r8.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r1 = r1.pIU
            double r4 = r1.bi()
            int r1 = r8.KN
            double r6 = (double) r1
            double r6 = r6 / r4
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r6
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r6
            double r0 = (double) r0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L36
            goto L37
        L36:
            r2 = r3
        L37:
            r3 = r2
            goto L8a
        L39:
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r8.tU
            com.bytedance.sdk.openadsdk.core.model.vv r1 = r1.tU
            int r1 = r1.ib()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r4 = r8.tU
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
            if (r0 < 0) goto L58
            r0 = r2
            goto L59
        L58:
            r0 = r3
        L59:
            com.bytedance.sdk.openadsdk.core.settings.KN r1 = com.bytedance.sdk.openadsdk.core.FtF.LbE()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r4 = r8.tU
            int r4 = r4.KN
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r1 = r1.Ry(r4)
            if (r1 != 0) goto L87
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r8.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.ACI r1 = r1.f10827qi
            com.bytedance.sdk.openadsdk.core.iy r1 = r1.AC()
            boolean r1 = r1.QlQ()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r4 = r8.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.jC r4 = r4.Gn
            boolean r4 = r4.zJ()
            if (r4 == 0) goto L82
            r1 = r2
        L82:
            if (r0 == 0) goto L36
            if (r1 == 0) goto L36
            goto L37
        L87:
            if (r1 != r2) goto L8a
            r3 = r0
        L8a:
            if (r3 == 0) goto L8f
            r8.vv()
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.fzd():void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry;
        vv vvVar;
        super.onCreate(bundle);
        try {
            if (fzd == null) {
                fzd = com.bytedance.sdk.component.utils.vv.Ry(this, "tt_reward_msg");
                f10783kj = com.bytedance.sdk.component.utils.vv.Ry(this, "tt_msgPlayable");
                pjf = com.bytedance.sdk.component.utils.vv.Ry(this, "tt_negtiveBtnBtnText");
                FtF = com.bytedance.sdk.component.utils.vv.Ry(this, "tt_postiveBtnText");
                ACI = com.bytedance.sdk.component.utils.vv.Ry(this, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th2) {
            AC.Ry("TTAD.RVA", th2.getMessage());
        }
        if (bundle != null && (ry = this.tU) != null && (vvVar = ry.tU) != null && vvVar.jIj()) {
            this.f10784kp.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        pIU();
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("recycleRes");
        }
        this.yN = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.view.tU Ry;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        if (ry != null && (Ry = ry.utO.Ry()) != null) {
            Ry.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.KN() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.KN
                public void Ry() {
                    TTRewardVideoActivity.this.eJ();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry;
        if (bundle == null) {
            bundle = new Bundle();
        }
        eJ = this.yN;
        if (this.f10784kp.get() && (ry = this.tU) != null) {
            ry.tU.ZU();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void pjf() {
        final View BOt = this.tU.NpP.BOt();
        if (BOt != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
                /* JADX WARN: Removed duplicated region for block: B:33:0x00ef A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:34:0x00f0  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onClick(android.view.View r5) {
                    /*
                        Method dump skipped, instructions count: 291
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.AnonymousClass3.onClick(android.view.View):void");
                }
            };
            BOt.setOnClickListener(onClickListener);
            BOt.setTag(BOt.getId(), onClickListener);
        }
        this.tU.xD.Ry(new com.bytedance.sdk.openadsdk.component.reward.top.tU() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void LbE(View view) {
                View view2 = BOt;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void Ry(View view) {
                if (TTRewardVideoActivity.this.tU.tU.thC()) {
                    if (TTRewardVideoActivity.this.tU.NpP.jOT() != null) {
                        TTRewardVideoActivity.this.tU.tU.MSB(2);
                        TTRewardVideoActivity.this.tU.NpP.FtF();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = TTRewardVideoActivity.this.tU;
                if (!ry.zJ && ry.tU.LG() && !TTRewardVideoActivity.this.tU.tU.OT()) {
                    TTRewardVideoActivity.this.tU.tU.MSB(13);
                    try {
                        TTRewardVideoActivity.this.tU.NpP.FtF();
                        return;
                    } catch (Exception unused) {
                    }
                }
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.Ry(com.bytedance.sdk.openadsdk.core.model.pIU.zJ(tTRewardVideoActivity.tU.tU), false);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void tU(View view) {
                com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = TTRewardVideoActivity.this.zJ;
                if (tUVar != null && tUVar.LbE() != null) {
                    TTRewardVideoActivity.this.zJ.LbE().Ry(TTRewardVideoActivity.this.tU.HVo);
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = TTRewardVideoActivity.this.tU;
                ry.HVo = !ry.HVo;
                StringBuilder sb2 = new StringBuilder("will set is Mute ");
                sb2.append(TTRewardVideoActivity.this.tU.HVo);
                sb2.append(" mLastVolume=");
                sb2.append(TTRewardVideoActivity.this.tU.kV.Ry());
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = TTRewardVideoActivity.this.tU;
                ry2.pIU.tU(ry2.HVo);
                if (com.bytedance.sdk.openadsdk.core.model.pIU.vv(TTRewardVideoActivity.this.tU.tU) && !TTRewardVideoActivity.this.tU.BOt.get()) {
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.pIU.ISU(TTRewardVideoActivity.this.tU.tU)) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = TTRewardVideoActivity.this.tU;
                    ry3.kV.Ry(ry3.HVo, true);
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry4 = TTRewardVideoActivity.this.tU;
                ry4.f10827qi.LbE(ry4.HVo);
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry5 = TTRewardVideoActivity.this.tU;
                ry5.Gn.KN(ry5.HVo);
                vv vvVar = TTRewardVideoActivity.this.tU.tU;
                if (vvVar != null && vvVar.Sp() != null && TTRewardVideoActivity.this.tU.tU.Sp().Ry() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry6 = TTRewardVideoActivity.this.tU;
                    if (ry6.pIU != null) {
                        if (ry6.HVo) {
                            ry6.tU.Sp().Ry().jC(TTRewardVideoActivity.this.tU.pIU.ISU());
                        } else {
                            ry6.tU.Sp().Ry().QM(TTRewardVideoActivity.this.tU.pIU.ISU());
                        }
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void zJ(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.tU.gM.Ry(tTRewardVideoActivity.zJ);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void vv() {
        if (this.f10784kp.get()) {
            return;
        }
        this.f10784kp.set(true);
        if (FtF.LbE().pjf(String.valueOf(this.tU.KN))) {
            Ry(true, this.tU.tU.pIU(), this.tU.tU.kp(), 0, "");
            return;
        }
        FtF.zJ().Ry(kp(), new vv.tU() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.8
            @Override // com.bytedance.sdk.openadsdk.core.vv.tU
            public void Ry(int i10, String str) {
                TTRewardVideoActivity.this.Ry(false, 0, "", i10, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.vv.tU
            public void Ry(ri.tU tUVar) {
                boolean z10 = tUVar.tU;
                TTRewardVideoActivity.this.Ry(tUVar.tU, tUVar.zJ.Ry(), tUVar.zJ.tU(), 0, "");
            }
        });
    }

    protected void Ry(String str) {
        Ry(str, false, 0, "", 0, "");
    }

    private void Ry(final String str, final boolean z10, final int i10, final String str2, final int i11, final String str3) {
        qi.zJ(new jC("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.tU(0).executeRewardVideoCallback(TTRewardVideoActivity.this.tU.Fyd, str, z10, i10, str2, i11, str3);
                } catch (Throwable th2) {
                    AC.Ry("TTAD.RVA", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th2);
                }
            }
        }, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            this.yN = qv.Ry().zJ();
        }
        if (this.yN != null || bundle == null) {
            return;
        }
        this.yN = eJ;
        eJ = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void Ry() {
        this.tU.xD.Ry(null, TTAdDislikeToast.getSkipText());
        this.tU.xD.QlQ(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final boolean z10, boolean z11) {
        if (!z11 && this.qv && this.tU.BOt.get()) {
            if (com.bytedance.sdk.openadsdk.core.model.pIU.jC(this.tU.tU)) {
                this.tU.f10827qi.jC();
                return;
            } else if (com.bytedance.sdk.openadsdk.core.model.pIU.BOt(this.tU.tU)) {
                this.tU.Gn.FtF();
                return;
            }
        }
        if (!FtF.LbE().jC(String.valueOf(this.tU.KN))) {
            if (!z11 && this.tU.BOt.get()) {
                if (com.bytedance.sdk.openadsdk.core.model.pIU.jC(this.tU.tU)) {
                    this.tU.f10827qi.jC();
                    return;
                } else if (com.bytedance.sdk.openadsdk.core.model.pIU.BOt(this.tU.tU)) {
                    this.tU.Gn.FtF();
                    return;
                }
            }
            if (z10) {
                finish();
            } else {
                ri();
            }
        } else if (this.f10784kp.get()) {
            if (this.tU.BOt.get()) {
                if (com.bytedance.sdk.openadsdk.core.model.pIU.jC(this.tU.tU)) {
                    this.tU.f10827qi.jC();
                    return;
                } else if (com.bytedance.sdk.openadsdk.core.model.pIU.BOt(this.tU.tU)) {
                    this.tU.Gn.FtF();
                    return;
                }
            }
            if (z10) {
                finish();
            } else {
                ri();
            }
        } else if (com.bytedance.sdk.openadsdk.core.model.pIU.jC(this.tU.tU) && this.tU.f10827qi.jOT().getVisibility() == 0) {
            this.tU.f10827qi.jC();
        } else if (com.bytedance.sdk.openadsdk.core.model.pIU.BOt(this.tU.tU) && this.tU.f10827qi.BOt().getVisibility() == 0) {
            this.tU.Gn.FtF();
        } else {
            this.tU.f10828ri.set(true);
            this.tU.pIU.kj();
            if (z10) {
                this.tU.Gn.fzd();
            }
            final com.bytedance.sdk.openadsdk.core.widget.tU tUVar = new com.bytedance.sdk.openadsdk.core.widget.tU(this);
            this.zJ.yN = tUVar;
            if (z10) {
                tUVar.Ry(f10783kj).tU(ACI).zJ(pjf);
            } else {
                tUVar.Ry(fzd).tU(FtF).zJ(pjf);
            }
            this.zJ.yN.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.tU.Ry
                public void Ry() {
                    TTRewardVideoActivity.this.tU.pIU.fzd();
                    if (z10) {
                        TTRewardVideoActivity.this.tU.Gn.QlQ(1000);
                    }
                    tUVar.dismiss();
                    TTRewardVideoActivity.this.tU.f10828ri.set(false);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.tU.Ry
                public void tU() {
                    tUVar.dismiss();
                    TTRewardVideoActivity.this.qv = true;
                    TTRewardVideoActivity.this.tU.f10828ri.set(false);
                    TTRewardVideoActivity.this.tU.Gn.KN(Integer.MAX_VALUE);
                    if (z10) {
                        if (com.bytedance.sdk.openadsdk.core.model.pIU.ACI(TTRewardVideoActivity.this.tU.tU)) {
                            if (com.bytedance.sdk.openadsdk.core.model.pIU.jC(TTRewardVideoActivity.this.tU.tU)) {
                                if (TTRewardVideoActivity.this.tU.Gn.Ry()) {
                                    TTRewardVideoActivity.this.tU.Gn.Ry(5);
                                    return;
                                } else {
                                    TTRewardVideoActivity.this.tU.f10827qi.jC();
                                    return;
                                }
                            }
                            TTRewardVideoActivity.this.tU.f10822bi.KN();
                            if (TTRewardVideoActivity.this.tU.Gn.Ry()) {
                                TTRewardVideoActivity.this.tU.Gn.Ry(4);
                            }
                            TTRewardVideoActivity.this.finish();
                            return;
                        } else if (com.bytedance.sdk.openadsdk.core.model.pIU.KN(TTRewardVideoActivity.this.tU.tU)) {
                            if (com.bytedance.sdk.openadsdk.core.model.pIU.BOt(TTRewardVideoActivity.this.tU.tU)) {
                                TTRewardVideoActivity.this.tU.Gn.FtF();
                                return;
                            }
                            TTRewardVideoActivity.this.tU.f10822bi.KN();
                            TTRewardVideoActivity.this.finish();
                            return;
                        }
                    }
                    TTRewardVideoActivity.this.ri();
                }
            }).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void Ry(Intent intent) {
        super.Ry(intent);
        this.vv = intent.getStringExtra("media_extra");
        this.f10785ri = intent.getStringExtra("user_id");
    }

    public boolean Ry(long j10, boolean z10) {
        ISU isu = new ISU();
        isu.Ry(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        ry.pIU.Ry(ry.NpP.KN(), isu);
        c.b bVar = new c.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
            boolean Ry;

            @Override // y3.c.b
            public void Ry(long j11, int i10) {
                com.bytedance.sdk.openadsdk.utils.AC ac2;
                if (this.Ry) {
                    return;
                }
                this.Ry = true;
                TTRewardVideoActivity.this.LbE.removeMessages(300);
                TTRewardVideoActivity.this.kj();
                TTRewardVideoActivity.this.vv();
                TTRewardVideoActivity.this.tU.pIU.Ry(j11, j11);
                TTRewardVideoActivity.this.tU.vv.set(true);
                if (TTRewardVideoActivity.this.tU.tU.ACI() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = TTRewardVideoActivity.this.tU;
                    if (ry2.zJ) {
                        ry2.qv.zJ().LbE();
                        yN.tU();
                    }
                }
                if (TTRewardVideoActivity.this.tU.tU.ai()) {
                    TTRewardVideoActivity.this.tU.tU.MSB(1);
                    TTRewardVideoActivity.this.tU.NpP.FtF();
                }
                if (TTRewardVideoActivity.this.tU.tU.ACI() == 21 && !TTRewardVideoActivity.this.tU.tU.QlQ()) {
                    TTRewardVideoActivity.this.tU.tU.tU(true);
                    TTRewardVideoActivity.this.tU.NpP.FtF();
                }
                TTRewardVideoActivity.this.AC = (int) (System.currentTimeMillis() / 1000);
                if (!com.bytedance.sdk.openadsdk.core.model.FtF.LbE(TTRewardVideoActivity.this.tU.tU) && !com.bytedance.sdk.openadsdk.core.model.FtF.tU(TTRewardVideoActivity.this.tU.tU) && !com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(TTRewardVideoActivity.this.tU.tU)) {
                    if (com.bytedance.sdk.openadsdk.core.model.FtF.Ry(TTRewardVideoActivity.this.tU.tU) && !TTRewardVideoActivity.this.tU.pjf.get()) {
                        TTRewardVideoActivity.this.tU.Ry(true);
                        TTRewardVideoActivity.this.tU.xD.QlQ(true);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = TTRewardVideoActivity.this.tU;
                    if (ry3.zJ) {
                        if (ry3.tU.Pcd()) {
                            TTRewardVideoActivity.this.tU.xD.zJ();
                            return;
                        }
                        TTRewardVideoActivity.this.Ry(false, 5);
                        if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(TTRewardVideoActivity.this.tU.tU)) {
                            return;
                        }
                        TTRewardVideoActivity.this.tU.pIU.Ry("skip", true);
                        return;
                    } else if (ry3.tU.Pcd()) {
                        TTRewardVideoActivity.this.tU.xD.zJ();
                        return;
                    } else {
                        if (!com.bytedance.sdk.openadsdk.core.model.vv.QlQ(TTRewardVideoActivity.this.tU.tU)) {
                            TTRewardVideoActivity.this.tU.pIU.Ry("skip", true);
                        }
                        TTRewardVideoActivity.this.finish();
                        return;
                    }
                }
                TTRewardVideoActivity.this.Ry(false, 5);
                if (!com.bytedance.sdk.openadsdk.core.model.FtF.tU(TTRewardVideoActivity.this.tU.tU) || (ac2 = TTRewardVideoActivity.this.tU.jM) == null) {
                    return;
                }
                ac2.Ry(0L);
            }

            @Override // y3.c.b
            public void tU(long j11, int i10) {
                TTRewardVideoActivity.this.LbE.removeMessages(300);
                if (TTRewardVideoActivity.this.tU.pIU.tU()) {
                    TTRewardVideoActivity.this.yN();
                    return;
                }
                TTRewardVideoActivity.this.tU.pIU.yN();
                TTRewardVideoActivity.this.vv();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity.tU.zJ) {
                    tTRewardVideoActivity.Ry(false, true, 3);
                } else {
                    tTRewardVideoActivity.finish();
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.FtF ftF = TTRewardVideoActivity.this.tU.pIU;
                ftF.Ry(!ftF.VgX(), 2);
            }

            @Override // y3.c.b
            public void Ry() {
                TTRewardVideoActivity.this.LbE.removeMessages(300);
                TTRewardVideoActivity.this.kj();
                TTRewardVideoActivity.this.vv();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity.tU.zJ) {
                    tTRewardVideoActivity.Ry(false, true, 6);
                } else {
                    tTRewardVideoActivity.finish();
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.FtF ftF = TTRewardVideoActivity.this.tU.pIU;
                ftF.Ry(!ftF.VgX(), 1 ^ TTRewardVideoActivity.this.tU.pIU.VgX());
                TTRewardVideoActivity.this.tU.pIU.yN();
            }

            @Override // y3.c.b
            public void Ry(long j11, long j12) {
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = TTRewardVideoActivity.this.tU;
                if (!ry2.nvZ && ry2.pIU.tU()) {
                    TTRewardVideoActivity.this.tU.pIU.kj();
                }
                if (TTRewardVideoActivity.this.tU.BOt.get()) {
                    return;
                }
                TTRewardVideoActivity.this.LbE.removeMessages(300);
                if (j11 != TTRewardVideoActivity.this.tU.pIU.jC()) {
                    TTRewardVideoActivity.this.kj();
                }
                TTRewardVideoActivity.this.tU.pIU.Ry(j11, j12);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                long j13 = j11 / 1000;
                double d10 = j13;
                tTRewardVideoActivity.KN = (int) (tTRewardVideoActivity.tU.pIU.bi() - d10);
                TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                int i10 = tTRewardVideoActivity2.KN;
                if (i10 >= 0) {
                    tTRewardVideoActivity2.tU.xD.Ry(String.valueOf(i10), null);
                }
                TTRewardVideoActivity tTRewardVideoActivity3 = TTRewardVideoActivity.this;
                tTRewardVideoActivity3.KN = (int) (tTRewardVideoActivity3.tU.pIU.bi() - d10);
                int i11 = (int) j13;
                int BOt = FtF.LbE().BOt(String.valueOf(TTRewardVideoActivity.this.tU.KN));
                boolean z11 = BOt >= 0;
                if ((TTRewardVideoActivity.this.tU.f10828ri.get() || TTRewardVideoActivity.this.tU.jOT.get()) && TTRewardVideoActivity.this.tU.pIU.tU()) {
                    TTRewardVideoActivity.this.tU.pIU.kj();
                }
                TTRewardVideoActivity.this.tU.NpP.LbE(i11);
                TTRewardVideoActivity.this.Ry(j11, j12);
                TTRewardVideoActivity tTRewardVideoActivity4 = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity4.KN > 0) {
                    tTRewardVideoActivity4.tU.xD.LbE(true);
                    if (z11 && i11 >= BOt) {
                        TTRewardVideoActivity.this.tU.Ry(true);
                        TTRewardVideoActivity tTRewardVideoActivity5 = TTRewardVideoActivity.this;
                        tTRewardVideoActivity5.tU.xD.Ry(String.valueOf(tTRewardVideoActivity5.KN), TTAdDislikeToast.getSkipText());
                        TTRewardVideoActivity.this.tU.xD.QlQ(true);
                        return;
                    }
                    TTRewardVideoActivity tTRewardVideoActivity6 = TTRewardVideoActivity.this;
                    tTRewardVideoActivity6.tU.xD.Ry(String.valueOf(tTRewardVideoActivity6.KN), null);
                }
            }
        };
        this.tU.pIU.Ry(bVar);
        com.bytedance.sdk.openadsdk.core.model.FtF ftF = this.tU.NpP.f10836kj;
        if (ftF != null) {
            ftF.Ry(bVar);
        }
        boolean Ry = this.tU.pIU.Ry(j10, z10, null, this.zJ);
        if (Ry && !z10) {
            this.jOT = (int) (System.currentTimeMillis() / 1000);
        }
        return Ry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final boolean z10, final int i10, final String str, final int i11, final String str2) {
        eJ.Ry("BVA", "invoke callback onRewardVerify: " + z10 + ", " + i10 + ", " + str + ", " + i11 + ", " + str2 + "; " + this);
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("onRewardVerify", z10, i10, str, i11, str2);
            jOT.Ry(this.tU.tU, z10);
            return;
        }
        this.LbE.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.7
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.Ry.QlQ.Ry ry = TTRewardVideoActivity.this.yN;
                if (ry != null) {
                    ry.Ry(z10, i10, str, i11, str2);
                    jOT.Ry(TTRewardVideoActivity.this.tU.tU, z10);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(int i10) {
        if (i10 == 10000) {
            vv();
        }
    }

    public void Ry(long j10, long j11) {
        long j12 = j10 + (this.tU.FQj * 1000);
        if (this.pIU == -1) {
            this.pIU = FtF.LbE().VgX(String.valueOf(this.tU.KN)).KN;
        }
        if (j11 <= 0) {
            return;
        }
        if (j11 >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL && j12 >= 27000) {
            vv();
        } else if (((float) (j12 * 100)) / ((float) j11) >= this.pIU) {
            vv();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(boolean z10) {
        if (z10) {
            vv();
            return;
        }
        int i10 = FtF.LbE().VgX(String.valueOf(this.tU.KN)).KN;
        if ((1.0d - (this.KN / this.tU.pIU.bi())) * 100.0d >= i10) {
            vv();
        }
    }
}
