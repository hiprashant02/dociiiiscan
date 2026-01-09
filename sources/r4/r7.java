package r4;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.TagActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class r7 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TagActivity f51576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f51577b;

    public /* synthetic */ r7(TagActivity tagActivity, EditText editText) {
        this.f51576a = tagActivity;
        this.f51577b = editText;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f51576a.Y(this.f51577b, materialDialog, dialogAction);
    }
}
