package com.google.android.material.appbar;

import android.animation.ValueAnimator;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f16730a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ kb.g f16731b;

    public /* synthetic */ a(AppBarLayout appBarLayout, kb.g gVar) {
        this.f16730a = appBarLayout;
        this.f16731b = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f16730a.o(this.f16731b, valueAnimator);
    }
}
