package r4;

import android.app.Activity;
import androidx.preference.Preference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l4 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f51498a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51499b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f51500c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f51501d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Preference f51502e;

    public /* synthetic */ l4(Activity activity, String str, String str2, int i10, Preference preference) {
        this.f51498a = activity;
        this.f51499b = str;
        this.f51500c = str2;
        this.f51501d = i10;
        this.f51502e = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean t02;
        t02 = PdfHeaderFooterSetting.t0(this.f51498a, this.f51499b, this.f51500c, this.f51501d, this.f51502e, preference);
        return t02;
    }
}
