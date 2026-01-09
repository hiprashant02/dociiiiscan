package g5;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.AppMainActivity;
import java.util.ArrayList;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class y4 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43621a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppMainActivity f43622b;

    public /* synthetic */ y4(ArrayList arrayList, AppMainActivity appMainActivity) {
        this.f43621a = arrayList;
        this.f43622b = appMainActivity;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        g5.B(this.f43621a, this.f43622b, materialDialog, dialogAction);
    }
}
