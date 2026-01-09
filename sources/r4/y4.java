package r4;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class y4 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SwitchPreference f51669a;

    public /* synthetic */ y4(SwitchPreference switchPreference) {
        this.f51669a = switchPreference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean T0;
        T0 = SettingsNativeActivity.a.T0(this.f51669a, preference);
        return T0;
    }
}
