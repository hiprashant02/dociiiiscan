package com.ironsource;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
/* loaded from: classes4.dex */
public final class xv {

    /* renamed from: a */
    private final so f28423a;

    /* renamed from: b */
    private View f28424b;

    /* renamed from: c */
    private boolean f28425c;

    /* renamed from: d */
    private final ViewTreeObserver.OnGlobalLayoutListener f28426d;

    /* renamed from: e */
    private final ViewTreeObserver.OnWindowFocusChangeListener f28427e;

    /* renamed from: f */
    private final Rect f28428f;

    public xv(so onVisibilityChangeListener) {
        kotlin.jvm.internal.r.g(onVisibilityChangeListener, "onVisibilityChangeListener");
        this.f28423a = onVisibilityChangeListener;
        this.f28426d = new o20(this);
        this.f28427e = new p20(this);
        this.f28428f = new Rect();
    }

    private final void a() {
        boolean c10 = c();
        if (this.f28425c != c10) {
            this.f28425c = c10;
            this.f28423a.a(c10);
        }
    }

    public final void a(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        this.f28424b = view;
        view.getViewTreeObserver().addOnGlobalLayoutListener(this.f28426d);
        view.getViewTreeObserver().addOnWindowFocusChangeListener(this.f28427e);
    }

    public final void b() {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        View view = this.f28424b;
        if (view != null && (viewTreeObserver2 = view.getViewTreeObserver()) != null) {
            viewTreeObserver2.removeOnGlobalLayoutListener(this.f28426d);
        }
        View view2 = this.f28424b;
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this.f28427e);
        }
        this.f28424b = null;
    }

    public final boolean c() {
        View view = this.f28424b;
        if (view != null && view.isShown()) {
            View view2 = this.f28424b;
            if (view2 != null && view2.hasWindowFocus()) {
                View view3 = this.f28424b;
                return view3 != null && view3.getGlobalVisibleRect(this.f28428f);
            }
            return false;
        }
        return false;
    }

    public static final void a(xv this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.a();
    }

    public static final void a(xv this$0, boolean z10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.a();
    }
}
