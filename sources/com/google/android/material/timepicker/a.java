package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClockHandView f18072a;

    public /* synthetic */ a(ClockHandView clockHandView) {
        this.f18072a = clockHandView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ClockHandView.a(this.f18072a, valueAnimator);
    }
}
