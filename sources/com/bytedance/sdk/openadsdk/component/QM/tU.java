package com.bytedance.sdk.openadsdk.component.QM;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.tU.fzd;
import com.bytedance.sdk.component.adexpress.tU.yN;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.jC.pIU;
import com.bytedance.sdk.openadsdk.core.jC.vv;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import org.json.JSONObject;
import y3.c;
/* loaded from: classes.dex */
public class tU extends vv {
    private FrameLayout ISU;
    private com.bytedance.sdk.openadsdk.component.KN.Ry KN;
    private final com.bytedance.sdk.openadsdk.component.jC.Ry LbE;
    private com.bytedance.sdk.openadsdk.component.jC.zJ QlQ;
    boolean Ry;
    private c.b iy;
    private final com.bytedance.sdk.openadsdk.component.Ry tU;
    private final com.bytedance.sdk.openadsdk.component.KN.tU zJ;

    public tU(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, AdSlot adSlot, String str, com.bytedance.sdk.openadsdk.component.Ry ry, com.bytedance.sdk.openadsdk.component.KN.tU tUVar, com.bytedance.sdk.openadsdk.component.jC.Ry ry2) {
        super(context, vvVar, adSlot, str, true, true);
        this.Ry = true;
        this.tU = ry;
        this.zJ = tUVar;
        this.LbE = ry2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ(fzd fzdVar) {
        if (fzdVar == null) {
            return;
        }
        if (fzdVar.Ry() != null) {
            if (this.Ry) {
                fzdVar.Ry().setTag(com.bytedance.sdk.component.adexpress.dynamic.Ry.KN, 1);
                ((FrameLayout) fzdVar.Ry()).removeAllViews();
                FrameLayout frameLayout = (FrameLayout) fzdVar.Ry();
                this.ISU = frameLayout;
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).gravity = 17;
                this.Ry = false;
                return;
            }
            return;
        }
        double KN = fzdVar.KN();
        double ISU = fzdVar.ISU();
        double jC = fzdVar.jC();
        double QM = fzdVar.QM();
        int zJ = uV.zJ(this.jC, (float) KN);
        int zJ2 = uV.zJ(this.jC, (float) ISU);
        int zJ3 = uV.zJ(this.jC, (float) jC);
        int zJ4 = uV.zJ(this.jC, (float) QM);
        if ((QM != 0.0d && jC != 0.0d) || this.f10862bi.zJ() == 7 || this.f10862bi.zJ() == 10) {
            if ((this.f10862bi.zJ() == 7 || this.f10862bi.zJ() == 10) && (fzdVar instanceof com.bytedance.sdk.openadsdk.core.jOT.LbE.tU)) {
                FrameLayout pjf = ((com.bytedance.sdk.openadsdk.core.jOT.LbE.tU) fzdVar).pjf();
                if (pjf != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    pjf.addView(this.ISU, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.ISU.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(zJ3, zJ4);
            }
            layoutParams2.width = zJ3;
            layoutParams2.height = zJ4;
            layoutParams2.topMargin = zJ2;
            layoutParams2.leftMargin = zJ;
            layoutParams2.setMarginStart(zJ);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.ISU.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jC.vv
    public void KN() {
        this.fzd = true;
        this.ISU = new FrameLayout(this.jC);
        if (!com.bytedance.sdk.openadsdk.core.jOT.zJ.Ry(this.jOT) && !com.bytedance.sdk.openadsdk.core.jOT.zJ.tU(this.jOT)) {
            addView(this.ISU, new FrameLayout.LayoutParams(-1, -1));
        }
        super.KN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public int LbE() {
        com.bytedance.sdk.openadsdk.component.jC.zJ zJVar = this.QlQ;
        if (zJVar != null && zJVar.KN()) {
            return 1;
        }
        com.bytedance.sdk.openadsdk.component.jC.zJ zJVar2 = this.QlQ;
        if (zJVar2 != null && zJVar2.QlQ()) {
            return 3;
        }
        com.bytedance.sdk.openadsdk.component.jC.zJ zJVar3 = this.QlQ;
        if (zJVar3 != null && zJVar3.LbE()) {
            return 2;
        }
        com.bytedance.sdk.openadsdk.component.jC.zJ zJVar4 = this.QlQ;
        if (zJVar4 != null && zJVar4.tU()) {
            return 4;
        }
        com.bytedance.sdk.openadsdk.component.jC.zJ zJVar5 = this.QlQ;
        if (zJVar5 == null || !zJVar5.zJ()) {
            return 3;
        }
        return 5;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void QlQ() {
        com.bytedance.sdk.openadsdk.component.KN.Ry ry = this.KN;
        if (ry != null) {
            ry.tU(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry(int i10, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv
    public int getDynamicShowType() {
        if (this.f10862bi == null) {
            return 1;
        }
        return super.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv
    protected int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.component.ISU.Ry.Ry(this.jOT, FtF.LbE().ISU(String.valueOf(this.jOT.UMT())));
    }

    public FrameLayout getVideoFrameLayout() {
        return this.ISU;
    }

    public void setExpressVideoListenerProxy(c.b bVar) {
        this.iy = bVar;
    }

    public void setTopListener(com.bytedance.sdk.openadsdk.component.KN.Ry ry) {
        this.KN = ry;
    }

    public void setVideoManager(com.bytedance.sdk.openadsdk.component.jC.zJ zJVar) {
        this.QlQ = zJVar;
    }

    public void tU(final fzd fzdVar) {
        if (fzdVar == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.QM.tU.1
            @Override // java.lang.Runnable
            public void run() {
                tU.this.zJ(fzdVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void tU() {
        super.tU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.component.adexpress.tU.kj
    public void Ry(com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE, fzd fzdVar) {
        this.f10862bi = lbE;
        if (lbE instanceof pIU) {
            pIU piu = (pIU) lbE;
            if (piu.pjf() != null) {
                piu.pjf().Ry((com.bytedance.sdk.openadsdk.core.jC.fzd) this);
            }
        }
        if (fzdVar != null && fzdVar.zJ()) {
            tU(fzdVar);
        }
        super.Ry(lbE, fzdVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry() {
        com.bytedance.sdk.openadsdk.component.KN.Ry ry = this.KN;
        if (ry != null) {
            ry.Ry(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry(int i10) {
        com.bytedance.sdk.openadsdk.component.jC.zJ zJVar = this.QlQ;
        if (zJVar == null) {
            return;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                zJVar.ISU();
                this.zJ.LbE();
                return;
            } else if (i10 == 3) {
                zJVar.jC();
                this.zJ.zJ();
                return;
            } else if (i10 == 4) {
                zJVar.QM();
                return;
            } else if (i10 != 5) {
                return;
            }
        }
        if (zJVar.LbE() || this.QlQ.QlQ()) {
            return;
        }
        this.QlQ.Ry(getVideoFrameLayout(), this.tU, this.jOT);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.component.adexpress.tU.jC
    public void Ry(View view, int i10, com.bytedance.sdk.component.adexpress.zJ zJVar) {
        if (i10 != -1 && zJVar != null && i10 == 3) {
            QlQ();
        } else {
            super.Ry(view, i10, zJVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv
    protected void Ry(yN.Ry ry) {
        ry.QlQ(com.bytedance.sdk.openadsdk.component.ISU.Ry.tU());
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv
    protected void Ry(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.jOT;
        boolean z10 = vvVar != null && vvVar.VgX() == 0;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar2 = this.jOT;
        com.bytedance.sdk.openadsdk.component.ISU.Ry.Ry(jSONObject, vvVar2 != null ? vvVar2.UMT() : 0, z10);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public long zJ() {
        return this.LbE.tU();
    }
}
