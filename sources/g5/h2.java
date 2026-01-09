package g5;

import android.widget.EditText;
import android.widget.RadioButton;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h2 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n2 f43111a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f43112b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f43113c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ RadioButton f43114d;

    public /* synthetic */ h2(n2 n2Var, EditText editText, com.cv.lufick.common.helper.r4 r4Var, RadioButton radioButton) {
        this.f43111a = n2Var;
        this.f43112b = editText;
        this.f43113c = r4Var;
        this.f43114d = radioButton;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f43111a.j(this.f43112b, this.f43113c, this.f43114d, materialDialog, dialogAction);
    }
}
