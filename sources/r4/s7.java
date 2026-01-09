package r4;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.TagActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class s7 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TagActivity f51592a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f51593b;

    public /* synthetic */ s7(TagActivity tagActivity, EditText editText) {
        this.f51592a = tagActivity;
        this.f51593b = editText;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f51592a.Z(this.f51593b, materialDialog, dialogAction);
    }
}
