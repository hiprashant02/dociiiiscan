package com.google.android.material.appbar;

import android.view.KeyEvent;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class d implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f16737a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f16738b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f16739c;

    public /* synthetic */ d(AppBarLayout.BaseBehavior baseBehavior, View view, AppBarLayout appBarLayout) {
        this.f16737a = baseBehavior;
        this.f16738b = view;
        this.f16739c = appBarLayout;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        boolean G;
        G = this.f16737a.G(this.f16738b, this.f16739c, view, i10, keyEvent);
        return G;
    }
}
