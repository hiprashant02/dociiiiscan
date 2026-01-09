package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class v implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreatePhonePeQRCodeLayout f15396a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15397b;

    public /* synthetic */ v(CreatePhonePeQRCodeLayout createPhonePeQRCodeLayout, View view) {
        this.f15396a = createPhonePeQRCodeLayout;
        this.f15397b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        CreatePhonePeQRCodeLayout.a(this.f15396a, this.f15397b, view, z10);
    }
}
