package r4;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class p5 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsNativeActivity.a f51547a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String[] f51548b;

    public /* synthetic */ p5(SettingsNativeActivity.a aVar, String[] strArr) {
        this.f51547a = aVar;
        this.f51548b = strArr;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f51547a.C0(this.f51548b, materialDialog, dialogAction);
    }
}
