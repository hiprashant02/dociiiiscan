package r4;

import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.TagActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class q7 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TagActivity f51566a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f51567b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.f f51568c;

    public /* synthetic */ q7(TagActivity tagActivity, EditText editText, com.cv.lufick.common.model.f fVar) {
        this.f51566a = tagActivity;
        this.f51567b = editText;
        this.f51568c = fVar;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f51566a.X(this.f51567b, this.f51568c, materialDialog, dialogAction);
    }
}
