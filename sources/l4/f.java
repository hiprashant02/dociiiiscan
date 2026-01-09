package l4;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.lufick.common.model.q;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f48244a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q f48245b;

    public /* synthetic */ f(i iVar, q qVar) {
        this.f48244a = iVar;
        this.f48245b = qVar;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f48244a.u(this.f48245b, materialDialog, dialogAction);
    }
}
