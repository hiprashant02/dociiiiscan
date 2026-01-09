package r4;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.cv.docscanner.activity.PDFSettingActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l3 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SwitchPreference f51497a;

    public /* synthetic */ l3(SwitchPreference switchPreference) {
        this.f51497a = switchPreference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean S;
        S = PDFSettingActivity.a.S(this.f51497a, preference);
        return S;
    }
}
