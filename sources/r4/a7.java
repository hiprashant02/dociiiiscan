package r4;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.SignaturePreviewActivity;
import com.cv.docscanner.model.SignaturePreviewIconModel;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a7 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SignaturePreviewActivity f51342a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SignaturePreviewIconModel f51343b;

    public /* synthetic */ a7(SignaturePreviewActivity signaturePreviewActivity, SignaturePreviewIconModel signaturePreviewIconModel) {
        this.f51342a = signaturePreviewActivity;
        this.f51343b = signaturePreviewIconModel;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f51342a.G0(this.f51343b, materialDialog, dialogAction);
    }
}
