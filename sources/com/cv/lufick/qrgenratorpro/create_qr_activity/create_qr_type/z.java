package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class z implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateSMSQRCodeLayout f15403a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15404b;

    public /* synthetic */ z(CreateSMSQRCodeLayout createSMSQRCodeLayout, View view) {
        this.f15403a = createSMSQRCodeLayout;
        this.f15404b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15403a.lambda$addListenerToViews$0(this.f15404b, view, z10);
    }
}
