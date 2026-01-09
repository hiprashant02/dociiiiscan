package g5;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i2 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f43148a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f43149b;

    public /* synthetic */ i2(com.cv.lufick.common.helper.r4 r4Var, EditText editText) {
        this.f43148a = r4Var;
        this.f43149b = editText;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        n2.k(this.f43148a, this.f43149b, materialDialog, dialogAction);
    }
}
