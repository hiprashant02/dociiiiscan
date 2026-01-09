package r4;

import android.widget.EditText;
import androidx.preference.Preference;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class s5 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f51587a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Preference f51588b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f51589c;

    public /* synthetic */ s5(EditText editText, Preference preference, com.cv.lufick.common.helper.r4 r4Var) {
        this.f51587a = editText;
        this.f51588b = preference;
        this.f51589c = r4Var;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        SettingsNativeActivity.a.g1(this.f51587a, this.f51588b, this.f51589c, materialDialog, dialogAction);
    }
}
