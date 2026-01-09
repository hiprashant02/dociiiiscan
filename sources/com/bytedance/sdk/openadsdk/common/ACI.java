package com.bytedance.sdk.openadsdk.common;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.kj;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class ACI {
    private boolean AC;
    private com.bytedance.sdk.openadsdk.core.QlQ.KN BOt;
    private final Context ISU;
    private final vv KN;
    private TextView QM;
    private final RelativeLayout QlQ;
    kj Ry;
    private ImageView jC;
    TTAdDislikeToast tU;
    final AtomicBoolean zJ = new AtomicBoolean(false);
    final AtomicBoolean LbE = new AtomicBoolean(false);
    private final int jOT = uV.zJ(com.bytedance.sdk.openadsdk.core.FtF.Ry(), 44.0f);

    public ACI(Context context, RelativeLayout relativeLayout, vv vvVar) {
        this.ISU = context;
        this.QlQ = relativeLayout;
        this.KN = vvVar;
        QlQ();
    }

    private void ISU() {
        this.tU.show(TTAdDislikeToast.getDislikeTip());
    }

    private void KN() {
        try {
            if (this.Ry == null) {
                kj kjVar = new kj(this.ISU, this.KN);
                this.Ry = kjVar;
                kjVar.setDislikeSource("landing_page");
                this.Ry.setCallback(new kj.Ry() { // from class: com.bytedance.sdk.openadsdk.common.ACI.6
                    @Override // com.bytedance.sdk.openadsdk.common.kj.Ry
                    public void Ry(View view) {
                        ACI.this.zJ.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.kj.Ry
                    public void tU(View view) {
                        ACI.this.zJ.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.kj.Ry
                    public void Ry(FilterWord filterWord) {
                        if (ACI.this.LbE.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        ACI.this.LbE.set(true);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) this.QlQ.getRootView().findViewById(16908290);
            frameLayout.addView(this.Ry);
            if (this.tU == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.ISU);
                this.tU = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th2) {
            ApmHelper.reportCustomError("initDislike error", "TTTitleNewStyleManager", th2);
        }
    }

    private void QlQ() {
        String ka2;
        this.jC = (ImageView) this.QlQ.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.sI);
        this.QM = (TextView) this.QlQ.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.FKK);
        ImageView imageView = (ImageView) this.QlQ.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.jM);
        this.BOt = (com.bytedance.sdk.openadsdk.core.QlQ.KN) this.QlQ.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.XXD);
        vv vvVar = this.KN;
        if (vvVar != null) {
            TextView textView = this.QM;
            if (TextUtils.isEmpty(vvVar.ka())) {
                ka2 = com.bytedance.sdk.component.utils.vv.Ry(this.ISU, "tt_web_title_default");
            } else {
                ka2 = this.KN.ka();
            }
            textView.setText(ka2);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.ACI.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ACI.this.LbE();
            }
        });
    }

    protected void LbE() {
        if (this.LbE.get()) {
            ISU();
            return;
        }
        if (this.Ry == null) {
            KN();
        }
        kj kjVar = this.Ry;
        if (kjVar != null) {
            kjVar.Ry();
        }
    }

    public void tU() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.QlQ.getLayoutParams();
            if (!this.AC && marginLayoutParams.topMargin == 0) {
                ValueAnimator ofInt = ValueAnimator.ofInt(0, -this.jOT);
                ofInt.setDuration(300L);
                ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.ACI.4
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        ACI.this.QlQ.setLayoutParams(marginLayoutParams);
                    }
                });
                ofInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.ACI.5
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ACI.this.AC = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        ACI.this.AC = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }
                });
                ofInt.start();
            }
        } catch (Throwable unused) {
        }
    }

    public ImageView zJ() {
        return this.jC;
    }

    public void Ry(int i10) {
        if (i10 == 100) {
            this.BOt.setVisibility(8);
            return;
        }
        this.BOt.setVisibility(0);
        this.BOt.setProgress(i10);
    }

    public void Ry() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.QlQ.getLayoutParams();
            if (this.AC) {
                return;
            }
            int i10 = marginLayoutParams.topMargin;
            int i11 = this.jOT;
            if (i10 == (-i11)) {
                ValueAnimator ofInt = ValueAnimator.ofInt(-i11, 0);
                ofInt.setDuration(300L);
                ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.ACI.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        ACI.this.QlQ.setLayoutParams(marginLayoutParams);
                    }
                });
                ofInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.ACI.3
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ACI.this.AC = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        ACI.this.AC = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }
                });
                ofInt.start();
            }
        } catch (Throwable unused) {
        }
    }
}
