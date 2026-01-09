package com.cv.lufick.pdfpreviewcompress.helper;

import android.content.DialogInterface;
import android.widget.EditText;
import com.cv.lufick.common.helper.r4;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r4 f15292a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f15293b;

    public /* synthetic */ y0(r4 r4Var, EditText editText) {
        this.f15292a = r4Var;
        this.f15293b = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        WatermarkUIHandler.N(this.f15292a, this.f15293b, dialogInterface, i10);
    }
}
