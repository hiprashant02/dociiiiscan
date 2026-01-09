package com.bytedance.sdk.openadsdk.core.jC;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.Gn;
import com.bytedance.sdk.openadsdk.core.jC.QlQ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class zJ {
    private int ISU;
    private int KN;
    private com.bytedance.sdk.component.adexpress.tU.kj LbE;
    private int QM;
    private vv QlQ;
    com.bytedance.sdk.openadsdk.core.model.vv Ry;
    private ScheduledFuture<?> jC;
    private final Context tU;
    private Ry zJ;

    /* loaded from: classes.dex */
    public static class Ry implements com.bytedance.sdk.component.adexpress.tU.LbE<View>, QlQ.tU {
        private QlQ AC;
        private final int BOt;
        private final int ISU;
        private final int KN;
        private String LbE;
        private com.bytedance.sdk.openadsdk.core.model.vv QM;
        private final Context QlQ;
        AtomicBoolean Ry = new AtomicBoolean(false);
        private com.bytedance.sdk.component.adexpress.tU.ISU fzd;
        private FrameLayout jC;
        private String jOT;

        /* renamed from: kj  reason: collision with root package name */
        private PAGExpressAdWrapperListener f10871kj;
        private com.bytedance.sdk.openadsdk.zJ.zJ tU;
        private int yN;
        private TTDislikeDialogAbstract zJ;

        public Ry(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, int i10, int i11, String str, int i12) {
            this.jOT = str;
            if (vvVar != null && vvVar.eB()) {
                this.jOT = "fullscreen_interstitial_ad";
            }
            this.QlQ = context;
            this.KN = i10;
            this.ISU = i11;
            this.QM = vvVar;
            this.BOt = uV.zJ(context, 3.0f);
            this.yN = i12;
            KN();
        }

        private View ISU() {
            PAGLogoView pAGLogoView = new PAGLogoView(this.QlQ);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.QM;
            if (vvVar != null && vvVar.eB()) {
                layoutParams.leftMargin = uV.zJ(this.QlQ, 20.0f);
                layoutParams.bottomMargin = uV.zJ(this.QlQ, 20.0f);
                layoutParams.gravity = 8388691;
            } else {
                int i10 = this.BOt;
                layoutParams.topMargin = i10;
                layoutParams.leftMargin = i10;
            }
            pAGLogoView.setLayoutParams(layoutParams);
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.jC.zJ.Ry.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebsiteActivity.Ry(Ry.this.QlQ, Ry.this.QM, Ry.this.jOT);
                }
            });
            return pAGLogoView;
        }

        private void KN() {
            FrameLayout frameLayout = new FrameLayout(this.QlQ);
            this.jC = frameLayout;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(this.KN, this.ISU);
            }
            layoutParams.width = this.KN;
            layoutParams.height = this.ISU;
            layoutParams.gravity = 17;
            this.jC.setLayoutParams(layoutParams);
            QlQ jC = jC();
            this.jC.addView(jC);
            View ISU = ISU();
            this.jC.addView(ISU);
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.QM;
            if (vvVar != null && vvVar.eB()) {
                jC.setBackgroundColor(-16777216);
                jC.Ry(((Activity) this.QlQ).findViewById(com.bytedance.sdk.openadsdk.utils.fzd.rEZ), FriendlyObstructionPurpose.OTHER);
            }
            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
            jC.Ry(ISU, friendlyObstructionPurpose);
            Context context = this.QlQ;
            if (context != null && (context instanceof Activity)) {
                View findViewById = ((Activity) context).findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Vm);
                if (findViewById != null) {
                    jC.Ry(findViewById, friendlyObstructionPurpose);
                }
                View findViewById2 = ((Activity) this.QlQ).findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Yd);
                if (findViewById2 != null) {
                    jC.Ry(findViewById2, friendlyObstructionPurpose);
                }
            }
        }

        private QlQ jC() {
            QlQ tU = LbE.Ry().tU();
            this.AC = tU;
            if (tU == null) {
                this.AC = new QlQ(this.QlQ);
            }
            LbE.Ry().zJ(this.AC);
            this.AC.Ry(this.QM, this, this.jOT);
            this.AC.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return this.AC;
        }

        @Override // com.bytedance.sdk.component.adexpress.tU.LbE
        public View QlQ() {
            return this.jC;
        }

        @Override // com.bytedance.sdk.openadsdk.core.jC.QlQ.tU
        public View Ry() {
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.core.jC.QlQ.tU
        public void e_() {
            if (this.fzd != null) {
                com.bytedance.sdk.component.adexpress.tU.fzd fzdVar = new com.bytedance.sdk.component.adexpress.tU.fzd();
                fzdVar.Ry(true);
                fzdVar.Ry(uV.LbE(this.QlQ, this.KN));
                fzdVar.tU(uV.LbE(this.QlQ, this.ISU));
                this.fzd.Ry(this.jC, fzdVar);
            }
        }

        @Override // com.bytedance.sdk.component.adexpress.tU.LbE
        public int zJ() {
            return 5;
        }

        public void LbE() {
            this.jC = null;
            this.tU = null;
            this.zJ = null;
            this.fzd = null;
            this.QM = null;
            QlQ qlQ = this.AC;
            if (qlQ != null) {
                qlQ.AC();
                LbE.Ry().Ry(this.AC);
            }
            this.Ry.set(true);
        }

        @Override // com.bytedance.sdk.openadsdk.core.jC.QlQ.tU
        public View tU() {
            FrameLayout frameLayout = this.jC;
            if (frameLayout == null) {
                return null;
            }
            return (View) frameLayout.getParent();
        }

        @Override // com.bytedance.sdk.component.adexpress.tU.LbE
        public void Ry(com.bytedance.sdk.component.adexpress.tU.ISU isu) {
            com.bytedance.sdk.openadsdk.core.model.vv vvVar;
            if (this.Ry.get()) {
                return;
            }
            if (this.QlQ != null && (vvVar = this.QM) != null) {
                this.fzd = isu;
                if (TextUtils.isEmpty(vvVar.vIB())) {
                    isu.Ry(106, "dsp data is null");
                    return;
                } else {
                    this.AC.pjf();
                    return;
                }
            }
            isu.Ry(106, "material null");
        }

        public void Ry(Gn gn2) {
            if (gn2 instanceof com.bytedance.sdk.openadsdk.zJ.zJ) {
                this.tU = (com.bytedance.sdk.openadsdk.zJ.zJ) gn2;
            }
        }

        public void Ry(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
            com.bytedance.sdk.openadsdk.core.model.vv vvVar;
            if (tTDislikeDialogAbstract != null && (vvVar = this.QM) != null) {
                tTDislikeDialogAbstract.setMaterialMeta(vvVar.Cn(), this.QM.SaP());
            }
            this.zJ = tTDislikeDialogAbstract;
        }

        public void Ry(String str) {
            this.LbE = str;
        }

        @Override // com.bytedance.sdk.openadsdk.core.jC.QlQ.tU
        public void Ry(View view, int i10) {
            PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.f10871kj;
            if (pAGExpressAdWrapperListener != null) {
                pAGExpressAdWrapperListener.onAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.jC.QlQ.tU
        public void Ry(int i10, int i11) {
            com.bytedance.sdk.component.adexpress.tU.ISU isu = this.fzd;
            if (isu != null) {
                isu.Ry(i10, "render fail");
            }
        }

        public void Ry(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
            this.f10871kj = pAGExpressAdWrapperListener;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class tU implements Runnable {
        InterfaceC0238zJ Ry;

        public tU(InterfaceC0238zJ interfaceC0238zJ) {
            this.Ry = interfaceC0238zJ;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC0238zJ interfaceC0238zJ = this.Ry;
            if (interfaceC0238zJ != null) {
                interfaceC0238zJ.Ry(107, 107);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.sdk.openadsdk.core.jC.zJ$zJ  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0238zJ {
        void Ry();

        void Ry(int i10, int i11);

        void Ry(String str);

        void tU(String str);
    }

    public zJ(Context context, vv vvVar, com.bytedance.sdk.openadsdk.core.model.vv vvVar2, String str) {
        this.Ry = vvVar2;
        this.tU = context;
        this.QlQ = vvVar;
        Ry(vvVar);
        this.zJ = new Ry(context, vvVar2, this.KN, this.ISU, str, this.QM);
    }

    private void Ry(vv vvVar) {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar2 = this.Ry;
        if (vvVar2 != null && vvVar2.eB()) {
            this.KN = -1;
            this.ISU = -1;
            return;
        }
        FtF Ry2 = com.bytedance.sdk.openadsdk.core.zJ.Ry.Ry(vvVar.getExpectExpressWidth(), vvVar.getExpectExpressHeight());
        this.QM = Ry2.Ry;
        if (vvVar.getExpectExpressWidth() > 0 && vvVar.getExpectExpressHeight() > 0) {
            this.KN = uV.zJ(this.tU, vvVar.getExpectExpressWidth());
            this.ISU = uV.zJ(this.tU, vvVar.getExpectExpressHeight());
        } else {
            int zJ = uV.zJ(this.tU);
            this.KN = zJ;
            this.ISU = Float.valueOf(zJ / Ry2.tU).intValue();
        }
        int i10 = this.KN;
        if (i10 <= 0 || i10 <= uV.zJ(this.tU)) {
            return;
        }
        float zJ2 = uV.zJ(this.tU) / this.KN;
        this.KN = uV.zJ(this.tU);
        this.ISU = Float.valueOf(this.ISU * zJ2).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ() {
        try {
            ScheduledFuture<?> scheduledFuture = this.jC;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.jC.cancel(false);
            this.jC = null;
        } catch (Throwable unused) {
        }
    }

    public void tU() {
        Ry ry = this.zJ;
        if (ry != null) {
            ry.LbE();
            this.zJ = null;
        }
        zJ();
        this.LbE = null;
        this.QlQ = null;
    }

    public void Ry(com.bytedance.sdk.component.adexpress.tU.kj kjVar) {
        this.LbE = kjVar;
    }

    public void Ry() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry;
        if (vvVar != null && vvVar.eB()) {
            this.jC = qi.Ry().schedule(new tU(this.zJ.AC), com.bytedance.sdk.openadsdk.core.FtF.LbE().VgX(), TimeUnit.MILLISECONDS);
        }
        Ry ry = this.zJ;
        if (ry != null) {
            ry.Ry(new com.bytedance.sdk.component.adexpress.tU.ISU() { // from class: com.bytedance.sdk.openadsdk.core.jC.zJ.1
                @Override // com.bytedance.sdk.component.adexpress.tU.ISU
                public void Ry(View view, com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
                    if (zJ.this.QlQ == null || view == null) {
                        if (zJ.this.LbE != null) {
                            zJ.this.LbE.a_(106);
                        }
                    } else if (zJ.this.LbE != null) {
                        zJ.this.LbE.Ry(zJ.this.zJ, fzdVar);
                    }
                    zJ.this.zJ();
                }

                @Override // com.bytedance.sdk.component.adexpress.tU.ISU
                public void Ry(int i10, String str) {
                    if (zJ.this.LbE != null) {
                        zJ.this.LbE.a_(106);
                    }
                    zJ.this.zJ();
                }
            });
            View QlQ = this.zJ.QlQ();
            this.QlQ.removeView(QlQ);
            if (QlQ.getParent() != null) {
                ((ViewGroup) QlQ.getParent()).removeView(QlQ);
            }
            this.QlQ.addView(QlQ, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        com.bytedance.sdk.component.adexpress.tU.kj kjVar = this.LbE;
        if (kjVar != null) {
            kjVar.a_(106);
        }
    }

    public void Ry(Gn gn2) {
        Ry ry = this.zJ;
        if (ry != null) {
            ry.Ry(gn2);
        }
    }

    public void Ry(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        Ry ry = this.zJ;
        if (ry != null) {
            ry.Ry(tTDislikeDialogAbstract);
        }
    }

    public void Ry(String str) {
        Ry ry = this.zJ;
        if (ry != null) {
            ry.Ry(str);
        }
    }

    public void Ry(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        Ry ry = this.zJ;
        if (ry != null) {
            ry.Ry(pAGExpressAdWrapperListener);
        }
    }
}
