package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class m implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateGeoLocationQRCodeLayout f15370a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15371b;

    public /* synthetic */ m(CreateGeoLocationQRCodeLayout createGeoLocationQRCodeLayout, View view) {
        this.f15370a = createGeoLocationQRCodeLayout;
        this.f15371b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        CreateGeoLocationQRCodeLayout.a(this.f15370a, this.f15371b, view, z10);
    }
}
