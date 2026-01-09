package com.inmobi.media;

import android.widget.RelativeLayout;
/* loaded from: classes4.dex */
public final class T4 extends Md {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RelativeLayout.LayoutParams f21976a;

    public T4(RelativeLayout.LayoutParams layoutParams) {
        this.f21976a = layoutParams;
    }

    @Override // com.inmobi.media.Md
    public final void a(I9 orientation, Od finalInsets) {
        kotlin.jvm.internal.r.g(orientation, "orientation");
        kotlin.jvm.internal.r.g(finalInsets, "finalInsets");
        AbstractC1152y2.a(finalInsets, this.f21976a, orientation);
    }
}
