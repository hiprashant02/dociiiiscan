package r4;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e4 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f51406a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f51407b;

    public /* synthetic */ e4(com.cv.lufick.common.helper.r4 r4Var, EditText editText) {
        this.f51406a = r4Var;
        this.f51407b = editText;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        PdfHeaderFooterSetting.z0(this.f51406a, this.f51407b, materialDialog, dialogAction);
    }
}
