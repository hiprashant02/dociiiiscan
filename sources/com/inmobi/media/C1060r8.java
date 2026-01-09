package com.inmobi.media;

import android.animation.ValueAnimator;
import java.lang.ref.WeakReference;
/* renamed from: com.inmobi.media.r8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1060r8 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f22893a;

    public C1060r8(C1088t8 view) {
        kotlin.jvm.internal.r.g(view, "view");
        this.f22893a = new WeakReference(view);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.r.g(animation, "animation");
        C1088t8 c1088t8 = (C1088t8) this.f22893a.get();
        if (c1088t8 == null) {
            return;
        }
        int visibility = c1088t8.getVisibility();
        if (visibility != 4 && visibility != 8) {
            Object animatedValue = animation.getAnimatedValue();
            kotlin.jvm.internal.r.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            c1088t8.f22978l = 360 * ((Float) animatedValue).floatValue();
            c1088t8.invalidate();
            return;
        }
        Object animatedValue2 = animation.getAnimatedValue();
        kotlin.jvm.internal.r.e(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue2).floatValue() >= 1.0d) {
            c1088t8.a();
        }
    }
}
