package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.Ry.pjf;
import com.bytedance.sdk.openadsdk.core.model.FtF;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.model.yN;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class BOt {
    pjf AC;
    private final boolean ACI;
    ImageView BOt;
    View ISU;
    FrameLayout KN;
    final vv LbE;
    PAGLogoView QM;
    ImageView QlQ;
    private boolean eJ;
    View jC;
    RelativeLayout jOT;

    /* renamed from: kj  reason: collision with root package name */
    public FtF f10836kj;

    /* renamed from: kp  reason: collision with root package name */
    private zJ f10837kp;
    com.bytedance.sdk.openadsdk.core.QlQ.KN pjf;

    /* renamed from: ri  reason: collision with root package name */
    private int f10838ri;
    final Activity tU;
    private final String vv;
    protected final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry zJ;
    int Ry = 3;
    protected int yN = 0;
    protected final AtomicBoolean fzd = new AtomicBoolean(false);
    Runnable FtF = new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.BOt.2
        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView;
            try {
                vv vvVar = BOt.this.LbE;
                if ((vvVar == null || !vvVar.eB()) && (imageView = BOt.this.QlQ) != null) {
                    int[] iArr = new int[2];
                    imageView.getLocationOnScreen(iArr);
                    BOt.this.zJ.xD.Ry(iArr[0]);
                }
            } catch (Exception unused) {
            }
        }
    };

    public BOt(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        this.zJ = ry;
        this.tU = ry.f10823cm;
        this.LbE = ry.tU;
        this.vv = ry.QlQ;
        this.ACI = ry.LbE;
    }

    private void ACI() {
        RelativeLayout relativeLayout;
        zJ zJVar = (zJ) this.zJ.MC.findViewById(fzd.AC);
        this.f10837kp = zJVar;
        zJVar.Ry(this.zJ);
        this.QM = (PAGLogoView) this.zJ.MC.findViewById(520093757);
        this.BOt = (ImageView) this.zJ.MC.findViewById(fzd.HPA);
        this.QlQ = (ImageView) this.zJ.MC.findViewById(520093708);
        this.KN = (FrameLayout) this.zJ.MC.findViewById(fzd.jOT);
        this.ISU = this.zJ.MC.findViewById(fzd.FtF);
        this.jC = this.zJ.MC.findViewById(fzd.f10974il);
        this.jOT = (RelativeLayout) this.zJ.MC.findViewById(fzd.Yd);
        pjf pjfVar = this.AC;
        if (pjfVar != null && pjfVar.LbE() != null && (relativeLayout = this.jOT) != null) {
            relativeLayout.addView(this.AC.LbE(), new LinearLayout.LayoutParams(-1, -1));
            this.AC.tU();
        }
    }

    public void AC() {
        try {
            pjf pjfVar = this.AC;
            if (pjfVar != null) {
                pjfVar.zJ();
            }
            RelativeLayout relativeLayout = this.jOT;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
        } catch (Throwable unused) {
            RelativeLayout relativeLayout2 = this.jOT;
            if (relativeLayout2 != null) {
                relativeLayout2.setAlpha(0.0f);
            }
        }
    }

    public View BOt() {
        return this.QlQ;
    }

    public void FtF() {
        com.bytedance.sdk.openadsdk.core.tU.QlQ QlQ = this.zJ.f10822bi.QlQ();
        View view = this.f10837kp;
        if (view == null) {
            view = this.zJ.MC;
        }
        QlQ.onClick(view);
    }

    public void ISU() {
        if (this.BOt.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.BOt.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 11, 16);
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(11);
            this.BOt.setLayoutParams(marginLayoutParams);
        }
    }

    public FrameLayout KN() {
        return this.KN;
    }

    public void LbE() {
        uV.Ry((View) this.KN, 8);
        uV.Ry(this.ISU, 8);
        uV.Ry(this.jC, 8);
        tU(8);
        uV.Ry((View) this.QlQ, 8);
        uV.Ry((View) this.QM, 8);
        uV.Ry((View) this.jOT, 8);
        uV.Ry((View) this.BOt, 8);
    }

    public boolean QM() {
        ImageView imageView = this.QlQ;
        if (imageView == null || imageView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    void QlQ() {
        int xD = this.LbE.xD();
        this.Ry = xD;
        if (xD == -200) {
            this.Ry = com.bytedance.sdk.openadsdk.core.FtF.LbE().kj(String.valueOf(this.LbE.UMT()));
        }
        if (this.Ry != -1 || Ry()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.zJ.sI;
        if ((tUVar instanceof com.bytedance.sdk.openadsdk.component.reward.tU.LbE) || (tUVar instanceof com.bytedance.sdk.openadsdk.component.reward.tU.zJ)) {
            return;
        }
        tU(0);
    }

    protected boolean Ry() {
        return true;
    }

    public void fzd() {
        FtF ftF = this.f10836kj;
        if (ftF != null) {
            ftF.KN();
        }
        ImageView imageView = this.QlQ;
        if (imageView != null) {
            imageView.removeCallbacks(this.FtF);
        }
    }

    protected void jC() {
        zJ zJVar = this.f10837kp;
        if (zJVar == null) {
            return;
        }
        zJVar.Ry();
    }

    public View jOT() {
        return this.f10837kp;
    }

    public void kj() {
        FtF ftF = this.f10836kj;
        if (ftF != null) {
            ftF.ISU();
        }
    }

    public void pjf() {
        FtF ftF = this.f10836kj;
        if (ftF != null) {
            ftF.jC();
        }
    }

    public void tU() {
        if (this.eJ) {
            return;
        }
        this.eJ = true;
        this.f10838ri = this.zJ.FBi;
        if (Ry()) {
            pjf pjfVar = new pjf(this.zJ);
            this.AC = pjfVar;
            pjfVar.Ry();
        }
        ACI();
        Activity activity = this.tU;
        vv vvVar = this.LbE;
        String str = this.vv;
        FrameLayout frameLayout = this.KN;
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
        FtF ftF = new FtF(activity, vvVar, str, frameLayout, ry.f10830wb, ry.MC);
        this.f10836kj = ftF;
        ftF.Ry();
    }

    public void yN() {
        try {
            Activity activity = this.zJ.f10823cm;
            Animation loadAnimation = AnimationUtils.loadAnimation(activity, com.bytedance.sdk.component.utils.vv.QM(activity, "tt_fade_out"));
            if (loadAnimation != null) {
                loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.BOt.3
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        BOt.this.zJ.NpP.AC();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                this.zJ.NpP.Ry(loadAnimation);
                return;
            }
            this.zJ.NpP.AC();
        } catch (Throwable unused) {
            this.zJ.NpP.AC();
        }
    }

    public void zJ() {
        this.KN.removeAllViews();
    }

    public void zJ(int i10) {
        uV.Ry((View) this.QM, i10);
    }

    public void Ry(boolean z10) {
        int i10 = 8;
        uV.Ry((View) this.QM, pIU.zJ(this.LbE) ? 8 : 0);
        ImageView imageView = this.BOt;
        if (this.LbE.OT() && this.LbE.QM()) {
            i10 = 0;
        }
        uV.Ry((View) imageView, i10);
        tU(z10);
        if (this.ACI) {
            QlQ();
        }
    }

    public void QlQ(int i10) {
        uV.Ry((View) this.QlQ, i10);
        if (i10 == 0 && !this.zJ.BOt.get() && pIU.ISU(this.zJ.tU)) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(ry.tU, ry.QlQ, "show_close_button", (JSONObject) null, System.currentTimeMillis() - this.zJ.ZRY);
        }
    }

    public void Ry(int i10) {
        if (this.pjf == null) {
            this.pjf = new com.bytedance.sdk.openadsdk.core.QlQ.KN(this.zJ.f10823cm);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.pjf.setLayoutParams(layoutParams);
            this.pjf.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.QM.Ry(this.zJ.f10823cm, "tt_video_loading_progress_bar"));
            this.zJ.NpP.KN().addView(this.pjf);
        }
        this.pjf.setVisibility(i10);
    }

    public void LbE(int i10) {
        int i11 = this.Ry;
        if (i11 == -1 || i10 != i11 || this.fzd.get()) {
            return;
        }
        tU(0);
        this.fzd.set(true);
        jC();
    }

    void tU(boolean z10) {
        ImageView imageView;
        int Ry;
        if (this.f10838ri != 1 && (imageView = this.QlQ) != null && z10) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (Ry = Ry("navigation_bar_height")) > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (Ry > marginLayoutParams.rightMargin) {
                    marginLayoutParams.rightMargin = Ry;
                }
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.zJ.sI;
        if ((tUVar instanceof com.bytedance.sdk.openadsdk.component.reward.tU.LbE) || (tUVar instanceof com.bytedance.sdk.openadsdk.component.reward.tU.zJ)) {
            return;
        }
        tU(0);
    }

    public void Ry(int i10, int i11) {
        FrameLayout frameLayout;
        if (this.LbE.kV() == 1 && (frameLayout = this.KN) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            int zJ = uV.zJ((Context) this.tU);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.KN.getLayoutParams();
            layoutParams.width = zJ;
            int i12 = (zJ * 9) / 16;
            layoutParams.height = i12;
            this.KN.setLayoutParams(layoutParams);
            this.yN = (uV.LbE((Context) this.tU) - i12) / 2;
            AC.Ry("TTAD.RFullVideoLayout", "NonContentAreaHeight:" + this.yN);
        }
    }

    public void tU(int i10) {
        vv vvVar = this.LbE;
        if (vvVar != null && vvVar.OT() && yN.Ry(this.LbE)) {
            uV.Ry((View) this.f10837kp, 8);
        } else {
            uV.Ry((View) this.f10837kp, i10);
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.tU.zJ zJVar, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        View view;
        View view2;
        vv vvVar;
        if (this.KN != null && (vvVar = this.LbE) != null && vvVar.qi() != null) {
            if (this.LbE.qi().KN && !FtF.tU(this.LbE)) {
                Ry((View.OnClickListener) zJVar);
                Ry(zJVar);
            } else {
                Ry(onClickListener);
            }
        }
        vv vvVar2 = this.LbE;
        if (vvVar2 != null && vvVar2.kV() == 1) {
            if (this.LbE.qi() != null && (view2 = this.ISU) != null) {
                uV.Ry(view2, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.ISU.getLayoutParams();
                layoutParams.height = this.yN;
                this.ISU.setLayoutParams(layoutParams);
                if (this.LbE.qi().tU) {
                    this.ISU.setOnClickListener(zJVar);
                    this.ISU.setOnTouchListener(onTouchListener);
                } else {
                    this.ISU.setOnClickListener(onClickListener);
                }
            }
            if (this.LbE.qi() != null && (view = this.jC) != null) {
                uV.Ry(view, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.jC.getLayoutParams();
                layoutParams2.height = this.yN;
                this.jC.setLayoutParams(layoutParams2);
                if (this.LbE.qi().LbE) {
                    this.jC.setOnClickListener(zJVar);
                    this.jC.setOnTouchListener(onTouchListener);
                } else {
                    this.jC.setOnClickListener(onClickListener);
                }
            }
        }
        PAGLogoView pAGLogoView = this.QM;
        if (pAGLogoView != null) {
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.BOt.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    try {
                        BOt bOt = BOt.this;
                        TTWebsiteActivity.Ry(bOt.tU, bOt.LbE, bOt.vv);
                    } catch (Throwable th2) {
                        AC.Ry("TTAD.RFullVideoLayout", th2.getMessage());
                    }
                }
            });
        }
        ImageView imageView = this.BOt;
        if (imageView != null) {
            imageView.setClickable(true);
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry((int) uV.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), 14.0f, true), this.BOt, this.zJ.tU);
        }
    }

    private int Ry(String str) {
        Resources resources = this.tU.getResources();
        if (resources != null) {
            return resources.getDimensionPixelSize(resources.getIdentifier(str, "dimen", "android"));
        }
        return 0;
    }

    public void Ry(View.OnClickListener onClickListener) {
        uV.Ry(this.KN, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    private void Ry(com.bytedance.sdk.openadsdk.core.tU.zJ zJVar) {
        uV.Ry((View) this.KN, (View.OnTouchListener) zJVar, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public void Ry(float f10) {
        uV.Ry(this.QlQ, f10);
    }

    public void Ry(Animation animation) {
        RelativeLayout relativeLayout = this.jOT;
        if (relativeLayout != null) {
            relativeLayout.startAnimation(animation);
        }
    }

    public void Ry(int i10, com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
        FtF ftF = this.f10836kj;
        if (ftF != null) {
            ftF.Ry(i10, fzdVar);
        }
    }
}
