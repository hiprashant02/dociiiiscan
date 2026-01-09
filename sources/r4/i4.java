package r4;

import android.app.Activity;
import androidx.preference.Preference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
import com.cv.lufick.common.pdf_helper.IPDFFontFamily;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i4 implements Preference.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f51456a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51457b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f51458c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ IPDFFontFamily f51459d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Preference f51460e;

    public /* synthetic */ i4(Activity activity, String str, String str2, IPDFFontFamily iPDFFontFamily, Preference preference) {
        this.f51456a = activity;
        this.f51457b = str;
        this.f51458c = str2;
        this.f51459d = iPDFFontFamily;
        this.f51460e = preference;
    }

    @Override // androidx.preference.Preference.e
    public final boolean a(Preference preference) {
        boolean r02;
        r02 = PdfHeaderFooterSetting.r0(this.f51456a, this.f51457b, this.f51458c, this.f51459d, this.f51460e, preference);
        return r02;
    }
}
