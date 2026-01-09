package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateSMSQRCodeLayout f15333a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15334b;

    public /* synthetic */ a0(CreateSMSQRCodeLayout createSMSQRCodeLayout, View view) {
        this.f15333a = createSMSQRCodeLayout;
        this.f15334b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        CreateSMSQRCodeLayout.a(this.f15333a, this.f15334b, view, z10);
    }
}
