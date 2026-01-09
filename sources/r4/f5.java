package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f5 implements Preference.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f51418a;

    public /* synthetic */ f5(boolean z10) {
        this.f51418a = z10;
    }

    @Override // androidx.preference.Preference.d
    public final boolean a(Preference preference, Object obj) {
        boolean a12;
        a12 = SettingsNativeActivity.a.a1(this.f51418a, preference, obj);
        return a12;
    }
}
