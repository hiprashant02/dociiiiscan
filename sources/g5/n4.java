package g5;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.google.android.material.textfield.TextInputEditText;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n4 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r4 f43264a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextInputEditText f43265b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f43266c;

    public /* synthetic */ n4(r4 r4Var, TextInputEditText textInputEditText, int i10) {
        this.f43264a = r4Var;
        this.f43265b = textInputEditText;
        this.f43266c = i10;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f43264a.g0(this.f43265b, this.f43266c, materialDialog, dialogAction);
    }
}
