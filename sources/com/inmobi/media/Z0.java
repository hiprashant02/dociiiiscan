package com.inmobi.media;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.media.I7;
import com.inmobi.media.Z0;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes4.dex */
public final class Z0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22178a = Z0.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f22179b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public boolean f22180c;

    public static Y0 a(ValueAnimator valueAnimator, D7 d72) {
        valueAnimator.setDuration(0L);
        valueAnimator.setStartDelay(0L);
        C1032p8 c1032p8 = d72.f21388d.f21450k;
        if (c1032p8 != null) {
            C1017o8 c1017o8 = c1032p8.f22824a;
            C1017o8 c1017o82 = c1032p8.f22825b;
            if (c1017o82 != null) {
                valueAnimator.setDuration(c1017o82.a() * 1000);
            }
            if (c1017o8 != null) {
                valueAnimator.setStartDelay(c1017o8.a() * 1000);
            }
        }
        return new Y0(valueAnimator);
    }

    public static ValueAnimator b(final View view, float f10, float f11) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f10, f11);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        final I7 i72 = layoutParams instanceof I7 ? (I7) layoutParams : null;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: af.p4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Z0.b(I7.this, view, valueAnimator);
            }
        });
        kotlin.jvm.internal.r.d(ofFloat);
        return ofFloat;
    }

    public static final void b(I7 i72, View view, ValueAnimator valueAnimator) {
        kotlin.jvm.internal.r.g(view, "$view");
        kotlin.jvm.internal.r.g(valueAnimator, "valueAnimator");
        if (i72 != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            kotlin.jvm.internal.r.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            i72.f21571b = (int) ((Float) animatedValue).floatValue();
        }
        view.setLayoutParams(i72);
        view.requestLayout();
    }

    public static ValueAnimator a(final View view, float f10, float f11) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f10, f11);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        final I7 i72 = layoutParams instanceof I7 ? (I7) layoutParams : null;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: af.o4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Z0.a(I7.this, view, valueAnimator);
            }
        });
        kotlin.jvm.internal.r.d(ofFloat);
        return ofFloat;
    }

    public static final void a(I7 i72, View view, ValueAnimator valueAnimator) {
        kotlin.jvm.internal.r.g(view, "$view");
        kotlin.jvm.internal.r.g(valueAnimator, "valueAnimator");
        if (i72 != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            kotlin.jvm.internal.r.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            i72.f21570a = (int) ((Float) animatedValue).floatValue();
        }
        view.setLayoutParams(i72);
        view.requestLayout();
    }

    public final void a(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Y0 y02 = (Y0) it2.next();
            if (!y02.f22094c) {
                ValueAnimator valueAnimator = y02.f22092a;
                kotlin.jvm.internal.r.e(valueAnimator, "null cannot be cast to non-null type android.animation.ValueAnimator");
                valueAnimator.setCurrentPlayTime(y02.f22093b);
                valueAnimator.start();
            }
            if (!this.f22179b.contains(y02)) {
                this.f22179b.add(y02);
            }
        }
    }

    public final void a() {
        if (this.f22180c) {
            this.f22180c = false;
            Iterator it2 = this.f22179b.iterator();
            while (it2.hasNext()) {
                Y0 y02 = (Y0) it2.next();
                ValueAnimator valueAnimator = y02.f22092a;
                kotlin.jvm.internal.r.e(valueAnimator, "null cannot be cast to non-null type android.animation.ValueAnimator");
                y02.f22093b = valueAnimator.getCurrentPlayTime();
                if (valueAnimator.getAnimatedFraction() == 1.0d) {
                    y02.f22094c = true;
                }
                valueAnimator.cancel();
            }
        }
    }
}
