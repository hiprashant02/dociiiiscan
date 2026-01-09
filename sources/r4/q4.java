package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class q4 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PdfHeaderFooterSetting.b f51560a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Preference f51561b;

    public /* synthetic */ q4(PdfHeaderFooterSetting.b bVar, Preference preference) {
        this.f51560a = bVar;
        this.f51561b = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean V;
        V = this.f51560a.V(this.f51561b, preference);
        return V;
    }
}
