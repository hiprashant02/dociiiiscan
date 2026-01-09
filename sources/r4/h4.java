package r4;

import android.app.Activity;
import androidx.preference.Preference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h4 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f51442a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51443b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Preference f51444c;

    public /* synthetic */ h4(Activity activity, String str, Preference preference) {
        this.f51442a = activity;
        this.f51443b = str;
        this.f51444c = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean J0;
        J0 = PdfHeaderFooterSetting.J0(this.f51442a, this.f51443b, this.f51444c, preference);
        return J0;
    }
}
