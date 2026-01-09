package r4;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
import com.google.android.material.textfield.TextInputEditText;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class w3 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f51637a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextInputEditText f51638b;

    public /* synthetic */ w3(com.cv.lufick.common.helper.r4 r4Var, TextInputEditText textInputEditText) {
        this.f51637a = r4Var;
        this.f51638b = textInputEditText;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        PdfHeaderFooterSetting.E0(this.f51637a, this.f51638b, materialDialog, dialogAction);
    }
}
