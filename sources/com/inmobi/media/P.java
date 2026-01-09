package com.inmobi.media;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.widget.RelativeLayout;
import java.util.Objects;
/* loaded from: classes4.dex */
public abstract class P {

    /* renamed from: a  reason: collision with root package name */
    public final RelativeLayout f21797a;

    /* renamed from: b  reason: collision with root package name */
    public I9 f21798b;

    /* renamed from: c  reason: collision with root package name */
    public float f21799c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f21800d;

    public P(RelativeLayout adBackgroundView) {
        kotlin.jvm.internal.r.g(adBackgroundView, "adBackgroundView");
        this.f21797a = adBackgroundView;
        this.f21798b = J9.a(N3.g());
        this.f21799c = 1.0f;
    }

    public abstract void a();

    public void a(I9 orientation) {
        kotlin.jvm.internal.r.g(orientation, "orientation");
        this.f21798b = orientation;
    }

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public final void e() {
        M3 m32;
        M3 m33;
        int b10;
        RelativeLayout.LayoutParams layoutParams;
        int b11;
        if (this.f21799c == 1.0f) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(10);
            this.f21797a.setLayoutParams(layoutParams2);
            return;
        }
        if (this.f21800d) {
            O3 o32 = N3.f21744a;
            Context context = this.f21797a.getContext();
            kotlin.jvm.internal.r.f(context, "getContext(...)");
            kotlin.jvm.internal.r.g(context, "context");
            Display a10 = N3.a(context);
            if (a10 == null) {
                m33 = N3.f21745b;
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                a10.getRealMetrics(displayMetrics);
                m32 = new M3(displayMetrics.widthPixels, displayMetrics.heightPixels);
                m33 = m32;
            }
        } else {
            O3 o33 = N3.f21744a;
            Context context2 = this.f21797a.getContext();
            kotlin.jvm.internal.r.f(context2, "getContext(...)");
            kotlin.jvm.internal.r.g(context2, "context");
            Display a11 = N3.a(context2);
            if (a11 == null) {
                m33 = N3.f21745b;
            } else {
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                a11.getMetrics(displayMetrics2);
                m32 = new M3(displayMetrics2.widthPixels, displayMetrics2.heightPixels);
                m33 = m32;
            }
        }
        Objects.toString(this.f21798b);
        if (J9.b(this.f21798b)) {
            b11 = lk.c.b(m33.f21697a * this.f21799c);
            layoutParams = new RelativeLayout.LayoutParams(b11, -1);
            layoutParams.addRule(9);
        } else {
            b10 = lk.c.b(m33.f21698b * this.f21799c);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, b10);
            layoutParams3.addRule(10);
            layoutParams = layoutParams3;
        }
        this.f21797a.setLayoutParams(layoutParams);
    }

    public abstract void f();

    public abstract void g();
}
