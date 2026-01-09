package g5;

import android.app.Activity;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import java.util.List;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class m8 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f43246a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f43247b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.misc.l f43248c;

    public /* synthetic */ m8(List list, Activity activity, com.cv.lufick.common.misc.l lVar) {
        this.f43246a = list;
        this.f43247b = activity;
        this.f43248c = lVar;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        o8.g(this.f43246a, this.f43247b, this.f43248c, materialDialog, dialogAction);
    }
}
