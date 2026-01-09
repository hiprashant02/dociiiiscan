package r4;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.MoveFilesActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l2 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f51495a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f51496b;

    public /* synthetic */ l2(com.cv.lufick.common.helper.r4 r4Var, EditText editText) {
        this.f51495a = r4Var;
        this.f51496b = editText;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        MoveFilesActivity.Z(this.f51495a, this.f51496b, materialDialog, dialogAction);
    }
}
