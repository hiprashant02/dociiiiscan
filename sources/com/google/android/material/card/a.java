package com.google.android.material.card;

import android.animation.ValueAnimator;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f16975a;

    public /* synthetic */ a(b bVar) {
        this.f16975a = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        b.a(this.f16975a, valueAnimator);
    }
}
