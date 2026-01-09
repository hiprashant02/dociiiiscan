package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import com.inmobi.media.C1125w3;
import java.lang.ref.WeakReference;
/* renamed from: com.inmobi.media.w3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1125w3 extends yd {

    /* renamed from: n  reason: collision with root package name */
    public final InterfaceC0879f5 f23066n;

    /* renamed from: o  reason: collision with root package name */
    public final String f23067o;

    /* renamed from: p  reason: collision with root package name */
    public final ViewTreeObserver.OnPreDrawListener f23068p;

    /* renamed from: q  reason: collision with root package name */
    public final WeakReference f23069q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1125w3(sd visibilityChecker, Activity activity, InterfaceC0879f5 interfaceC0879f5) {
        super(visibilityChecker, (byte) 1, interfaceC0879f5);
        kotlin.jvm.internal.r.g(visibilityChecker, "visibilityChecker");
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f23066n = interfaceC0879f5;
        String TAG = C1125w3.class.getSimpleName();
        this.f23067o = TAG;
        View decorView = activity.getWindow().getDecorView();
        kotlin.jvm.internal.r.f(decorView, "getDecorView(...)");
        this.f23069q = new WeakReference(decorView);
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: af.m7
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    return C1125w3.a(C1125w3.this);
                }
            };
            this.f23068p = onPreDrawListener;
            viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
        } else if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).b(TAG, "Visibility Tracker was unable to track views because the  root view tree observer was not alive");
        }
    }

    public static final boolean a(C1125w3 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.g();
        return true;
    }

    @Override // com.inmobi.media.yd
    public final void b() {
        InterfaceC0879f5 interfaceC0879f5 = this.f23066n;
        if (interfaceC0879f5 != null) {
            String TAG = this.f23067o;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "unregisterPreDrawListener");
        }
        View view = (View) this.f23069q.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f23068p);
            }
        }
        super.b();
    }

    @Override // com.inmobi.media.yd
    public final int c() {
        return 100;
    }

    @Override // com.inmobi.media.yd
    public final void e() {
        InterfaceC0879f5 interfaceC0879f5 = this.f23066n;
        if (interfaceC0879f5 != null) {
            String TAG = this.f23067o;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "pause");
        }
        if (!this.f23146i.get()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f23066n;
            if (interfaceC0879f52 != null) {
                String TAG2 = this.f23067o;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).c(TAG2, "unregisterPreDrawListener");
            }
            View view = (View) this.f23069q.get();
            if (view != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this.f23068p);
                }
            }
            super.e();
        }
    }

    @Override // com.inmobi.media.yd
    public final void f() {
        InterfaceC0879f5 interfaceC0879f5 = this.f23066n;
        if (interfaceC0879f5 != null) {
            String TAG = this.f23067o;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "resume");
        }
        if (this.f23146i.get()) {
            View view = (View) this.f23069q.get();
            if (view != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnPreDrawListener(this.f23068p);
                } else {
                    InterfaceC0879f5 interfaceC0879f52 = this.f23066n;
                    if (interfaceC0879f52 != null) {
                        String TAG2 = this.f23067o;
                        kotlin.jvm.internal.r.f(TAG2, "TAG");
                        ((C0894g5) interfaceC0879f52).b(TAG2, "Visibility Tracker was unable to track views because the root view tree observer was not alive");
                    }
                }
            }
            super.f();
        }
    }

    @Override // com.inmobi.media.yd
    public final void d() {
    }
}
