package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateCalenderQRCodeLayout f15349a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15350b;

    public /* synthetic */ f(CreateCalenderQRCodeLayout createCalenderQRCodeLayout, View view) {
        this.f15349a = createCalenderQRCodeLayout;
        this.f15350b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15349a.lambda$addListenerToViews$3(this.f15350b, view, z10);
    }
}
