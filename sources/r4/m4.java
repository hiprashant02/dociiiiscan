package r4;

import android.app.Activity;
import androidx.preference.Preference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m4 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f51512a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f51513b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Preference f51514c;

    public /* synthetic */ m4(String str, Activity activity, Preference preference) {
        this.f51512a = str;
        this.f51513b = activity;
        this.f51514c = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean o02;
        o02 = PdfHeaderFooterSetting.o0(this.f51512a, this.f51513b, this.f51514c, preference);
        return o02;
    }
}
