package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateEmailQRCodeLayout f15358a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15359b;

    public /* synthetic */ i(CreateEmailQRCodeLayout createEmailQRCodeLayout, View view) {
        this.f15358a = createEmailQRCodeLayout;
        this.f15359b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15358a.lambda$addListenerToViews$1(this.f15359b, view, z10);
    }
}
