package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c6 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsNativeActivity.a f51373a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f51374b;

    public /* synthetic */ c6(SettingsNativeActivity.a aVar, boolean z10) {
        this.f51373a = aVar;
        this.f51374b = z10;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean L0;
        L0 = this.f51373a.L0(this.f51374b, preference);
        return L0;
    }
}
