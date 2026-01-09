package r4;

import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.SettingsNativeActivity;
import com.cv.lufick.common.enums.DateTimeFormatEnum;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m5 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ug.a f51515a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DateTimeFormatEnum[] f51516b;

    public /* synthetic */ m5(ug.a aVar, DateTimeFormatEnum[] dateTimeFormatEnumArr) {
        this.f51515a = aVar;
        this.f51516b = dateTimeFormatEnumArr;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        SettingsNativeActivity.a.j1(this.f51515a, this.f51516b, materialDialog, dialogAction);
    }
}
