package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.SettingsNativeActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a6 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsNativeActivity.a f51339a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51340b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String[] f51341c;

    public /* synthetic */ a6(SettingsNativeActivity.a aVar, String str, String[] strArr) {
        this.f51339a = aVar;
        this.f51340b = str;
        this.f51341c = strArr;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean J0;
        J0 = this.f51339a.J0(this.f51340b, this.f51341c, preference);
        return J0;
    }
}
