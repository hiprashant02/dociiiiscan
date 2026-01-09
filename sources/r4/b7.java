package r4;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.SignaturePreviewActivity;
import com.cv.docscanner.model.SignaturePreviewIconModel;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b7 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SignaturePreviewActivity f51360a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SignaturePreviewIconModel f51361b;

    public /* synthetic */ b7(SignaturePreviewActivity signaturePreviewActivity, SignaturePreviewIconModel signaturePreviewIconModel) {
        this.f51360a = signaturePreviewActivity;
        this.f51361b = signaturePreviewIconModel;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f51360a.H0(this.f51361b, materialDialog, dialogAction);
    }
}
