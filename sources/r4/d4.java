package r4;

import android.content.Context;
import android.widget.EditText;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d4 implements MaterialDialog.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.r4 f51388a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f51389b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f51390c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f51391d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ g5.h7 f51392e;

    public /* synthetic */ d4(com.cv.lufick.common.helper.r4 r4Var, EditText editText, Context context, String str, g5.h7 h7Var) {
        this.f51388a = r4Var;
        this.f51389b = editText;
        this.f51390c = context;
        this.f51391d = str;
        this.f51392e = h7Var;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.k
    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        PdfHeaderFooterSetting.y0(this.f51388a, this.f51389b, this.f51390c, this.f51391d, this.f51392e, materialDialog, dialogAction);
    }
}
