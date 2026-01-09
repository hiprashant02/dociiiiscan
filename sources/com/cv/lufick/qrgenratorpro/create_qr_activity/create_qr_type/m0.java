package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateWhatsappQRCodeLayout f15372a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15373b;

    public /* synthetic */ m0(CreateWhatsappQRCodeLayout createWhatsappQRCodeLayout, View view) {
        this.f15372a = createWhatsappQRCodeLayout;
        this.f15373b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15372a.lambda$addListenerToViews$1(this.f15373b, view, z10);
    }
}
