package r4;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c4 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f51370a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f51371b;

    public /* synthetic */ c4(com.cv.lufick.common.helper.r4 r4Var, EditText editText) {
        this.f51370a = r4Var;
        this.f51371b = editText;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        PdfHeaderFooterSetting.H0(this.f51370a, this.f51371b, materialDialog, dialogAction);
    }
}
