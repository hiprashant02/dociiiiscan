package r4;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class n4 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f51526a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SwitchPreference f51527b;

    public /* synthetic */ n4(String str, SwitchPreference switchPreference) {
        this.f51526a = str;
        this.f51527b = switchPreference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean p02;
        p02 = PdfHeaderFooterSetting.p0(this.f51526a, this.f51527b, preference);
        return p02;
    }
}
