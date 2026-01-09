package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class QlQ extends LbE {
    public QlQ(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        super(view, ry);
    }

    private void LbE(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.tU.ri())).setDuration((int) (this.tU.BOt() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        list.add(Ry(duration));
    }

    private void tU(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.tU.ri())).setDuration((int) (this.tU.BOt() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.QlQ.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                QlQ.this.zJ.setTranslationY(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        list.add(Ry(duration));
    }

    private void zJ(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.tU.ri())).setDuration((int) (this.tU.BOt() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.QlQ.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                QlQ.this.zJ.setTranslationY(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        list.add(Ry(duration));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE
    List<ObjectAnimator> Ry() {
        char c10;
        ArrayList arrayList = new ArrayList();
        String eJ = this.tU.eJ();
        switch (eJ.hashCode()) {
            case 3029889:
                if (eJ.equals("both")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 3387192:
                if (eJ.equals("none")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 483313230:
                if (eJ.equals("forwards")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case 1356771568:
                if (eJ.equals("backwards")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        if (c10 == 0) {
            Ry(arrayList);
        } else if (c10 == 1) {
            LbE(arrayList);
        } else if (c10 != 2) {
            zJ(arrayList);
        } else {
            tU(arrayList);
        }
        return arrayList;
    }

    private void Ry(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.zJ, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), this.tU.ri())).setDuration(((int) (this.tU.BOt() * 1000.0d)) / 2);
        duration.setInterpolator(new LinearInterpolator());
        duration.setRepeatMode(2);
        com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry = this.tU;
        ry.KN(ry.kj() * 2);
        list.add(Ry(duration));
    }
}
