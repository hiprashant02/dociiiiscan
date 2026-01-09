package com.cv.lufick.qrgenratorpro.history_fragment;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.lufick.common.helper.r4;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HistoryFragment f15426a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f15427b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ r4 f15428c;

    public /* synthetic */ i(HistoryFragment historyFragment, EditText editText, r4 r4Var) {
        this.f15426a = historyFragment;
        this.f15427b = editText;
        this.f15428c = r4Var;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f15426a.lambda$showQRHistoryRenameDialog$5(this.f15427b, this.f15428c, materialDialog, dialogAction);
    }
}
