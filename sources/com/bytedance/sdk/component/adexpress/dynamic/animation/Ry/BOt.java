package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class BOt extends LbE {
    private float KN;
    private Ry LbE;
    private float QlQ;

    /* loaded from: classes.dex */
    private class Ry {
        private View tU;

        public Ry(View view) {
            this.tU = view;
        }

        public void Ry(int i10) {
            if ("top".equals(BOt.this.tU.Ry())) {
                if (BOt.this.zJ instanceof ViewGroup) {
                    for (int i11 = 0; i11 < ((ViewGroup) BOt.this.zJ).getChildCount(); i11++) {
                        ((ViewGroup) BOt.this.zJ).getChildAt(i11).setTranslationY(i10 - BOt.this.QlQ);
                    }
                }
                BOt bOt = BOt.this;
                bOt.zJ.setTranslationY(bOt.QlQ - i10);
                return;
            }
            ViewGroup.LayoutParams layoutParams = this.tU.getLayoutParams();
            layoutParams.height = i10;
            this.tU.setLayoutParams(layoutParams);
            this.tU.requestLayout();
        }
    }

    public BOt(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        super(view, ry);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE
    List<ObjectAnimator> Ry() {
        int i10;
        String str;
        View view = this.zJ;
        if ((view instanceof ImageView) && (view.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ)) {
            this.zJ = (View) this.zJ.getParent();
        }
        this.zJ.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "alpha", 0.0f, 1.0f).setDuration((int) (this.tU.BOt() * 1000.0d));
        this.LbE = new Ry(this.zJ);
        final int i11 = this.zJ.getLayoutParams().height;
        this.QlQ = i11;
        this.KN = this.zJ.getLayoutParams().width;
        if ("left".equals(this.tU.Ry()) || "right".equals(this.tU.Ry())) {
            i10 = (int) this.KN;
            str = "width";
        } else {
            str = "height";
            i10 = i11;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.LbE, str, 0, i10).setDuration((int) (this.tU.BOt() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Ry(duration));
        arrayList.add(Ry(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.BOt.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z10) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BOt.this.LbE.Ry(i11);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z10) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        return arrayList;
    }
}
