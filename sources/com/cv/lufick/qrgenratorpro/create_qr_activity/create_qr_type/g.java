package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateCalenderQRCodeLayout f15352a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15353b;

    public /* synthetic */ g(CreateCalenderQRCodeLayout createCalenderQRCodeLayout, View view) {
        this.f15352a = createCalenderQRCodeLayout;
        this.f15353b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15352a.lambda$addListenerToViews$4(this.f15353b, view, z10);
    }
}
