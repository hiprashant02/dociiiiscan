package r4;

import android.app.Activity;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class z5 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsNativeActivity.a f51677a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f51678b;

    public /* synthetic */ z5(SettingsNativeActivity.a aVar, Activity activity) {
        this.f51677a = aVar;
        this.f51678b = activity;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f51677a.n1(this.f51678b, materialDialog, dialogAction);
    }
}
