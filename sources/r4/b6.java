package r4;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b6 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsNativeActivity.a f51357a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f51358b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SwitchPreference f51359c;

    public /* synthetic */ b6(SettingsNativeActivity.a aVar, boolean z10, SwitchPreference switchPreference) {
        this.f51357a = aVar;
        this.f51358b = z10;
        this.f51359c = switchPreference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean K0;
        K0 = this.f51357a.K0(this.f51358b, this.f51359c, preference);
        return K0;
    }
}
