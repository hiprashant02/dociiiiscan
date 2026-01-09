package com.google.android.material.appbar;

import android.view.KeyEvent;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class c implements View.OnUnhandledKeyEventListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f16734a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f16735b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f16736c;

    public /* synthetic */ c(AppBarLayout.BaseBehavior baseBehavior, View view, AppBarLayout appBarLayout) {
        this.f16734a = baseBehavior;
        this.f16735b = view;
        this.f16736c = appBarLayout;
    }

    @Override // android.view.View.OnUnhandledKeyEventListener
    public final boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent) {
        return AppBarLayout.BaseBehavior.l(this.f16734a, this.f16735b, this.f16736c, view, keyEvent);
    }
}
