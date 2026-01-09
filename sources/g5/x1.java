package g5;

import android.widget.RadioButton;
import android.widget.Switch;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class x1 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e2 f43589a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Switch f43590b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RadioButton f43591c;

    public /* synthetic */ x1(e2 e2Var, Switch r22, RadioButton radioButton) {
        this.f43589a = e2Var;
        this.f43590b = r22;
        this.f43591c = radioButton;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f43589a.d0(this.f43590b, this.f43591c, materialDialog, dialogAction);
    }
}
