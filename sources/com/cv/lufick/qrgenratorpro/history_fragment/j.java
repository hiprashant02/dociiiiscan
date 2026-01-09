package com.cv.lufick.qrgenratorpro.history_fragment;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.lufick.common.helper.r4;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r4 f15429a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f15430b;

    public /* synthetic */ j(r4 r4Var, EditText editText) {
        this.f15429a = r4Var;
        this.f15430b = editText;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        HistoryFragment.lambda$showQRHistoryRenameDialog$6(this.f15429a, this.f15430b, materialDialog, dialogAction);
    }
}
