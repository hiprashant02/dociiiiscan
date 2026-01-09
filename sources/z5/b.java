package z5;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.cv.lufick.cloudsystem.AutoUploadSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements Preference.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AutoUploadSetting.a f55701a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SwitchPreference f55702b;

    public /* synthetic */ b(AutoUploadSetting.a aVar, SwitchPreference switchPreference) {
        this.f55701a = aVar;
        this.f55702b = switchPreference;
    }

    @Override // androidx.preference.Preference.d
    public final boolean a(Preference preference, Object obj) {
        boolean P;
        P = this.f55701a.P(this.f55702b, preference, obj);
        return P;
    }
}
