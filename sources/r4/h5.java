package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h5 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsNativeActivity.a f51445a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f51446b;

    public /* synthetic */ h5(SettingsNativeActivity.a aVar, boolean z10) {
        this.f51445a = aVar;
        this.f51446b = z10;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean b12;
        b12 = this.f51445a.b1(this.f51446b, preference);
        return b12;
    }
}
