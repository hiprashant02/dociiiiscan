package r4;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class t5 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f51600a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f51601b;

    public /* synthetic */ t5(com.cv.lufick.common.helper.r4 r4Var, EditText editText) {
        this.f51600a = r4Var;
        this.f51601b = editText;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        SettingsNativeActivity.a.h1(this.f51600a, this.f51601b, materialDialog, dialogAction);
    }
}
