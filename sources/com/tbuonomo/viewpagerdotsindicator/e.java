package com.tbuonomo.viewpagerdotsindicator;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DotsIndicator f40708a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f40709b;

    public /* synthetic */ e(DotsIndicator dotsIndicator, int i10) {
        this.f40708a = dotsIndicator;
        this.f40709b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DotsIndicator.u(this.f40708a, this.f40709b, view);
    }
}
