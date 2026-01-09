package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class w implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreatePhonePeQRCodeLayout f15398a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15399b;

    public /* synthetic */ w(CreatePhonePeQRCodeLayout createPhonePeQRCodeLayout, View view) {
        this.f15398a = createPhonePeQRCodeLayout;
        this.f15399b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15398a.lambda$addListenerToViews$1(this.f15399b, view, z10);
    }
}
