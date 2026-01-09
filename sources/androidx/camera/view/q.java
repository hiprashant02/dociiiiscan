package androidx.camera.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.camera.core.d1;
import androidx.camera.core.n1;
import java.util.Objects;
/* compiled from: ScreenFlashView.java */
/* loaded from: classes.dex */
public final class q extends View {

    /* renamed from: a  reason: collision with root package name */
    private Window f3557a;

    /* renamed from: b  reason: collision with root package name */
    private d1.i f3558b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScreenFlashView.java */
    /* loaded from: classes.dex */
    public class a implements d1.i {

        /* renamed from: a  reason: collision with root package name */
        private float f3559a;

        /* renamed from: b  reason: collision with root package name */
        private ValueAnimator f3560b;

        a() {
        }

        @Override // androidx.camera.core.d1.i
        public void a(long j10, final d1.j jVar) {
            n1.a("ScreenFlashView", "ScreenFlash#apply");
            this.f3559a = q.this.getBrightness();
            q.this.setBrightness(1.0f);
            ValueAnimator valueAnimator = this.f3560b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            q qVar = q.this;
            Objects.requireNonNull(jVar);
            this.f3560b = qVar.e(new Runnable() { // from class: androidx.camera.view.p
                @Override // java.lang.Runnable
                public final void run() {
                    d1.j.this.a();
                }
            });
        }

        @Override // androidx.camera.core.d1.i
        public void clear() {
            n1.a("ScreenFlashView", "ScreenFlash#clearScreenFlashUi");
            ValueAnimator valueAnimator = this.f3560b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f3560b = null;
            }
            q.this.setAlpha(0.0f);
            q.this.setBrightness(this.f3559a);
        }
    }

    public q(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ValueAnimator e(Runnable runnable) {
        n1.a("ScreenFlashView", "animateToFullOpacity");
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(getVisibilityRampUpAnimationDurationMillis());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.camera.view.o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q.this.f(valueAnimator);
            }
        });
        ofFloat.addListener(new b(runnable));
        ofFloat.start();
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(ValueAnimator valueAnimator) {
        n1.a("ScreenFlashView", "animateToFullOpacity: value = " + ((Float) valueAnimator.getAnimatedValue()).floatValue());
        setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void g(Window window) {
        a aVar;
        if (this.f3557a != window) {
            if (window == null) {
                aVar = null;
            } else {
                aVar = new a();
            }
            this.f3558b = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getBrightness() {
        Window window = this.f3557a;
        if (window == null) {
            n1.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return Float.NaN;
        }
        return window.getAttributes().screenBrightness;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f10) {
        if (this.f3557a == null) {
            n1.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        } else if (Float.isNaN(f10)) {
            n1.c("ScreenFlashView", "setBrightness: value is NaN!");
        } else {
            WindowManager.LayoutParams attributes = this.f3557a.getAttributes();
            attributes.screenBrightness = f10;
            this.f3557a.setAttributes(attributes);
            n1.a("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
        }
    }

    private void setScreenFlashUiInfo(d1.i iVar) {
        n1.a("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public d1.i getScreenFlash() {
        return this.f3558b;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public void setController(androidx.camera.view.a aVar) {
        y.l.a();
    }

    public void setScreenFlashWindow(Window window) {
        y.l.a();
        g(window);
        this.f3557a = window;
        setScreenFlashUiInfo(getScreenFlash());
    }

    public q(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public q(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public q(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        setBackgroundColor(-1);
        setAlpha(0.0f);
        setElevation(Float.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScreenFlashView.java */
    /* loaded from: classes.dex */
    public class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f3562a;

        b(Runnable runnable) {
            this.f3562a = runnable;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            n1.a("ScreenFlashView", "ScreenFlash#apply: onAnimationEnd");
            Runnable runnable = this.f3562a;
            if (runnable != null) {
                runnable.run();
            }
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
    }
}
