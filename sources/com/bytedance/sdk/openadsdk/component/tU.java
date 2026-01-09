package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.jC.QM;
import com.bytedance.sdk.openadsdk.core.jC.jC;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.tU.tU;
import com.ironsource.b9;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU extends zJ {
    private final com.bytedance.sdk.openadsdk.component.KN.tU AC;
    private boolean fzd;

    /* renamed from: kj  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.component.QM.ISU f10841kj;
    private com.bytedance.sdk.openadsdk.component.QM.tU yN;

    public tU(Activity activity, vv vvVar, FrameLayout frameLayout, Ry ry, int i10, boolean z10, com.bytedance.sdk.openadsdk.component.jC.Ry ry2, com.bytedance.sdk.openadsdk.component.KN.tU tUVar) {
        super(activity, vvVar, frameLayout, ry, i10, z10, ry2);
        this.AC = tUVar;
    }

    @Override // com.bytedance.sdk.openadsdk.component.zJ
    public void QlQ() {
        com.bytedance.sdk.openadsdk.component.QM.tU tUVar = this.yN;
        if (tUVar != null) {
            tUVar.jC();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.zJ
    public int LbE() {
        return this.yN.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.component.zJ
    public void tU() {
        this.yN.QM();
    }

    @Override // com.bytedance.sdk.openadsdk.component.zJ
    public void zJ() {
        super.zJ();
        com.bytedance.sdk.openadsdk.component.QM.tU tUVar = this.yN;
        if (tUVar != null) {
            tUVar.jOT();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.zJ
    public void Ry(ViewGroup viewGroup) {
        Pair<Float, Float> Ry = com.bytedance.sdk.openadsdk.core.jC.Ry.Ry.Ry(this.Ry.getWindow(), this.ISU);
        com.bytedance.sdk.openadsdk.component.QM.tU tUVar = new com.bytedance.sdk.openadsdk.component.QM.tU(this.Ry, this.tU, new AdSlot.Builder().setCodeId(String.valueOf(this.tU.UMT())).setExpressViewAcceptedSize(((Float) Ry.first).floatValue(), ((Float) Ry.second).floatValue()).build(), "open_ad", this.QlQ, this.AC, this.jOT);
        this.yN = tUVar;
        tUVar.setTopListener(this.QlQ);
        this.yN.setExpressVideoListenerProxy(this.QlQ);
        this.yN.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.tU.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i10) {
                tU.this.QlQ.LbE();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f10, float f11) {
                if (tU.this.yN.yN()) {
                    tU.this.fzd = true;
                    if (tU.this.f10841kj != null) {
                        tU tUVar2 = tU.this;
                        if (tUVar2.LbE == tUVar2.f10841kj.getParent()) {
                            tU tUVar3 = tU.this;
                            tUVar3.LbE.removeView(tUVar3.f10841kj);
                        }
                    }
                    tU tUVar4 = tU.this;
                    tU.super.Ry((ViewGroup) tUVar4.LbE);
                    tU.super.Ry();
                    tU.super.tU();
                } else if (tU.this.tU.AK()) {
                    tU.this.QlQ.zJ();
                } else {
                    tU tUVar5 = tU.this;
                    if (tUVar5.zJ) {
                        if (tUVar5.Ry(tUVar5.yN.getVideoFrameLayout())) {
                            tU.this.yN.setVideoManager(tU.this.ISU());
                            tU.this.QlQ.zJ();
                            return;
                        }
                        tU.this.QlQ.LbE();
                        return;
                    }
                    tUVar5.QlQ.zJ();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i10) {
            }
        });
        this.tU.jC(1);
        this.LbE.addView(this.yN, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.QM.ISU isu = new com.bytedance.sdk.openadsdk.component.QM.ISU(this.Ry);
        this.f10841kj = isu;
        this.LbE.addView(isu);
        this.QM = this.f10841kj.getTopDislike();
        com.bytedance.sdk.openadsdk.core.QlQ.LbE topSkip = this.f10841kj.getTopSkip();
        this.BOt = topSkip;
        topSkip.setVisibility(4);
    }

    @Override // com.bytedance.sdk.openadsdk.component.zJ
    public void Ry() {
        QM Ry = com.bytedance.sdk.openadsdk.component.Ry.tU.Ry(this.tU, this.Ry, this.jOT, this.yN);
        Ry.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.component.tU.2
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU.Ry
            public void Ry(View view, int i10) {
                tU.this.QlQ.QlQ();
            }
        });
        this.yN.setClickListener(Ry);
        jC tU = com.bytedance.sdk.openadsdk.component.Ry.tU.tU(this.tU, this.Ry, this.jOT, this.yN);
        this.yN.setClickCreativeListener(tU);
        tU.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.component.tU.3
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU.Ry
            public void Ry(View view, int i10) {
                tU.this.QlQ.QlQ();
            }
        });
        super.KN();
        this.yN.setBackupListener(new com.bytedance.sdk.component.adexpress.tU.zJ() { // from class: com.bytedance.sdk.openadsdk.component.tU.4
            @Override // com.bytedance.sdk.component.adexpress.tU.zJ
            public boolean Ry(ViewGroup viewGroup, int i10) {
                StringBuilder sb2 = new StringBuilder("isUseBackup() called with: view = [");
                sb2.append(viewGroup);
                sb2.append("], errCode = [");
                sb2.append(i10);
                sb2.append(b9.i.f23668e);
                try {
                    ((com.bytedance.sdk.openadsdk.core.jC.vv) viewGroup).AC();
                    new com.bytedance.sdk.openadsdk.component.QM.Ry(tU.this.Ry).Ry((com.bytedance.sdk.openadsdk.core.jC.vv) tU.this.yN);
                    return true;
                } catch (Exception e10) {
                    Log.e("AppOpenAdExpressManager", "", e10);
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.component.zJ
    public void Ry(int i10, int i11, boolean z10) {
        super.Ry(i10, i11, z10);
    }

    @Override // com.bytedance.sdk.openadsdk.component.zJ
    public JSONObject Ry(JSONObject jSONObject) {
        return this.yN.Ry(jSONObject, this.tU);
    }
}
