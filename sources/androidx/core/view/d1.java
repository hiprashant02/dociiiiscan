package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
/* compiled from: OneShotPreDrawListener.java */
/* loaded from: classes.dex */
public final class d1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    private final View f4867a;

    /* renamed from: b  reason: collision with root package name */
    private ViewTreeObserver f4868b;

    /* renamed from: c  reason: collision with root package name */
    private final Runnable f4869c;

    private d1(View view, Runnable runnable) {
        this.f4867a = view;
        this.f4868b = view.getViewTreeObserver();
        this.f4869c = runnable;
    }

    public static d1 a(View view, Runnable runnable) {
        if (view != null) {
            if (runnable != null) {
                d1 d1Var = new d1(view, runnable);
                view.getViewTreeObserver().addOnPreDrawListener(d1Var);
                view.addOnAttachStateChangeListener(d1Var);
                return d1Var;
            }
            throw new NullPointerException("runnable == null");
        }
        throw new NullPointerException("view == null");
    }

    public void b() {
        if (this.f4868b.isAlive()) {
            this.f4868b.removeOnPreDrawListener(this);
        } else {
            this.f4867a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f4867a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f4869c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f4868b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
