package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.tU.tU;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class KN {
    private final Ry Ry;

    public KN(Ry ry) {
        this.Ry = ry;
    }

    public void Ry(float[] fArr, final com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar, final com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar2) {
        FrameLayout.LayoutParams layoutParams;
        com.bytedance.sdk.openadsdk.activity.KN kn2;
        com.bytedance.sdk.openadsdk.component.reward.view.jC jCVar;
        Arrays.toString(fArr);
        AdSlot build = new AdSlot.Builder().setCodeId(String.valueOf(this.Ry.tU.UMT())).setExpressViewAcceptedSize(fArr[0], fArr[1]).build();
        Ry ry = this.Ry;
        ry.utO.Ry(build, ry.NpP.f10836kj);
        Ry ry2 = this.Ry;
        fzd fzdVar = ry2.xD;
        if (fzdVar != null && (jCVar = ry2.utO) != null) {
            fzdVar.Ry(jCVar.Ry());
        }
        this.Ry.utO.Ry(new com.bytedance.sdk.openadsdk.core.jC.fzd() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.KN.1
            @Override // com.bytedance.sdk.openadsdk.core.jC.fzd
            public int LbE() {
                if (KN.this.Ry.utO.zJ()) {
                    return 4;
                }
                if (KN.this.Ry.utO.LbE()) {
                    return 5;
                }
                if (KN.this.Ry.pIU.QlQ()) {
                    return 1;
                }
                if (KN.this.Ry.pIU.tU()) {
                    return 2;
                }
                KN.this.Ry.pIU.LbE();
                return 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.fzd
            public void QlQ() {
                KN.this.Ry.gM.Ry(tUVar2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.fzd
            public void Ry(boolean z10) {
                if (KN.this.Ry.HVo != z10) {
                    KN.this.Ry.xD.QlQ();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.fzd
            public void tU() {
                if (KN.this.Ry.NpP == null || KN.this.Ry.NpP.BOt() == null) {
                    return;
                }
                KN.this.Ry.NpP.BOt().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.fzd
            public long zJ() {
                return KN.this.Ry.pIU.jC();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.fzd
            public void Ry() {
                KN.this.Ry.xD.LbE();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.fzd
            public void tU(int i10) {
                KN.this.Ry.FQj = i10;
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.fzd
            public void Ry(String str, JSONObject jSONObject) {
                if (KN.this.Ry == null || KN.this.Ry.f10830wb == null) {
                    return;
                }
                KN.this.Ry.f10830wb.Ry(str, jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.fzd
            public void Ry(int i10) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        KN.this.Ry.pIU.utO();
                        return;
                    } else if (i10 == 3) {
                        KN.this.Ry.pIU.Ry(tUVar);
                        return;
                    } else if (i10 == 4) {
                        KN.this.Ry.pIU.AC();
                        return;
                    } else if (i10 != 5) {
                        return;
                    }
                }
                if (KN.this.Ry.pIU.tU() || KN.this.Ry.pIU.LbE()) {
                    return;
                }
                tUVar.Ry(0L, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.fzd
            public void Ry(int i10, String str) {
                KN.this.Ry.pIU.Ry(i10, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jC.fzd
            public void Ry(int i10, com.bytedance.sdk.component.adexpress.tU.fzd fzdVar2) {
                KN.this.Ry.NpP.Ry(i10, fzdVar2);
            }
        });
        this.Ry.utO.Ry(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.KN.2
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
                if (KN.this.Ry != null && KN.this.Ry.tU != null && KN.this.Ry.tU.JjF()) {
                    tUVar.c_();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i10) {
                if (!KN.this.Ry.tU.eB()) {
                    KN.this.Ry.f10827qi.Ry(true);
                    KN.this.Ry.f10827qi.QlQ();
                }
                KN.this.Ry.utO.QlQ().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.KN.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        tUVar2.Ry(false, false, false, 90);
                    }
                });
                KN.this.Ry.NpP.yN();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f10, float f11) {
                com.bytedance.sdk.openadsdk.core.model.FtF ftF;
                if (pIU.ACI(KN.this.Ry.tU)) {
                    return;
                }
                if (!KN.this.Ry.tU.eB()) {
                    if (KN.this.Ry.utO.jC()) {
                        tUVar2.Ry(true);
                        KN.this.Ry.pIU.LbE(false);
                    } else {
                        KN.this.Ry.pIU.LbE(true);
                    }
                    KN.this.Ry.NpP.Ry(8);
                    KN.this.Ry.f10827qi.Ry(true);
                    KN.this.Ry.f10827qi.QlQ();
                    if (KN.this.Ry.utO.jC()) {
                        KN.this.Ry.utO.tU().setBackgroundColor(-16777216);
                        tUVar2.Ry(KN.this.Ry.NpP.KN());
                    } else if (KN.this.Ry.tU.Jl() != null && tUVar2.Ry()) {
                        KN.this.Ry.qH = true;
                    }
                }
                tUVar2.utO();
                if (com.bytedance.sdk.openadsdk.core.model.FtF.zJ(KN.this.Ry.tU) && (ftF = KN.this.Ry.NpP.f10836kj) != null) {
                    ftF.zJ();
                }
                if (tUVar2 instanceof com.bytedance.sdk.openadsdk.component.reward.tU.KN) {
                    com.bytedance.sdk.openadsdk.component.reward.tU.KN.Ry(KN.this.Ry.tU, KN.this.Ry.utO.jC(), KN.this.Ry.QlQ);
                    if (!KN.this.Ry.utO.jC()) {
                        KN.this.Ry.f10830wb.KN();
                    }
                }
                KN.this.Ry.NpP.yN();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i10) {
            }
        });
        Ry ry3 = this.Ry;
        Activity activity = ry3.f10823cm;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = ry3.tU;
        String str = ry3.QlQ;
        com.bytedance.sdk.openadsdk.core.jC.QM qm2 = new com.bytedance.sdk.openadsdk.core.jC.QM(activity, vvVar, str, xD.Ry(str)) { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.KN.3
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU, com.bytedance.sdk.openadsdk.core.tU.zJ
            public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
                super.Ry(view, f10, f11, f12, f13, sparseArray, z10);
            }
        };
        qm2.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.KN.4
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU.Ry
            public void Ry(View view, int i10) {
                tUVar.c_();
            }
        });
        HashMap hashMap = new HashMap();
        if (pIU.ACI(this.Ry.tU)) {
            hashMap.put("click_scence", 3);
        } else {
            hashMap.put("click_scence", 1);
        }
        Ry ry4 = this.Ry;
        if (ry4.XXD && (kn2 = ry4.Cn) != null) {
            hashMap.put("ad_show_order", Integer.valueOf(kn2.QM + 1));
        }
        qm2.Ry(hashMap);
        Ry ry5 = this.Ry;
        Activity activity2 = ry5.f10823cm;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar2 = ry5.tU;
        String str2 = ry5.QlQ;
        com.bytedance.sdk.openadsdk.core.jC.jC jCVar2 = new com.bytedance.sdk.openadsdk.core.jC.jC(activity2, vvVar2, str2, xD.Ry(str2)) { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.KN.5
            @Override // com.bytedance.sdk.openadsdk.core.tU.Ry, com.bytedance.sdk.openadsdk.core.tU.tU, com.bytedance.sdk.openadsdk.core.tU.zJ
            public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(KN.this.Ry.pIU.ISU()));
                Ry(hashMap2);
                super.Ry(view, f10, f11, f12, f13, sparseArray, z10);
            }
        };
        jCVar2.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.KN.6
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU.Ry
            public void Ry(View view, int i10) {
                tUVar.c_();
            }
        });
        HashMap hashMap2 = new HashMap();
        if (pIU.ACI(this.Ry.tU)) {
            hashMap2.put("click_scence", 3);
        } else {
            hashMap2.put("click_scence", 1);
        }
        jCVar2.Ry(hashMap2);
        this.Ry.utO.Ry(qm2, jCVar2);
        if (this.Ry.tU.eB()) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else if (com.bytedance.sdk.openadsdk.core.jOT.zJ.Ry(this.Ry.tU.VgX())) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else if (com.bytedance.sdk.openadsdk.core.model.FtF.zJ(this.Ry.tU)) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.gravity = 17;
        this.Ry.NpP.KN().addView(this.Ry.utO.Ry(), layoutParams);
        if (!this.Ry.utO.jC()) {
            tUVar2.Ry(false);
        }
        this.Ry.utO.jOT();
    }
}
