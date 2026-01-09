package r4;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i5 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SwitchPreference f51461a;

    public /* synthetic */ i5(SwitchPreference switchPreference) {
        this.f51461a = switchPreference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean c12;
        c12 = SettingsNativeActivity.a.c1(this.f51461a, preference);
        return c12;
    }
}
