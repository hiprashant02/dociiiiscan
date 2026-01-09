package r4;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.cv.docscanner.activity.OCRSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i3 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SwitchPreference f51455a;

    public /* synthetic */ i3(SwitchPreference switchPreference) {
        this.f51455a = switchPreference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean P;
        P = OCRSetting.b.P(this.f51455a, preference);
        return P;
    }
}
