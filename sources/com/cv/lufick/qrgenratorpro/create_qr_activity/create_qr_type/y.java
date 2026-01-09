package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class y implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreatePhoneQRCodeLayout f15401a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15402b;

    public /* synthetic */ y(CreatePhoneQRCodeLayout createPhoneQRCodeLayout, View view) {
        this.f15401a = createPhoneQRCodeLayout;
        this.f15402b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15401a.lambda$addListenerToViews$1(this.f15402b, view, z10);
    }
}
