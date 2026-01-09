package r4;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.MoveDocumentsActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class s1 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MoveDocumentsActivity f51579a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.q f51580b;

    public /* synthetic */ s1(MoveDocumentsActivity moveDocumentsActivity, com.cv.lufick.common.model.q qVar) {
        this.f51579a = moveDocumentsActivity;
        this.f51580b = qVar;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f51579a.m0(this.f51580b, materialDialog, dialogAction);
    }
}
