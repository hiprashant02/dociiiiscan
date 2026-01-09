package r4;

import android.view.View;
import androidx.preference.Preference;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.PDFSettingActivity;
import java.util.List;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class n3 implements MaterialDialog.j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f51524a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Preference f51525b;

    public /* synthetic */ n3(List list, Preference preference) {
        this.f51524a = list;
        this.f51525b = preference;
    }

    @Override // com.afollestad.materialdialogs.MaterialDialog.j
    public final boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        boolean U;
        U = PDFSettingActivity.a.U(this.f51524a, this.f51525b, materialDialog, view, i10, charSequence);
        return U;
    }
}
