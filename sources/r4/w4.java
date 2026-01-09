package r4;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class w4 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SwitchPreference f51639a;

    public /* synthetic */ w4(SwitchPreference switchPreference) {
        this.f51639a = switchPreference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean S0;
        S0 = SettingsNativeActivity.a.S0(this.f51639a, preference);
        return S0;
    }
}
