package com.cv.lufick.pdfpreviewcompress.helper;

import android.content.DialogInterface;
import android.widget.EditText;
import com.cv.lufick.common.helper.r4;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkUIHandler f15287a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r4 f15288b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ EditText f15289c;

    public /* synthetic */ x0(WatermarkUIHandler watermarkUIHandler, r4 r4Var, EditText editText) {
        this.f15287a = watermarkUIHandler;
        this.f15288b = r4Var;
        this.f15289c = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f15287a.M(this.f15288b, this.f15289c, dialogInterface, i10);
    }
}
