package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.kj;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.widget.FtF;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.List;
/* loaded from: classes.dex */
public class Ry extends com.bytedance.sdk.openadsdk.core.jC.Ry {
    private View ACI;
    private View FtF;
    private float Ry;
    private int fzd;

    /* renamed from: kj  reason: collision with root package name */
    private int f10839kj;
    private int pjf;

    /* renamed from: ri  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.tU.QlQ f10840ri;
    private FrameLayout vv;
    private boolean yN;

    public Ry(Context context, String str) {
        super(context, str);
        this.pjf = 1;
        this.tU = context;
    }

    private void AC() {
        com.bytedance.sdk.openadsdk.yN.ISU isu = new com.bytedance.sdk.openadsdk.yN.ISU(this.tU);
        this.FtF = isu;
        tU(isu);
        LbE();
    }

    private void BOt() {
        com.bytedance.sdk.openadsdk.yN.jC jCVar = new com.bytedance.sdk.openadsdk.yN.jC(this.tU);
        this.FtF = jCVar;
        tU(jCVar);
        LbE();
    }

    private void ISU() {
        com.bytedance.sdk.openadsdk.yN.tU tUVar = new com.bytedance.sdk.openadsdk.yN.tU(this.tU);
        this.FtF = tUVar;
        tU(tUVar);
        LbE();
        KN();
    }

    private void QM() {
        com.bytedance.sdk.openadsdk.yN.KN kn2 = new com.bytedance.sdk.openadsdk.yN.KN(this.tU);
        this.FtF = kn2;
        tU(kn2);
        LbE();
        KN();
    }

    private float getHeightDp() {
        return uV.LbE(this.tU, uV.QM(this.tU));
    }

    private float getWidthDp() {
        return uV.LbE(this.tU, uV.BOt(this.tU));
    }

    private void jC() {
        com.bytedance.sdk.openadsdk.yN.LbE lbE = new com.bytedance.sdk.openadsdk.yN.LbE(this.tU);
        this.FtF = lbE;
        tU(lbE);
        LbE();
    }

    private void jOT() {
        View qlQ = new com.bytedance.sdk.openadsdk.yN.QlQ(this.tU);
        this.FtF = qlQ;
        tU(qlQ);
        this.vv = (FrameLayout) this.FtF.findViewById(fzd.RBl);
        ImageView imageView = (ImageView) this.FtF.findViewById(fzd.OT);
        TextView textView = (TextView) this.FtF.findViewById(fzd.Sp);
        View findViewById = this.FtF.findViewById(520093739);
        Ry(this.vv, imageView);
        textView.setText(getDescription());
        zJ(this.vv);
        zJ(imageView);
        zJ(textView);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.Ry.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.Ry(((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).tU, ((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).zJ, ((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).KN);
                } catch (Throwable th2) {
                    AC.Ry("FullInteractionStyleView", th2.getMessage());
                }
            }
        });
    }

    private void yN() {
        com.bytedance.sdk.openadsdk.yN.QM qm2 = new com.bytedance.sdk.openadsdk.yN.QM(this.tU);
        this.FtF = qm2;
        tU(qm2);
        LbE();
        KN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.Ry
    protected void Ry(View view, int i10, com.bytedance.sdk.openadsdk.core.model.fzd fzdVar) {
    }

    public FrameLayout getVideoContainer() {
        return this.vv;
    }

    public void setDownloadListener(com.bytedance.sdk.openadsdk.core.tU.QlQ qlQ) {
        this.f10840ri = qlQ;
    }

    public void setIsMute(boolean z10) {
        this.yN = z10;
        View view = this.ACI;
        if (view != null && (view instanceof com.bytedance.sdk.openadsdk.core.yN.tU.KN)) {
            ((com.bytedance.sdk.openadsdk.core.yN.tU.KN) view).setIsQuiet(z10);
        }
    }

    private void KN() {
        TextView textView = (TextView) this.FtF.findViewById(fzd.f10973ib);
        if (textView != null) {
            textView.setText(getDescription());
            zJ(textView);
        }
    }

    private void LbE() {
        this.vv = (FrameLayout) this.FtF.findViewById(fzd.RBl);
        ImageView imageView = (ImageView) this.FtF.findViewById(fzd.PH);
        FtF ftF = (FtF) this.FtF.findViewById(fzd.muP);
        TextView textView = (TextView) this.FtF.findViewById(fzd.np);
        TextView textView2 = (TextView) this.FtF.findViewById(fzd.GzA);
        View findViewById = this.FtF.findViewById(520093739);
        if (!TextUtils.isEmpty(this.zJ.sI())) {
            textView2.setText(this.zJ.sI());
        }
        Ry(this.vv, imageView);
        if (this.zJ.FBi() != null && !TextUtils.isEmpty(this.zJ.FBi().Ry())) {
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.zJ.FBi().Ry(), this.zJ.FBi().tU(), this.zJ.FBi().zJ(), ftF, this.zJ);
        }
        textView.setText(getTitle());
        zJ(this.vv);
        zJ(imageView);
        zJ(ftF);
        zJ(textView);
        zJ(textView2);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.Ry.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.Ry(((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).tU, ((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).zJ, ((com.bytedance.sdk.openadsdk.core.jC.Ry) Ry.this).KN);
                } catch (Throwable th2) {
                    AC.Ry("FullInteractionStyleView", th2.getMessage());
                }
            }
        });
    }

    private void QlQ() {
        com.bytedance.sdk.openadsdk.yN.zJ zJVar = new com.bytedance.sdk.openadsdk.yN.zJ(this.tU);
        this.FtF = zJVar;
        tU(zJVar);
        LbE();
        KN();
    }

    private void tU() {
        this.ISU = uV.zJ(this.tU, this.fzd);
        this.jC = uV.zJ(this.tU, this.f10839kj);
        int i10 = (int) (this.Ry * 1000.0f);
        if (this.pjf == 1) {
            if (i10 == 666) {
                QlQ();
            } else if (i10 == 1000) {
                zJ();
            } else if (i10 == 1500) {
                jOT();
            } else if (i10 != 1777) {
                Ry(0.562f);
                AC();
            } else {
                yN();
            }
        } else if (i10 == 562) {
            QM();
        } else if (i10 == 666) {
            ISU();
        } else if (i10 == 1000) {
            zJ();
        } else if (i10 != 1500) {
            Ry(1.777f);
            BOt();
        } else {
            jC();
        }
    }

    private void zJ() {
        com.bytedance.sdk.openadsdk.yN.Ry ry = new com.bytedance.sdk.openadsdk.yN.Ry(this.tU);
        this.FtF = ry;
        tU(ry);
        LbE();
        KN();
    }

    public void Ry(vv vvVar, float f10, int i10, int i11, int i12) {
        this.Ry = f10;
        this.pjf = i10;
        this.zJ = vvVar;
        this.KN = "fullscreen_interstitial_ad";
        this.fzd = i11;
        this.f10839kj = i12;
        Ry(this.QM);
        tU();
    }

    private void zJ(View view) {
        if (view == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.tU.Ry ry = this.f10840ri;
        if (ry == null) {
            Context context = this.tU;
            vv vvVar = this.zJ;
            String str = this.KN;
            ry = new com.bytedance.sdk.openadsdk.core.tU.Ry(context, vvVar, str, xD.Ry(str));
            ry.Ry(Ry(this.zJ, this.tU));
        }
        view.setOnTouchListener(ry);
        view.setOnClickListener(ry);
    }

    private void Ry(FrameLayout frameLayout, ImageView imageView) {
        vv vvVar = this.zJ;
        if (vvVar == null) {
            return;
        }
        boolean QlQ = vv.QlQ(vvVar);
        if (this.zJ.Jl() != null && QlQ) {
            uV.Ry((View) imageView, 8);
            uV.Ry((View) frameLayout, 0);
            return;
        }
        Ry(imageView);
        uV.Ry((View) imageView, 0);
        uV.Ry((View) frameLayout, 8);
    }

    private void tU(View view) {
        if (view.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            view.setLayoutParams(layoutParams);
            layoutParams.gravity = 17;
            addView(view);
        }
    }

    private void Ry(ImageView imageView) {
        List<kj> fEc;
        kj kjVar;
        vv vvVar = this.zJ;
        if (vvVar == null || (fEc = vvVar.fEc()) == null || fEc.size() <= 0 || (kjVar = fEc.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.QM.LbE.Ry(kjVar).zJ(2).Ry(com.bytedance.sdk.openadsdk.QM.zJ.Ry(this.zJ, kjVar.Ry(), imageView));
    }

    public View getInteractionStyleRootView() {
        return this;
    }

    private com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN Ry(vv vvVar, Context context) {
        if (vvVar != null && vvVar.HVo() == 4) {
            return new com.bytedance.sdk.openadsdk.ACI.Ry.Ry.LbE(context, vvVar, this.KN);
        }
        return null;
    }

    private void Ry(float f10) {
        float min;
        float max;
        int max2;
        int i10;
        int i11;
        float heightDp = getHeightDp();
        float widthDp = getWidthDp();
        if (this.pjf == 2) {
            min = Math.max(heightDp, widthDp);
            max = Math.min(heightDp, widthDp);
        } else {
            min = Math.min(heightDp, widthDp);
            max = Math.max(heightDp, widthDp);
        }
        if (this.pjf != 2 && uV.zJ((Activity) this.tU)) {
            max -= uV.LbE(this.tU, uV.Ry());
        }
        int i12 = 20;
        if (this.pjf != 2) {
            if (f10 != 0.0f && f10 != 100.0f) {
                i11 = (int) Math.max((max - (((min - 20.0f) - 20.0f) / f10)) / 2.0f, 0.0f);
                max2 = 20;
                i10 = 20;
                i12 = i11;
            }
            i12 = 0;
            i11 = 0;
            max2 = 0;
            i10 = 0;
        } else {
            if (f10 != 0.0f && f10 != 100.0f) {
                max2 = (int) Math.max((min - (((max - 20.0f) - 20.0f) * f10)) / 2.0f, 0.0f);
                i10 = max2;
                i11 = 20;
            }
            i12 = 0;
            i11 = 0;
            max2 = 0;
            i10 = 0;
        }
        ((Activity) this.tU).getWindow().getDecorView().setPadding(uV.zJ(this.tU, max2), uV.zJ(this.tU, i12), uV.zJ(this.tU, i10), uV.zJ(this.tU, i11));
    }
}
