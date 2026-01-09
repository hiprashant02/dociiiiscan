package r4;

import android.view.View;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.LocalBackupSettings;
import java.util.List;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v0 implements MaterialDialog.j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f51617a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.misc.l f51618b;

    public /* synthetic */ v0(List list, com.cv.lufick.common.misc.l lVar) {
        this.f51617a = list;
        this.f51618b = lVar;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.j
    public final boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        boolean R;
        R = LocalBackupSettings.R(this.f51617a, this.f51618b, materialDialog, view, i10, charSequence);
        return R;
    }
}
