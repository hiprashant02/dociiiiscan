package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class s implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateInstagramQRCodeLayout f15391a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15392b;

    public /* synthetic */ s(CreateInstagramQRCodeLayout createInstagramQRCodeLayout, View view) {
        this.f15391a = createInstagramQRCodeLayout;
        this.f15392b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15391a.lambda$addListenerToViews$1(this.f15392b, view, z10);
    }
}
