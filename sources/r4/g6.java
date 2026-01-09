package r4;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g6 implements Preference.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsNativeActivity.a f51431a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SwitchPreference f51432b;

    public /* synthetic */ g6(SettingsNativeActivity.a aVar, SwitchPreference switchPreference) {
        this.f51431a = aVar;
        this.f51432b = switchPreference;
    }

    @Override // androidx.preference.Preference.d
    public final boolean a(Preference preference, Object obj) {
        boolean R0;
        R0 = this.f51431a.R0(this.f51432b, preference, obj);
        return R0;
    }
}
