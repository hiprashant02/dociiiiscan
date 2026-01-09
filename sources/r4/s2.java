package r4;

import android.widget.CheckBox;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.NewBatchEditorActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class s2 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NewBatchEditorActivity f51581a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CheckBox f51582b;

    public /* synthetic */ s2(NewBatchEditorActivity newBatchEditorActivity, CheckBox checkBox) {
        this.f51581a = newBatchEditorActivity;
        this.f51582b = checkBox;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f51581a.o0(this.f51582b, materialDialog, dialogAction);
    }
}
