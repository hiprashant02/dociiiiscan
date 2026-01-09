package h5;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.intents.SavePathDialogFragment;
import com.cv.lufick.common.model.q;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SavePathDialogFragment f44183a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q f44184b;

    public /* synthetic */ p(SavePathDialogFragment savePathDialogFragment, q qVar) {
        this.f44183a = savePathDialogFragment;
        this.f44184b = qVar;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f44183a.a0(this.f44184b, materialDialog, dialogAction);
    }
}
