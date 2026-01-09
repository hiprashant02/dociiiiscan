package d6;

import android.app.Activity;
import android.view.View;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.model.SAFImportModel;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements MaterialDialog.j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SAFImportModel f41335a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f41336b;

    public /* synthetic */ i(SAFImportModel sAFImportModel, Activity activity) {
        this.f41335a = sAFImportModel;
        this.f41336b = activity;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.j
    public final boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        boolean D;
        D = v.D(this.f41335a, this.f41336b, materialDialog, view, i10, charSequence);
        return D;
    }
}
