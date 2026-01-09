package it.sephiroth.android.library.xtooltip;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import gp.a;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: TooltipOverlayDrawable.kt */
/* loaded from: classes5.dex */
public final class TooltipOverlayDrawable extends Drawable {
    public static final float ALPHA_MAX = 255.0f;
    public static final Companion Companion = new Companion(null);
    public static final double FADEIN_DURATION = 0.3d;
    public static final double FADEOUT_START_DELAY = 0.55d;
    public static final double SECOND_ANIM_START_DELAY = 0.25d;
    private float innerRadius;
    private long mDuration;
    private final ValueAnimator mFirstAnimator;
    private final AnimatorSet mFirstAnimatorSet;
    private final int mInnerAlpha;
    private final Paint mInnerPaint;
    private final int mOuterAlpha;
    private final Paint mOuterPaint;
    private float mOuterRadius;
    private int mRepeatCount;
    private int mRepeatIndex;
    private final ValueAnimator mSecondAnimator;
    private final AnimatorSet mSecondAnimatorSet;
    private boolean mStarted;

    /* compiled from: TooltipOverlayDrawable.kt */
    /* renamed from: it.sephiroth.android.library.xtooltip.TooltipOverlayDrawable$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends AnimatorListenerAdapter {
        private boolean cancelled;

        AnonymousClass1() {
        }

        public final boolean getCancelled() {
            return this.cancelled;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            r.h(animation, "animation");
            super.onAnimationCancel(animation);
            this.cancelled = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            r.h(animation, "animation");
            if (!this.cancelled && TooltipOverlayDrawable.this.isVisible()) {
                TooltipOverlayDrawable tooltipOverlayDrawable = TooltipOverlayDrawable.this;
                tooltipOverlayDrawable.mRepeatIndex++;
                if (tooltipOverlayDrawable.mRepeatIndex < TooltipOverlayDrawable.this.mRepeatCount) {
                    TooltipOverlayDrawable.this.mFirstAnimatorSet.start();
                }
            }
        }

        public final void setCancelled(boolean z10) {
            this.cancelled = z10;
        }
    }

    /* compiled from: TooltipOverlayDrawable.kt */
    /* renamed from: it.sephiroth.android.library.xtooltip.TooltipOverlayDrawable$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends AnimatorListenerAdapter {
        private boolean cancelled;

        AnonymousClass2() {
        }

        public final boolean getCancelled() {
            return this.cancelled;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            r.h(animation, "animation");
            super.onAnimationCancel(animation);
            this.cancelled = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            r.h(animation, "animation");
            if (!this.cancelled && TooltipOverlayDrawable.this.isVisible() && TooltipOverlayDrawable.this.mRepeatIndex < TooltipOverlayDrawable.this.mRepeatCount) {
                TooltipOverlayDrawable.this.mSecondAnimatorSet.setStartDelay(0L);
                TooltipOverlayDrawable.this.mSecondAnimatorSet.start();
            }
        }

        public final void setCancelled(boolean z10) {
            this.cancelled = z10;
        }
    }

    /* compiled from: TooltipOverlayDrawable.kt */
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(j jVar) {
            this();
        }
    }

    public TooltipOverlayDrawable(Context context, int i10) {
        r.h(context, "context");
        Paint paint = new Paint(1);
        this.mOuterPaint = paint;
        Paint paint2 = new Paint(1);
        this.mInnerPaint = paint2;
        this.mRepeatCount = 1;
        this.mDuration = 400L;
        paint.setStyle(Paint.Style.FILL);
        paint2.setStyle(Paint.Style.FILL);
        TypedArray array = context.getTheme().obtainStyledAttributes(i10, R.styleable.TooltipOverlay);
        r.c(array, "array");
        int indexCount = array.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = array.getIndex(i11);
            if (index == R.styleable.TooltipOverlay_android_color) {
                int color = array.getColor(index, 0);
                this.mOuterPaint.setColor(color);
                this.mInnerPaint.setColor(color);
            } else if (index == R.styleable.TooltipOverlay_ttlm_repeatCount) {
                this.mRepeatCount = array.getInt(index, 1);
            } else if (index == R.styleable.TooltipOverlay_android_alpha) {
                int i12 = (int) (array.getFloat(index, this.mInnerPaint.getAlpha() / 255.0f) * ((float) LoaderCallbackInterface.INIT_FAILED));
                this.mInnerPaint.setAlpha(i12);
                this.mOuterPaint.setAlpha(i12);
            } else if (index == R.styleable.TooltipOverlay_ttlm_duration) {
                this.mDuration = array.getInt(index, 400);
            }
        }
        array.recycle();
        int outerAlpha = getOuterAlpha();
        this.mOuterAlpha = outerAlpha;
        int innerAlpha = getInnerAlpha();
        this.mInnerAlpha = innerAlpha;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "outerAlpha", 0, outerAlpha);
        r.c(ofInt, "ObjectAnimator.ofInt(thi…erAlpha\", 0, mOuterAlpha)");
        ofInt.setDuration((long) (this.mDuration * 0.3d));
        ObjectAnimator ofInt2 = ObjectAnimator.ofInt(this, "outerAlpha", outerAlpha, 0, 0);
        r.c(ofInt2, "ObjectAnimator.ofInt(thi…lpha\", mOuterAlpha, 0, 0)");
        ofInt2.setStartDelay((long) (this.mDuration * 0.55d));
        ofInt2.setDuration((long) (this.mDuration * 0.44999999999999996d));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "outerRadius", 0.0f, 1.0f);
        r.c(ofFloat, "ObjectAnimator.ofFloat(t…s, \"outerRadius\", 0f, 1f)");
        this.mFirstAnimator = ofFloat;
        ofFloat.setDuration(this.mDuration);
        AnimatorSet animatorSet = new AnimatorSet();
        this.mFirstAnimatorSet = animatorSet;
        animatorSet.playTogether(ofInt, ofFloat, ofInt2);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(this.mDuration);
        ObjectAnimator ofInt3 = ObjectAnimator.ofInt(this, "innerAlpha", 0, innerAlpha);
        r.c(ofInt3, "ObjectAnimator.ofInt(thi…erAlpha\", 0, mInnerAlpha)");
        ofInt3.setDuration((long) (this.mDuration * 0.3d));
        ObjectAnimator ofInt4 = ObjectAnimator.ofInt(this, "innerAlpha", innerAlpha, 0, 0);
        r.c(ofInt4, "ObjectAnimator.ofInt(thi…lpha\", mInnerAlpha, 0, 0)");
        ofInt4.setStartDelay((long) (this.mDuration * 0.55d));
        ofInt4.setDuration((long) (this.mDuration * 0.44999999999999996d));
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "innerRadius", 0.0f, 1.0f);
        r.c(ofFloat2, "ObjectAnimator.ofFloat(t…s, \"innerRadius\", 0f, 1f)");
        this.mSecondAnimator = ofFloat2;
        ofFloat2.setDuration(this.mDuration);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.mSecondAnimatorSet = animatorSet2;
        animatorSet2.playTogether(ofInt3, ofFloat2, ofInt4);
        animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet2.setStartDelay((long) (this.mDuration * 0.25d));
        animatorSet2.setDuration(this.mDuration);
        animatorSet.addListener(new AnonymousClass1());
        animatorSet2.addListener(new AnonymousClass2());
    }

    private final int getInnerAlpha() {
        return this.mInnerPaint.getAlpha();
    }

    private final int getOuterAlpha() {
        return this.mOuterPaint.getAlpha();
    }

    private final float getOuterRadius() {
        return this.mOuterRadius;
    }

    private final void play() {
        this.mRepeatIndex = 0;
        this.mStarted = true;
        this.mFirstAnimatorSet.start();
        this.mSecondAnimatorSet.setStartDelay((long) (this.mDuration * 0.25d));
        this.mSecondAnimatorSet.start();
    }

    private final void replay() {
        stop();
        play();
    }

    private final void setInnerAlpha(int i10) {
        this.mInnerPaint.setAlpha(i10);
        invalidateSelf();
    }

    private final void setInnerRadius(float f10) {
        this.innerRadius = f10;
        invalidateSelf();
    }

    private final void setOuterAlpha(int i10) {
        this.mOuterPaint.setAlpha(i10);
        invalidateSelf();
    }

    private final void setOuterRadius(float f10) {
        this.mOuterRadius = f10;
        invalidateSelf();
    }

    private final void stop() {
        this.mFirstAnimatorSet.cancel();
        this.mSecondAnimatorSet.cancel();
        this.mRepeatIndex = 0;
        this.mStarted = false;
        setInnerRadius(0.0f);
        setOuterRadius(0.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        r.h(canvas, "canvas");
        Rect bounds = getBounds();
        float width = bounds.width() / 2;
        float height = bounds.height() / 2;
        canvas.drawCircle(width, height, this.mOuterRadius, this.mOuterPaint);
        canvas.drawCircle(width, height, this.innerRadius, this.mInnerPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return 96;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return 96;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        r.h(bounds, "bounds");
        a.c("onBoundsChange: " + bounds, new Object[0]);
        super.onBoundsChange(bounds);
        float min = (float) (Math.min(bounds.width(), bounds.height()) / 2);
        this.mOuterRadius = min;
        this.mFirstAnimator.setFloatValues(0.0f, min);
        this.mSecondAnimator.setFloatValues(0.0f, this.mOuterRadius);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean z12;
        if (isVisible() != z10) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z10) {
            if (z11 || !this.mStarted) {
                replay();
            }
        } else {
            stop();
        }
        return z12;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
