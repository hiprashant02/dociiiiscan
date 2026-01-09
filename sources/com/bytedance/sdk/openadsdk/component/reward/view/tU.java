package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.jC.fzd;
import com.bytedance.sdk.openadsdk.core.jC.pIU;
import com.bytedance.sdk.openadsdk.core.jC.pjf;
import com.bytedance.sdk.openadsdk.core.jC.vv;
import com.bytedance.sdk.openadsdk.core.model.ri;
import com.bytedance.sdk.openadsdk.pIU.tU.QlQ;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU extends vv {
    public static float Ry = 100.0f;
    private float KN;
    public int LbE;
    private final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry QlQ;
    fzd tU;
    pjf zJ;

    public tU(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry, AdSlot adSlot, String str) {
        super(ry.f10823cm, ry.tU, adSlot, str, ry.HVo, !ry.XXD);
        this.LbE = 1;
        this.KN = -1.0f;
        this.QlQ = ry;
    }

    private void ISU() {
        setBackupListener(new com.bytedance.sdk.component.adexpress.tU.zJ() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.tU.1
            @Override // com.bytedance.sdk.component.adexpress.tU.zJ
            public boolean Ry(ViewGroup viewGroup, int i10) {
                try {
                    ((vv) viewGroup).AC();
                    tU.this.zJ = new pjf(viewGroup.getContext());
                    tU tUVar = tU.this;
                    tUVar.zJ.Ry(((vv) tUVar).jOT, (vv) viewGroup, tU.this.QlQ.MC);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ(com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
        if (fzdVar == null) {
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
                    pjf.addView(this.AC, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.AC.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(zJ3, zJ4);
            }
            layoutParams2.width = zJ3;
            layoutParams2.height = zJ4;
            layoutParams2.topMargin = zJ2;
            layoutParams2.leftMargin = zJ;
            layoutParams2.setMarginStart(zJ);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.AC.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jC.vv
    public void KN() {
        this.fzd = true;
        this.AC = new FrameLayout(this.jC);
        if (!com.bytedance.sdk.openadsdk.core.jOT.zJ.Ry(this.jOT) && !com.bytedance.sdk.openadsdk.core.jOT.zJ.tU(this.jOT)) {
            addView(this.AC, new FrameLayout.LayoutParams(-1, -1));
        }
        super.KN();
        com.bytedance.sdk.component.QM.LbE webView = getWebView();
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
        ISU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public int LbE() {
        fzd fzdVar = this.tU;
        if (fzdVar != null) {
            return fzdVar.LbE();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void QlQ() {
        fzd fzdVar = this.tU;
        if (fzdVar != null) {
            fzdVar.QlQ();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0017, code lost:
        if (r1 != 1) goto L15;
     */
    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r4.QlQ
            com.bytedance.sdk.openadsdk.component.reward.view.BOt r0 = r0.NpP
            if (r0 == 0) goto L32
            com.bytedance.sdk.openadsdk.core.model.FtF r0 = r0.f10836kj
            if (r0 == 0) goto L32
            boolean r1 = r0.QM()
            if (r1 == 0) goto L32
            int r1 = r5.getAction()
            if (r1 == 0) goto L1a
            r2 = 1
            if (r1 == r2) goto L20
            goto L32
        L1a:
            float r1 = r5.getY()
            r4.KN = r1
        L20:
            float r1 = r5.getY()
            float r2 = r4.KN
            android.content.Context r3 = r4.jC
            boolean r1 = com.bytedance.sdk.openadsdk.utils.uV.Ry(r2, r1, r3)
            if (r1 == 0) goto L32
            r1 = 5
            r0.Ry(r1)
        L32:
            boolean r5 = super.dispatchTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.view.tU.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public View getBackupContainerBackgroundView() {
        if (yN()) {
            return this.zJ.getBackupContainerBackgroundView();
        }
        return null;
    }

    public FrameLayout getVideoFrameLayout() {
        if (yN()) {
            return this.zJ.getVideoContainer();
        }
        return this.AC;
    }

    public void setExpressVideoListenerProxy(fzd fzdVar) {
        this.tU = fzdVar;
    }

    public void tU(final com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
        if (fzdVar == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.tU.2
            @Override // java.lang.Runnable
            public void run() {
                tU.this.zJ(fzdVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.component.adexpress.tU.kj
    public void Ry(com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE, com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
        this.f10862bi = lbE;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.jOT;
        if (vvVar != null && vvVar.eB()) {
            super.Ry(lbE, fzdVar);
            return;
        }
        if (lbE instanceof pIU) {
            pIU piu = (pIU) lbE;
            if (piu.pjf() != null) {
                piu.pjf().Ry((fzd) this);
            }
        }
        if (fzdVar != null && fzdVar.zJ()) {
            tU(fzdVar);
            this.LbE = lbE.zJ();
        }
        super.Ry(lbE, fzdVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void tU() {
        fzd fzdVar = this.tU;
        if (fzdVar != null) {
            fzdVar.tU();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void tU(int i10) {
        fzd fzdVar = this.tU;
        if (fzdVar != null) {
            fzdVar.tU(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jC.vv
    public boolean Ry(com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.jOT;
        if ((vvVar instanceof ri) && ((ri) vvVar).rN() && fzdVar.zJ() && fzdVar.tU() == 1) {
            return false;
        }
        return super.Ry(fzdVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry(String str, JSONObject jSONObject) {
        super.Ry(str, jSONObject);
        fzd fzdVar = this.tU;
        if (fzdVar != null) {
            fzdVar.Ry(str, jSONObject);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry(boolean z10) {
        fzd fzdVar = this.tU;
        if (fzdVar != null) {
            fzdVar.Ry(z10);
        }
        setSoundMute(z10);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry() {
        fzd fzdVar = this.tU;
        if (fzdVar != null) {
            fzdVar.Ry();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry(int i10) {
        fzd fzdVar = this.tU;
        if (fzdVar != null) {
            fzdVar.Ry(i10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry(int i10, com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
        fzd fzdVar2 = this.tU;
        if (fzdVar2 != null) {
            fzdVar2.Ry(i10, fzdVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public long zJ() {
        fzd fzdVar = this.tU;
        if (fzdVar != null) {
            return fzdVar.zJ();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.component.adexpress.tU.jC
    public void Ry(View view, int i10, com.bytedance.sdk.component.adexpress.zJ zJVar) {
        if (i10 != -1 && zJVar != null && i10 == 3) {
            QlQ();
        } else {
            super.Ry(view, i10, zJVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jC.vv
    public QlQ.Ry zJ(int i10) {
        com.bytedance.sdk.openadsdk.activity.KN kn2;
        QlQ.Ry zJ = super.zJ(i10);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.QlQ;
        if (ry.XXD && (kn2 = ry.Cn) != null) {
            zJ.tU = kn2.QM;
        }
        return zJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry(int i10, String str) {
        fzd fzdVar = this.tU;
        if (fzdVar != null) {
            fzdVar.Ry(i10, str);
        }
    }
}
