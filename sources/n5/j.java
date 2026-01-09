package n5;

import android.app.Activity;
import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.lufick.common.model.d0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f49087a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f49088b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d0 f49089c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Activity f49090d;

    public /* synthetic */ j(EditText editText, EditText editText2, d0 d0Var, Activity activity) {
        this.f49087a = editText;
        this.f49088b = editText2;
        this.f49089c = d0Var;
        this.f49090d = activity;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        p.r(this.f49087a, this.f49088b, this.f49089c, this.f49090d, materialDialog, dialogAction);
    }
}
