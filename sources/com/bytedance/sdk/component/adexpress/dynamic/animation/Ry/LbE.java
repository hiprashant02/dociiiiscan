package com.bytedance.sdk.component.adexpress.dynamic.animation.Ry;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.xD;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public abstract class LbE implements xD {
    private Set<ScheduledFuture<?>> LbE = new HashSet();
    public List<ObjectAnimator> Ry = Ry();
    com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry tU;
    public View zJ;

    /* loaded from: classes.dex */
    public class Ry implements Runnable {
        ObjectAnimator Ry;
        ScheduledFuture<?> tU;

        Ry(ObjectAnimator objectAnimator) {
            this.Ry = objectAnimator;
        }

        public void Ry(ScheduledFuture<?> scheduledFuture) {
            this.tU = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ() != null) {
                com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().zJ().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE.Ry.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Ry.this.Ry.resume();
                    }
                });
                if (this.tU != null) {
                    LbE.this.LbE.remove(this.tU);
                }
            }
        }
    }

    public LbE(View view, com.bytedance.sdk.component.adexpress.dynamic.LbE.Ry ry) {
        this.zJ = view;
        this.tU = ry;
    }

    abstract List<ObjectAnimator> Ry();

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.xD
    public void tU() {
        List<ObjectAnimator> list = this.Ry;
        if (list == null) {
            return;
        }
        for (ObjectAnimator objectAnimator : list) {
            objectAnimator.cancel();
            objectAnimator.removeAllUpdateListeners();
        }
        for (ScheduledFuture<?> scheduledFuture : this.LbE) {
            scheduledFuture.cancel(true);
        }
    }

    public void zJ() {
        List<ObjectAnimator> list = this.Ry;
        if (list == null) {
            return;
        }
        for (final ObjectAnimator objectAnimator : list) {
            objectAnimator.start();
            if (this.tU.FtF() > 0.0d) {
                objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                        objectAnimator.pause();
                        Ry ry = new Ry(objectAnimator);
                        ScheduledFuture<?> Ry2 = com.bytedance.sdk.component.adexpress.LbE.LbE.Ry(ry, (long) (LbE.this.tU.FtF() * 1000.0d), TimeUnit.MILLISECONDS);
                        ry.Ry(Ry2);
                        LbE.this.LbE.add(Ry2);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ObjectAnimator Ry(final ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay((long) (this.tU.fzd() * 1000.0d));
        if (this.tU.kj() > 0) {
            objectAnimator.setRepeatCount(this.tU.kj() - 1);
        } else {
            objectAnimator.setRepeatCount(-1);
        }
        if (!"normal".equals(this.tU.pjf())) {
            if (!"alternate".equals(this.tU.pjf()) && !"alternate-reverse".equals(this.tU.pjf())) {
                objectAnimator.setRepeatMode(1);
            } else {
                objectAnimator.setRepeatMode(2);
            }
        }
        if ("ease-in-out".equals(this.tU.yN())) {
            objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        } else if ("ease-in".equals(this.tU.pjf())) {
            objectAnimator.setInterpolator(new AccelerateInterpolator());
        } else if ("ease-out".equals(this.tU.pjf())) {
            objectAnimator.setInterpolator(new DecelerateInterpolator());
        } else {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.LbE.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator.getCurrentPlayTime() > 0) {
                    LbE.this.zJ.setVisibility(0);
                    if (LbE.this.zJ.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN) {
                        ((View) LbE.this.zJ.getParent()).setVisibility(0);
                    }
                    objectAnimator.removeAllUpdateListeners();
                }
            }
        });
        return objectAnimator;
    }
}
