package r4;

import android.app.Activity;
import androidx.preference.Preference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j4 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f51471a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Preference f51472b;

    public /* synthetic */ j4(Activity activity, Preference preference) {
        this.f51471a = activity;
        this.f51472b = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean C0;
        C0 = PdfHeaderFooterSetting.C0(this.f51471a, this.f51472b, preference);
        return C0;
    }
}
