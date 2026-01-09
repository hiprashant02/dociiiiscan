package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c5 implements Preference.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f51372a;

    public /* synthetic */ c5(boolean z10) {
        this.f51372a = z10;
    }

    @Override // androidx.preference.Preference.d
    public final boolean a(Preference preference, Object obj) {
        boolean X0;
        X0 = SettingsNativeActivity.a.X0(this.f51372a, preference, obj);
        return X0;
    }
}
