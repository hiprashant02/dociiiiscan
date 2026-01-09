package r4;

import android.view.View;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
import java.util.List;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f4 implements MaterialDialog.j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f51415a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f51416b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g5.h7 f51417c;

    public /* synthetic */ f4(String str, List list, g5.h7 h7Var) {
        this.f51415a = str;
        this.f51416b = list;
        this.f51417c = h7Var;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.j
    public final boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        boolean w02;
        w02 = PdfHeaderFooterSetting.w0(this.f51415a, this.f51416b, this.f51417c, materialDialog, view, i10, charSequence);
        return w02;
    }
}
