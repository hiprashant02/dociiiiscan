package r4;

import android.view.View;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
import java.util.List;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class q3 implements MaterialDialog.j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f51557a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f51558b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g5.h7 f51559c;

    public /* synthetic */ q3(String str, List list, g5.h7 h7Var) {
        this.f51557a = str;
        this.f51558b = list;
        this.f51559c = h7Var;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.j
    public final boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        boolean K0;
        K0 = PdfHeaderFooterSetting.K0(this.f51557a, this.f51558b, this.f51559c, materialDialog, view, i10, charSequence);
        return K0;
    }
}
