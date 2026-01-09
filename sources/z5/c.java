package z5;

import androidx.preference.Preference;
import com.cv.lufick.cloudsystem.AutoUploadSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AutoUploadSetting.a f55704a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Preference f55705b;

    public /* synthetic */ c(AutoUploadSetting.a aVar, Preference preference) {
        this.f55704a = aVar;
        this.f55705b = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean R;
        R = this.f55704a.R(this.f55705b, preference);
        return R;
    }
}
