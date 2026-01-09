package com.cv.lufick.pdfpreviewcompress.helper;

import android.widget.TextView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f0 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String[] f15185a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextView f15186b;

    public /* synthetic */ f0(String[] strArr, TextView textView) {
        this.f15185a = strArr;
        this.f15186b = textView;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        m0.X(this.f15185a, this.f15186b, materialDialog, dialogAction);
    }
}
