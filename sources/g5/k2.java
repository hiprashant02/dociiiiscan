package g5;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k2 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f43196a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f43197b;

    public /* synthetic */ k2(com.cv.lufick.common.helper.r4 r4Var, EditText editText) {
        this.f43196a = r4Var;
        this.f43197b = editText;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        n2.m(this.f43196a, this.f43197b, materialDialog, dialogAction);
    }
}
