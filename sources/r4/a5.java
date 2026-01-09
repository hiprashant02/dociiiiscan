package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a5 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsNativeActivity.a f51337a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g5.d6 f51338b;

    public /* synthetic */ a5(SettingsNativeActivity.a aVar, g5.d6 d6Var) {
        this.f51337a = aVar;
        this.f51338b = d6Var;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean W0;
        W0 = this.f51337a.W0(this.f51338b, preference);
        return W0;
    }
}
