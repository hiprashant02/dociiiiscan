package r4;

import android.app.Activity;
import androidx.preference.Preference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a4 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f51332a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51333b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f51334c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f51335d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Preference f51336e;

    public /* synthetic */ a4(Activity activity, String str, String str2, String str3, Preference preference) {
        this.f51332a = activity;
        this.f51333b = str;
        this.f51334c = str2;
        this.f51335d = str3;
        this.f51336e = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean v02;
        v02 = PdfHeaderFooterSetting.v0(this.f51332a, this.f51333b, this.f51334c, this.f51335d, this.f51336e, preference);
        return v02;
    }
}
