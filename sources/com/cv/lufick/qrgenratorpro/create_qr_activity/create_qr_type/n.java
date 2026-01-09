package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateGeoLocationQRCodeLayout f15374a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15375b;

    public /* synthetic */ n(CreateGeoLocationQRCodeLayout createGeoLocationQRCodeLayout, View view) {
        this.f15374a = createGeoLocationQRCodeLayout;
        this.f15375b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15374a.lambda$addListenerToView$1(this.f15375b, view, z10);
    }
}
