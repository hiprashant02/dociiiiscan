package com.bytedance.sdk.openadsdk.core.jC;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.yN.tU.KN;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import y3.c;
/* loaded from: classes.dex */
public class ACI extends vv implements c.a, c.d {
    int ISU;
    boolean KN;
    int LbE;
    private com.bytedance.sdk.openadsdk.Ry.tU.zJ MSB;
    boolean QlQ;
    int Ry;
    private com.bytedance.sdk.openadsdk.multipro.tU.Ry gM;
    private kj iy;
    private long kV;

    /* renamed from: qi  reason: collision with root package name */
    private long f10859qi;
    boolean tU;
    boolean zJ;

    public ACI(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, AdSlot adSlot, String str) {
        super(context, vvVar, adSlot, str, false, true);
        this.Ry = 1;
        this.tU = false;
        this.zJ = true;
        this.QlQ = true;
        this.KN = true;
        this.ISU = -1;
        ISU();
    }

    private void pjf() {
        boolean z10;
        try {
            this.gM = new com.bytedance.sdk.openadsdk.multipro.tU.Ry();
            kj kjVar = new kj(this.jC, this.jOT, this.QM, this.Gn);
            this.iy = kjVar;
            kjVar.setShouldCheckNetChange(false);
            this.iy.setControllerStatusCallBack(new KN.tU() { // from class: com.bytedance.sdk.openadsdk.core.jC.ACI.1
                @Override // com.bytedance.sdk.openadsdk.core.yN.tU.KN.tU
                public void Ry(boolean z11, long j10, long j11, long j12, boolean z12) {
                    ACI.this.gM.Ry = z11;
                    ACI.this.gM.QlQ = j10;
                    ACI.this.gM.KN = j11;
                    ACI.this.gM.ISU = j12;
                    ACI.this.gM.LbE = z12;
                }
            });
            this.iy.setVideoAdLoadListener(this);
            this.iy.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.QM)) {
                kj kjVar2 = this.iy;
                if (this.tU) {
                    z10 = this.BOt.isAutoPlay();
                } else {
                    z10 = this.zJ;
                }
                kjVar2.setIsAutoPlay(z10);
            } else if ("open_ad".equals(this.QM)) {
                this.iy.setIsAutoPlay(true);
            } else {
                this.iy.setIsAutoPlay(this.zJ);
            }
            if ("open_ad".equals(this.QM)) {
                this.iy.setIsQuiet(true);
            } else {
                boolean zJ = com.bytedance.sdk.openadsdk.core.FtF.LbE().zJ(String.valueOf(this.LbE));
                this.f10866kp = zJ;
                this.iy.setIsQuiet(zJ);
            }
            this.iy.LbE();
        } catch (Exception unused) {
            this.iy = null;
        }
    }

    private void setShowAdInteractionView(boolean z10) {
        kj kjVar = this.iy;
        if (kjVar != null) {
            kjVar.setShowAdInteractionView(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ(com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
        int i10;
        double KN = fzdVar.KN();
        double ISU = fzdVar.ISU();
        double jC = fzdVar.jC();
        double QM = fzdVar.QM();
        if ((jC != 0.0d && QM != 0.0d) || (i10 = this.ISU) == 7 || i10 == 10) {
            int zJ = uV.zJ(this.jC, (float) KN);
            int zJ2 = uV.zJ(this.jC, (float) ISU);
            int zJ3 = uV.zJ(this.jC, (float) jC);
            int zJ4 = uV.zJ(this.jC, (float) QM);
            float min = Math.min(Math.min(uV.zJ(this.jC, fzdVar.AC()), uV.zJ(this.jC, fzdVar.yN())), Math.min(uV.zJ(this.jC, fzdVar.fzd()), uV.zJ(this.jC, fzdVar.kj())));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.AC.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(zJ3, zJ4);
            }
            layoutParams.width = zJ3;
            layoutParams.height = zJ4;
            layoutParams.topMargin = zJ2;
            layoutParams.leftMargin = zJ;
            layoutParams.setMarginStart(zJ);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
            this.AC.setLayoutParams(layoutParams);
            this.AC.removeAllViews();
            if (this.iy != null) {
                int i11 = this.ISU;
                if ((i11 == 7 || i11 == 10) && (fzdVar instanceof com.bytedance.sdk.openadsdk.core.jOT.LbE.tU)) {
                    FrameLayout pjf = ((com.bytedance.sdk.openadsdk.core.jOT.LbE.tU) fzdVar).pjf();
                    if (pjf != null) {
                        pjf.removeAllViews();
                        pjf.addView(this.iy, new FrameLayout.LayoutParams(-1, -1));
                    }
                } else if (fzdVar.Ry() != null) {
                    if (this.KN) {
                        fzdVar.Ry().setTag(com.bytedance.sdk.component.adexpress.dynamic.Ry.KN, 1);
                        ((FrameLayout) fzdVar.Ry()).removeAllViews();
                        ((FrameLayout) fzdVar.Ry()).addView(this.iy, new FrameLayout.LayoutParams(-1, -1));
                        this.KN = false;
                    }
                } else {
                    this.AC.addView(this.iy);
                }
                uV.tU(this.AC, min);
                this.iy.Ry(0L, true, false);
                LbE(this.LbE);
                if (!com.bytedance.sdk.component.utils.kj.LbE(this.jC) && !this.zJ && this.QlQ) {
                    this.iy.QlQ();
                }
                if (TextUtils.equals("embeded_ad", this.QM)) {
                    return;
                }
                setShowAdInteractionView(false);
            }
        }
    }

    protected void ISU() {
        int i10;
        this.AC = new FrameLayout(this.jC);
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.jOT;
        if (vvVar != null) {
            i10 = vvVar.UMT();
        } else {
            i10 = 0;
        }
        this.LbE = i10;
        LbE(i10);
        pjf();
        addView(this.AC, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() != null) {
            getWebView().setBackgroundColor(0);
        }
    }

    void LbE(int i10) {
        int tU = com.bytedance.sdk.openadsdk.core.FtF.LbE().tU(i10);
        if (3 == tU) {
            this.tU = false;
            this.zJ = false;
        } else if (4 == tU) {
            this.tU = true;
        } else {
            int zJ = com.bytedance.sdk.component.utils.kj.zJ(com.bytedance.sdk.openadsdk.core.FtF.Ry());
            if (1 == tU) {
                this.tU = false;
                this.zJ = xD.LbE(zJ);
            } else if (2 == tU) {
                if (xD.QlQ(zJ) || xD.LbE(zJ) || xD.KN(zJ)) {
                    this.tU = false;
                    this.zJ = true;
                }
            } else if (5 == tU && (xD.LbE(zJ) || xD.KN(zJ))) {
                this.tU = false;
                this.zJ = true;
            }
        }
        if (this.zJ) {
            return;
        }
        this.Ry = 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry() {
    }

    @Override // y3.c.d
    public void d_() {
        this.QlQ = false;
        this.Ry = 2;
        com.bytedance.sdk.openadsdk.Ry.tU.zJ zJVar = this.MSB;
        if (zJVar != null) {
            zJVar.Ry(null);
        }
    }

    @Override // y3.c.d
    public void g_() {
        this.QlQ = false;
        this.yN = true;
        this.Ry = 3;
        com.bytedance.sdk.openadsdk.Ry.tU.zJ zJVar = this.MSB;
        if (zJVar != null) {
            zJVar.tU(null);
        }
    }

    protected kj getExpressVideoView() {
        return this.iy;
    }

    public com.bytedance.sdk.openadsdk.Ry.tU.zJ getVideoAdListener() {
        return this.MSB;
    }

    public c getVideoController() {
        kj kjVar = this.iy;
        if (kjVar != null) {
            return kjVar.getNativeVideoController();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.multipro.tU.Ry getVideoModel() {
        return this.gM;
    }

    @Override // y3.c.d
    public void h_() {
        this.QlQ = false;
        this.yN = false;
        this.Ry = 2;
    }

    @Override // y3.c.d
    public void i_() {
        this.QlQ = false;
        this.Ry = 5;
        com.bytedance.sdk.component.adexpress.tU.tU tUVar = this.VgX;
        if (tUVar != null && tUVar.tU() != null) {
            this.VgX.tU().onvideoComplate();
        }
        com.bytedance.sdk.openadsdk.Ry.tU.zJ zJVar = this.MSB;
        if (zJVar != null) {
            zJVar.zJ(null);
        }
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
        if (lbE instanceof com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ) {
            ((com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ) lbE).onvideoComplate();
        }
    }

    public void setVideoAdListener(com.bytedance.sdk.openadsdk.Ry.tU.zJ zJVar) {
        this.MSB = zJVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void tU() {
    }

    private void tU(final com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
        if (fzdVar == null) {
            return;
        }
        qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.ACI.2
            @Override // java.lang.Runnable
            public void run() {
                ACI.this.zJ(fzdVar);
            }
        });
    }

    private void tU(long j10, long j11) {
        int abs = (int) Math.abs(this.ACI - j10);
        int i10 = this.ACI;
        if (i10 < 0 || abs > 500 || i10 > j11 || abs >= 500 || this.f10868ri.contains(this.vv)) {
            return;
        }
        if (this.ACI > j10) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.ACI.3
                @Override // java.lang.Runnable
                public void run() {
                    ACI.this.iy.setCanInterruptVideoPlay(true);
                    ACI.this.iy.performClick();
                    ACI aci = ACI.this;
                    aci.tU(aci.ACI, aci.vv);
                }
            }, abs);
        } else {
            this.iy.setCanInterruptVideoPlay(true);
            this.iy.performClick();
            tU(this.ACI, this.vv);
        }
        this.f10868ri.add(this.vv);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.component.adexpress.tU.kj
    public void Ry(com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE, com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
        this.f10862bi = lbE;
        this.ISU = lbE.zJ();
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE2 = this.f10862bi;
        if ((lbE2 instanceof pIU) && ((pIU) lbE2).pjf() != null) {
            ((pIU) this.f10862bi).pjf().Ry((fzd) this);
        }
        if (fzdVar != null && fzdVar.zJ()) {
            tU(fzdVar);
        }
        super.Ry(lbE, fzdVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry(boolean z10) {
        kj kjVar = this.iy;
        if (kjVar != null) {
            kjVar.setIsQuiet(z10);
            setSoundMute(z10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry(int i10) {
        kj kjVar = this.iy;
        if (kjVar == null) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.NativeExpressVideoView", "onChangeVideoState,ExpressVideoView is null !!!!!!!!!!!!");
        } else if (i10 == 1) {
            kjVar.Ry(0L, true, false);
        } else if (i10 == 2 || i10 == 3) {
            kjVar.setCanInterruptVideoPlay(true);
            this.iy.performClick();
        } else if (i10 == 4) {
            kjVar.getNativeVideoController().LbE();
        } else if (i10 != 5) {
        } else {
            kjVar.Ry(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public int LbE() {
        kj kjVar;
        if (this.Ry == 3 && (kjVar = this.iy) != null) {
            kjVar.LbE();
        }
        kj kjVar2 = this.iy;
        if (kjVar2 == null || !kjVar2.getNativeVideoController().pjf()) {
            return this.Ry;
        }
        return 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void QlQ() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.component.adexpress.tU.jC
    public void Ry(View view, int i10, com.bytedance.sdk.component.adexpress.zJ zJVar) {
        if (i10 == -1 || zJVar == null) {
            return;
        }
        if (i10 == 11) {
            try {
                kj kjVar = this.iy;
                if (kjVar != null) {
                    kjVar.setCanInterruptVideoPlay(true);
                    this.iy.performClick();
                    if (this.yN) {
                        this.iy.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.wz).setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.Ry(view, i10, zJVar);
    }

    @Override // y3.c.d
    public void Ry(long j10, long j11) {
        this.QlQ = false;
        int i10 = this.Ry;
        if (i10 != 5 && i10 != 3 && j10 > this.kV) {
            this.Ry = 2;
        }
        this.kV = j10;
        this.f10859qi = j11;
        com.bytedance.sdk.component.adexpress.tU.tU tUVar = this.VgX;
        if (tUVar != null && tUVar.tU() != null) {
            this.VgX.tU().setTimeUpdate(((int) (j11 - j10)) / 1000);
        }
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
        if (lbE instanceof com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ) {
            ((com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ) lbE).setTimeUpdate(((int) (j11 - j10)) / 1000);
        }
        tU(j10, j11);
    }

    @Override // y3.c.a
    public void Ry(int i10, int i11) {
        this.kV = this.f10859qi;
        this.Ry = 4;
        com.bytedance.sdk.openadsdk.Ry.tU.zJ zJVar = this.MSB;
        if (zJVar != null) {
            zJVar.Ry(i10, i11);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public void Ry(int i10, String str) {
        this.ACI = i10;
        this.vv = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.vv, com.bytedance.sdk.openadsdk.core.jC.fzd
    public long zJ() {
        return this.kV;
    }
}
