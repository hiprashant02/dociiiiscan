package com.cv.lufick.qrgenratorpro.edit_qr_activity.edit_text;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditTextQrCodeLayout f15414a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f15415b;

    public /* synthetic */ a(EditTextQrCodeLayout editTextQrCodeLayout, View view) {
        this.f15414a = editTextQrCodeLayout;
        this.f15415b = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        EditTextQrCodeLayout.a(this.f15414a, this.f15415b, view, z10);
    }
}
