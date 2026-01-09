package r4;

import android.app.Activity;
import androidx.preference.Preference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k4 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f51485a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Preference f51486b;

    public /* synthetic */ k4(Activity activity, Preference preference) {
        this.f51485a = activity;
        this.f51486b = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean F0;
        F0 = PdfHeaderFooterSetting.F0(this.f51485a, this.f51486b, preference);
        return F0;
    }
}
