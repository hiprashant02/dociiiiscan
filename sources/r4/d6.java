package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d6 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsNativeActivity.a f51394a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f51395b;

    public /* synthetic */ d6(SettingsNativeActivity.a aVar, boolean z10) {
        this.f51394a = aVar;
        this.f51395b = z10;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean M0;
        M0 = this.f51394a.M0(this.f51395b, preference);
        return M0;
    }
}
