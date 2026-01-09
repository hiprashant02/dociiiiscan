package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.inmobi.media.Q3;
/* loaded from: classes4.dex */
public final class Q3 extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f21897a;

    /* renamed from: b  reason: collision with root package name */
    public int f21898b;

    /* renamed from: c  reason: collision with root package name */
    public Y3 f21899c;

    /* renamed from: d  reason: collision with root package name */
    public T3 f21900d;

    /* renamed from: e  reason: collision with root package name */
    public Vc f21901e;

    /* renamed from: f  reason: collision with root package name */
    public InterfaceC0879f5 f21902f;

    /* renamed from: g  reason: collision with root package name */
    public Pd f21903g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q3(Activity activity) {
        super(activity);
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f21897a = activity;
        this.f21898b = -1;
    }

    public final void a(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        kotlin.jvm.internal.r.f(context, "getContext(...)");
        C1083t3 c1083t3 = new C1083t3(context, (byte) 4, this.f21902f);
        c1083t3.setId(65503);
        c1083t3.setOnTouchListener(new View.OnTouchListener() { // from class: af.p2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return Q3.a(Q3.this, view, motionEvent);
            }
        });
        linearLayout.addView(c1083t3, layoutParams);
    }

    public final void b(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        kotlin.jvm.internal.r.f(context, "getContext(...)");
        C1083t3 c1083t3 = new C1083t3(context, (byte) 2, this.f21902f);
        c1083t3.setId(65516);
        c1083t3.setOnTouchListener(new View.OnTouchListener() { // from class: af.o2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return Q3.b(Q3.this, view, motionEvent);
            }
        });
        linearLayout.addView(c1083t3, layoutParams);
    }

    public final void c(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        kotlin.jvm.internal.r.f(context, "getContext(...)");
        C1083t3 c1083t3 = new C1083t3(context, (byte) 6, this.f21902f);
        c1083t3.setId(1048283);
        c1083t3.setOnTouchListener(new View.OnTouchListener() { // from class: af.n2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return Q3.c(Q3.this, view, motionEvent);
            }
        });
        linearLayout.addView(c1083t3, layoutParams);
    }

    public final void d(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        kotlin.jvm.internal.r.f(context, "getContext(...)");
        C1083t3 c1083t3 = new C1083t3(context, (byte) 3, this.f21902f);
        c1083t3.setId(65502);
        c1083t3.setOnTouchListener(new View.OnTouchListener() { // from class: af.m2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return Q3.d(Q3.this, view, motionEvent);
            }
        });
        linearLayout.addView(c1083t3, layoutParams);
    }

    public final Vc getUserLeftApplicationListener() {
        return this.f21901e;
    }

    public final void setEmbeddedBrowserUpdateListener(T3 browserUpdateListener) {
        kotlin.jvm.internal.r.g(browserUpdateListener, "browserUpdateListener");
        this.f21900d = browserUpdateListener;
    }

    public final void setLogger(InterfaceC0879f5 logger) {
        kotlin.jvm.internal.r.g(logger, "logger");
        this.f21902f = logger;
    }

    public final void setUserLeftApplicationListener(Vc vc2) {
        this.f21901e = vc2;
    }

    public static final boolean a(Q3 this$0, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        Y3 y32 = this$0.f21899c;
        if (y32 == null) {
            T3 t32 = this$0.f21900d;
            if (t32 != null) {
                P4.a(((O4) t32).f21784a);
            }
            return true;
        } else if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            if (y32.canGoBack()) {
                y32.goBack();
            } else {
                T3 t33 = this$0.f21900d;
                if (t33 != null) {
                    P4.a(((O4) t33).f21784a);
                }
            }
            return true;
        } else {
            if (motionEvent.getAction() == 0) {
                view.setBackgroundColor(-16711681);
            }
            return true;
        }
    }

    public static final boolean b(Q3 this$0, View view, MotionEvent motionEvent) {
        U3 u32;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Y3 y32 = this$0.f21899c;
            if (y32 != null && (u32 = y32.f22101g) != null) {
                U3.a(u32, 5, true, null, 12);
            }
            T3 t32 = this$0.f21900d;
            if (t32 != null) {
                P4.a(((O4) t32).f21784a);
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean c(Q3 this$0, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        Y3 y32 = this$0.f21899c;
        if (y32 == null) {
            return true;
        }
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            if (y32.canGoForward()) {
                y32.goForward();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean d(Q3 this$0, View view, MotionEvent motionEvent) {
        U3 u32;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Y3 y32 = this$0.f21899c;
            if (y32 != null && (u32 = y32.f22101g) != null) {
                U3.a(u32, 6, true, null, 12);
            }
            Y3 y33 = this$0.f21899c;
            if (y33 != null) {
                y33.reload();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }
}
