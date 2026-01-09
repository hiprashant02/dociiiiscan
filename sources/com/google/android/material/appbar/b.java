package com.google.android.material.appbar;

import android.animation.ValueAnimator;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f16732a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ kb.g f16733b;

    public /* synthetic */ b(AppBarLayout appBarLayout, kb.g gVar) {
        this.f16732a = appBarLayout;
        this.f16733b = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f16732a.p(this.f16733b, valueAnimator);
    }
}
