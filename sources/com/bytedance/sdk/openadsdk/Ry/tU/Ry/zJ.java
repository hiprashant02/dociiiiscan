package com.bytedance.sdk.openadsdk.Ry.tU.Ry;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Ry.tU.jC;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.core.jC.ACI;
import com.bytedance.sdk.openadsdk.core.jC.vv;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class zJ extends jC {
    private boolean AC;
    protected vv BOt;
    protected AdSlot QM;
    protected final Context jC;
    protected String jOT;

    public zJ(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, AdSlot adSlot) {
        super(context, vvVar, 5, true);
        this.jOT = "embeded_ad";
        this.AC = false;
        this.tU.jC(1);
        this.LbE.Ry(this);
        this.jC = context;
        this.QM = adSlot;
        Ry();
        tU();
    }

    private void tU() {
        vv vvVar = this.BOt;
        if (vvVar != null) {
            vvVar.setBackupListener(new com.bytedance.sdk.component.adexpress.tU.zJ() { // from class: com.bytedance.sdk.openadsdk.Ry.tU.Ry.zJ.1
                @Override // com.bytedance.sdk.component.adexpress.tU.zJ
                public boolean Ry(ViewGroup viewGroup, int i10) {
                    Ry ry = new Ry(zJ.this.BOt.getContext());
                    ry.setExtraFuncationHelper(((jC) zJ.this).LbE);
                    ry.Ry(zJ.this.BOt);
                    return true;
                }
            });
        }
    }

    public vv LbE() {
        return this.BOt;
    }

    public void QlQ() {
        vv vvVar = this.BOt;
        if (vvVar != null) {
            vvVar.QM();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zJ() {
        vv vvVar = this.BOt;
        if (vvVar != null) {
            vvVar.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.Ry.tU.Ry.zJ.2
                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f10, float f11) {
                    if (!zJ.this.BOt.yN()) {
                        zJ.this.Ry(f10, f11);
                        if (zJ.this.AC) {
                            zJ.this.BOt.jC();
                            return;
                        }
                        return;
                    }
                    zJ zJVar = zJ.this;
                    Context context = zJVar.jC;
                    com.bytedance.sdk.openadsdk.core.model.vv vvVar2 = ((jC) zJVar).tU;
                    zJ zJVar2 = zJ.this;
                    com.bytedance.sdk.openadsdk.Ry.tU.tU tUVar = new com.bytedance.sdk.openadsdk.Ry.tU.tU(context, vvVar2, 5, zJVar2.QM, ((jC) zJVar2).LbE, ((jC) zJ.this).Ry);
                    zJ zJVar3 = zJ.this;
                    if (zJVar3 instanceof tU) {
                        tUVar.Ry(((ACI) zJVar3.LbE()).getVideoAdListener());
                    }
                    ((jC) zJ.this).LbE.Ry((com.bytedance.sdk.openadsdk.core.tU.Ry) zJ.this.BOt.getClickCreativeListener());
                    PAGMediaView QM = ((jC) zJ.this).LbE.QM();
                    if (QM == null) {
                        QM = new PAGMediaView(zJ.this.jC);
                    }
                    zJ.this.BOt.addView(QM);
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

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i10) {
                }
            });
        }
    }

    protected void Ry() {
        this.BOt = new vv(this.jC, this.tU, this.QM, this.jOT);
        zJ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(float f10, float f11) {
        vv vvVar = this.BOt;
        if (vvVar != null && com.bytedance.sdk.openadsdk.core.jOT.zJ.Ry(vvVar.getDynamicShowType())) {
            ViewGroup.LayoutParams layoutParams = this.BOt.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            this.BOt.setLayoutParams(layoutParams);
            return;
        }
        int zJ = uV.zJ(this.jC, f10);
        int zJ2 = uV.zJ(this.jC, f11);
        ViewGroup.LayoutParams layoutParams2 = this.BOt.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(zJ, zJ2);
        } else {
            layoutParams2.width = zJ;
            layoutParams2.height = zJ2;
        }
        this.BOt.setLayoutParams(layoutParams2);
    }

    public void Ry(boolean z10) {
        this.AC = z10;
    }
}
