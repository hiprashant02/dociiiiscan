package r4;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class x5 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f51654a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f51655b;

    public /* synthetic */ x5(com.cv.lufick.common.helper.r4 r4Var, EditText editText) {
        this.f51654a = r4Var;
        this.f51655b = editText;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        SettingsNativeActivity.a.f1(this.f51654a, this.f51655b, materialDialog, dialogAction);
    }
}
