package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateEmailQRCodeLayout f15361a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15362b;

    public /* synthetic */ j(CreateEmailQRCodeLayout createEmailQRCodeLayout, View view) {
        this.f15361a = createEmailQRCodeLayout;
        this.f15362b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15361a.lambda$addListenerToViews$2(this.f15362b, view, z10);
    }
}
