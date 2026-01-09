package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d5 implements Preference.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f51393a;

    public /* synthetic */ d5(boolean z10) {
        this.f51393a = z10;
    }

    @Override // androidx.preference.Preference.d
    public final boolean a(Preference preference, Object obj) {
        boolean Y0;
        Y0 = SettingsNativeActivity.a.Y0(this.f51393a, preference, obj);
        return Y0;
    }
}
