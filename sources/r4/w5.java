package r4;

import android.app.Activity;
import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class w5 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsNativeActivity.a f51640a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f51641b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ EditText f51642c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Activity f51643d;

    public /* synthetic */ w5(SettingsNativeActivity.a aVar, com.cv.lufick.common.helper.r4 r4Var, EditText editText, Activity activity) {
        this.f51640a = aVar;
        this.f51641b = r4Var;
        this.f51642c = editText;
        this.f51643d = activity;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f51640a.e1(this.f51641b, this.f51642c, this.f51643d, materialDialog, dialogAction);
    }
}
