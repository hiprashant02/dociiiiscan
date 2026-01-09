package g5;

import android.widget.CheckBox;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b4 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r4 f42907a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.e0 f42908b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.p f42909c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CheckBox f42910d;

    public /* synthetic */ b4(r4 r4Var, com.cv.lufick.common.model.e0 e0Var, com.cv.lufick.common.model.p pVar, CheckBox checkBox) {
        this.f42907a = r4Var;
        this.f42908b = e0Var;
        this.f42909c = pVar;
        this.f42910d = checkBox;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f42907a.U(this.f42908b, this.f42909c, this.f42910d, materialDialog, dialogAction);
    }
}
