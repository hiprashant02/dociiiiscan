package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateGeoLocationQRCodeLayout f15377a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15378b;

    public /* synthetic */ o(CreateGeoLocationQRCodeLayout createGeoLocationQRCodeLayout, View view) {
        this.f15377a = createGeoLocationQRCodeLayout;
        this.f15378b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15377a.lambda$addListenerToView$2(this.f15378b, view, z10);
    }
}
