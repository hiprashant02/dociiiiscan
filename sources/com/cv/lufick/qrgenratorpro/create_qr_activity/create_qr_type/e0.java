package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateTwitterQRCodeLayout f15347a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15348b;

    public /* synthetic */ e0(CreateTwitterQRCodeLayout createTwitterQRCodeLayout, View view) {
        this.f15347a = createTwitterQRCodeLayout;
        this.f15348b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15347a.lambda$addListenerToViews$1(this.f15348b, view, z10);
    }
}
