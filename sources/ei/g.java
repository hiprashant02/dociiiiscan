package ei;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import kotlin.jvm.internal.r;
/* compiled from: SwipeDismissTouchListener.kt */
/* loaded from: classes3.dex */
public final class g implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    private final int f42101a;

    /* renamed from: b  reason: collision with root package name */
    private final int f42102b;

    /* renamed from: c  reason: collision with root package name */
    private final long f42103c;

    /* renamed from: d  reason: collision with root package name */
    private int f42104d;

    /* renamed from: e  reason: collision with root package name */
    private float f42105e;

    /* renamed from: f  reason: collision with root package name */
    private float f42106f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f42107g;

    /* renamed from: h  reason: collision with root package name */
    private int f42108h;

    /* renamed from: i  reason: collision with root package name */
    private VelocityTracker f42109i;

    /* renamed from: j  reason: collision with root package name */
    private float f42110j;

    /* renamed from: k  reason: collision with root package name */
    private final View f42111k;

    /* renamed from: l  reason: collision with root package name */
    private final a f42112l;

    /* compiled from: SwipeDismissTouchListener.kt */
    /* loaded from: classes3.dex */
    public interface a {
        void a(View view);

        void b(View view, boolean z10);

        boolean c();
    }

    /* compiled from: SwipeDismissTouchListener.kt */
    /* loaded from: classes3.dex */
    public static final class b extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MotionEvent f42114b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f42115c;

        b(MotionEvent motionEvent, View view) {
            this.f42114b = motionEvent;
            this.f42115c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            r.g(animation, "animation");
            g.this.d();
        }
    }

    /* compiled from: SwipeDismissTouchListener.kt */
    /* loaded from: classes3.dex */
    public static final class c extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup.LayoutParams f42117b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f42118c;

        c(ViewGroup.LayoutParams layoutParams, int i10) {
            this.f42117b = layoutParams;
            this.f42118c = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            r.g(animation, "animation");
            g.this.f42112l.a(g.this.f42111k);
            g.this.f42111k.setAlpha(1.0f);
            g.this.f42111k.setTranslationX(0.0f);
            this.f42117b.height = this.f42118c;
            g.this.f42111k.setLayoutParams(this.f42117b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SwipeDismissTouchListener.kt */
    /* loaded from: classes3.dex */
    public static final class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup.LayoutParams f42120b;

        d(ViewGroup.LayoutParams layoutParams) {
            this.f42120b = layoutParams;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = this.f42120b;
            r.f(valueAnimator, "valueAnimator");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue != null) {
                layoutParams.height = ((Integer) animatedValue).intValue();
                g.this.f42111k.setLayoutParams(this.f42120b);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
    }

    public g(View mView, a mCallbacks) {
        r.g(mView, "mView");
        r.g(mCallbacks, "mCallbacks");
        this.f42111k = mView;
        this.f42112l = mCallbacks;
        this.f42104d = 1;
        ViewConfiguration vc2 = ViewConfiguration.get(mView.getContext());
        r.f(vc2, "vc");
        this.f42101a = vc2.getScaledTouchSlop();
        this.f42102b = vc2.getScaledMinimumFlingVelocity() * 16;
        Context context = mView.getContext();
        r.f(context, "mView.context");
        this.f42103c = context.getResources().getInteger(17694720);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        ViewGroup.LayoutParams layoutParams = this.f42111k.getLayoutParams();
        int height = this.f42111k.getHeight();
        ValueAnimator duration = ValueAnimator.ofInt(height, 1).setDuration(this.f42103c);
        duration.addListener(new c(layoutParams, height));
        duration.addUpdateListener(new d(layoutParams));
        duration.start();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        int i11;
        r.g(view, "view");
        r.g(motionEvent, "motionEvent");
        motionEvent.offsetLocation(this.f42110j, 0.0f);
        if (this.f42104d < 2) {
            this.f42104d = this.f42111k.getWidth();
        }
        int actionMasked = motionEvent.getActionMasked();
        boolean z14 = true;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        view.performClick();
                        return false;
                    }
                    VelocityTracker velocityTracker = this.f42109i;
                    if (velocityTracker != null) {
                        this.f42111k.animate().translationX(0.0f).alpha(1.0f).setDuration(this.f42103c).setListener(null);
                        velocityTracker.recycle();
                        this.f42109i = null;
                        this.f42110j = 0.0f;
                        this.f42105e = 0.0f;
                        this.f42106f = 0.0f;
                        this.f42107g = false;
                    }
                } else {
                    VelocityTracker velocityTracker2 = this.f42109i;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                        float rawX = motionEvent.getRawX() - this.f42105e;
                        float rawY = motionEvent.getRawY() - this.f42106f;
                        if (Math.abs(rawX) > this.f42101a && Math.abs(rawY) < Math.abs(rawX) / 2) {
                            this.f42107g = true;
                            if (rawX > 0) {
                                i11 = this.f42101a;
                            } else {
                                i11 = -this.f42101a;
                            }
                            this.f42108h = i11;
                            this.f42111k.getParent().requestDisallowInterceptTouchEvent(true);
                            MotionEvent cancelEvent = MotionEvent.obtain(motionEvent);
                            r.f(cancelEvent, "cancelEvent");
                            cancelEvent.setAction((motionEvent.getActionIndex() << 8) | 3);
                            this.f42111k.onTouchEvent(cancelEvent);
                            cancelEvent.recycle();
                        }
                        if (this.f42107g) {
                            this.f42110j = rawX;
                            this.f42111k.setTranslationX(rawX - this.f42108h);
                            this.f42111k.setAlpha(Math.max(0.0f, Math.min(1.0f, 1.0f - ((Math.abs(rawX) * 2.0f) / this.f42104d))));
                            return true;
                        }
                    }
                }
            } else {
                VelocityTracker velocityTracker3 = this.f42109i;
                if (velocityTracker3 != null) {
                    float rawX2 = motionEvent.getRawX() - this.f42105e;
                    velocityTracker3.addMovement(motionEvent);
                    velocityTracker3.computeCurrentVelocity(1000);
                    float xVelocity = velocityTracker3.getXVelocity();
                    float abs = Math.abs(xVelocity);
                    float abs2 = Math.abs(velocityTracker3.getYVelocity());
                    if (Math.abs(rawX2) > this.f42104d / 2 && this.f42107g) {
                        if (rawX2 > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else if (this.f42102b <= abs && abs2 < abs && this.f42107g) {
                        float f10 = 0;
                        if (xVelocity < f10) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (rawX2 < f10) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z11 == z12) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (velocityTracker3.getXVelocity() <= f10) {
                            z14 = false;
                        }
                        z10 = z14;
                        z14 = z13;
                    } else {
                        z10 = false;
                        z14 = false;
                    }
                    if (z14) {
                        ViewPropertyAnimator animate = this.f42111k.animate();
                        if (z10) {
                            i10 = this.f42104d;
                        } else {
                            i10 = -this.f42104d;
                        }
                        animate.translationX(i10).alpha(0.0f).setDuration(this.f42103c).setListener(new b(motionEvent, view));
                    } else if (this.f42107g) {
                        this.f42111k.animate().translationX(0.0f).alpha(1.0f).setDuration(this.f42103c).setListener(null);
                        this.f42112l.b(view, false);
                    }
                    velocityTracker3.recycle();
                    this.f42109i = null;
                    this.f42110j = 0.0f;
                    this.f42105e = 0.0f;
                    this.f42106f = 0.0f;
                    this.f42107g = false;
                }
            }
            return false;
        }
        this.f42105e = motionEvent.getRawX();
        this.f42106f = motionEvent.getRawY();
        if (this.f42112l.c()) {
            VelocityTracker obtain = VelocityTracker.obtain();
            this.f42109i = obtain;
            r.d(obtain);
            obtain.addMovement(motionEvent);
        }
        this.f42112l.b(view, true);
        return false;
    }
}
