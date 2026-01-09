package com.inmobi.media;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
/* loaded from: classes4.dex */
public final class U0 extends Animatable2.AnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ V0 f21986a;

    public U0(V0 v02) {
        this.f21986a = v02;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        kotlin.jvm.internal.r.g(drawable, "drawable");
        super.onAnimationEnd(drawable);
        this.f21986a.e();
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        kotlin.jvm.internal.r.g(drawable, "drawable");
        super.onAnimationStart(drawable);
    }
}
