package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.OCRSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h3 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OCRSetting.b f51440a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Preference f51441b;

    public /* synthetic */ h3(OCRSetting.b bVar, Preference preference) {
        this.f51440a = bVar;
        this.f51441b = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        return OCRSetting.b.L(this.f51440a, this.f51441b, preference);
    }
}
