package com.cv.lufick.qrgenratorpro.create_qr_activity.create_qr_type;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class o0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateWifiQRCodeLayout f15379a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15380b;

    public /* synthetic */ o0(CreateWifiQRCodeLayout createWifiQRCodeLayout, View view) {
        this.f15379a = createWifiQRCodeLayout;
        this.f15380b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        this.f15379a.lambda$addListenerToViews$1(this.f15380b, view, z10);
    }
}
