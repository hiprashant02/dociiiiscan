package r4;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.MoveFilesActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k2 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MoveFilesActivity f51481a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f51482b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f51483c;

    public /* synthetic */ k2(MoveFilesActivity moveFilesActivity, EditText editText, com.cv.lufick.common.helper.r4 r4Var) {
        this.f51481a = moveFilesActivity;
        this.f51482b = editText;
        this.f51483c = r4Var;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f51481a.Y(this.f51482b, this.f51483c, materialDialog, dialogAction);
    }
}
