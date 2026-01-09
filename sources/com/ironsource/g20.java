package com.ironsource;

import android.view.View;
import android.widget.FrameLayout;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class g20 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x5 f24446a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f24447b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f24448c;

    public /* synthetic */ g20(x5 x5Var, View view, FrameLayout.LayoutParams layoutParams) {
        this.f24446a = x5Var;
        this.f24447b = view;
        this.f24448c = layoutParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x5.a(this.f24446a, this.f24447b, this.f24448c);
    }
}
