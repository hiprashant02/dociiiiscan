package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateEmailQRCodeLayout f15355a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15356b;

    public /* synthetic */ h(CreateEmailQRCodeLayout createEmailQRCodeLayout, View view) {
        this.f15355a = createEmailQRCodeLayout;
        this.f15356b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        CreateEmailQRCodeLayout.a(this.f15355a, this.f15356b, view, z10);
    }
}
