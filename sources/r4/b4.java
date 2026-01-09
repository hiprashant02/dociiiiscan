package r4;

import android.content.Context;
import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b4 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f51351a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f51352b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f51353c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f51354d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ g5.h7 f51355e;

    public /* synthetic */ b4(com.cv.lufick.common.helper.r4 r4Var, EditText editText, Context context, String str, g5.h7 h7Var) {
        this.f51351a = r4Var;
        this.f51352b = editText;
        this.f51353c = context;
        this.f51354d = str;
        this.f51355e = h7Var;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        PdfHeaderFooterSetting.G0(this.f51351a, this.f51352b, this.f51353c, this.f51354d, this.f51355e, materialDialog, dialogAction);
    }
}
