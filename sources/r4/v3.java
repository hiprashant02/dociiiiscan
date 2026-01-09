package r4;

import androidx.preference.Preference;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
import com.google.android.material.textfield.TextInputEditText;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v3 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f51625a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextInputEditText f51626b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Preference f51627c;

    public /* synthetic */ v3(com.cv.lufick.common.helper.r4 r4Var, TextInputEditText textInputEditText, Preference preference) {
        this.f51625a = r4Var;
        this.f51626b = textInputEditText;
        this.f51627c = preference;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        PdfHeaderFooterSetting.D0(this.f51625a, this.f51626b, this.f51627c, materialDialog, dialogAction);
    }
}
