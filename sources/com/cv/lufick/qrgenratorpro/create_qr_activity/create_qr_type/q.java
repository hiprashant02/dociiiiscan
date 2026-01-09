package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateGooglePayQRCodeLayout f15385a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15386b;

    public /* synthetic */ q(CreateGooglePayQRCodeLayout createGooglePayQRCodeLayout, View view) {
        this.f15385a = createGooglePayQRCodeLayout;
        this.f15386b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15385a.lambda$addListenerToViews$1(this.f15386b, view, z10);
    }
}
