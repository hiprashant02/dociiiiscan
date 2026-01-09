package r4;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.LocalBackupSettings;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c1 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalBackupDBSync f51367a;

    public /* synthetic */ c1(LocalBackupDBSync localBackupDBSync) {
        this.f51367a = localBackupDBSync;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        LocalBackupSettings.a.a0(this.f51367a, materialDialog, dialogAction);
    }
}
