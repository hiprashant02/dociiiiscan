package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateGooglePayQRCodeLayout f15381a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15382b;

    public /* synthetic */ p(CreateGooglePayQRCodeLayout createGooglePayQRCodeLayout, View view) {
        this.f15381a = createGooglePayQRCodeLayout;
        this.f15382b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        CreateGooglePayQRCodeLayout.b(this.f15381a, this.f15382b, view, z10);
    }
}
