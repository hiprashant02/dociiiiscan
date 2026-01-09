package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class s3 implements g5.h7 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Preference f51583a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51584b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f51585c;

    public /* synthetic */ s3(Preference preference, String str, String str2) {
        this.f51583a = preference;
        this.f51584b = str;
        this.f51585c = str2;
    }

    @Override // g5.h7
    public final void a() {
        PdfHeaderFooterSetting.u0(this.f51583a, this.f51584b, this.f51585c);
    }
}
