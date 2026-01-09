package com.cv.lufick.pdfpreviewcompress.helper;

import android.content.DialogInterface;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkUIHandler f15197a;

    public /* synthetic */ i1(WatermarkUIHandler watermarkUIHandler) {
        this.f15197a = watermarkUIHandler;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        WatermarkUIHandler.g(this.f15197a, dialogInterface, i10);
    }
}
