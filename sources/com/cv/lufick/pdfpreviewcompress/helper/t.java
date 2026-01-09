package com.cv.lufick.pdfpreviewcompress.helper;

import android.view.View;
import com.cv.lufick.pdfpreviewcompress.activity.CompressedPDFActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class t implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CompressedPDFActivity f15269a;

    public /* synthetic */ t(CompressedPDFActivity compressedPDFActivity) {
        this.f15269a = compressedPDFActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f15269a.onBackPressed();
    }
}
