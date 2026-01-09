package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
import com.cv.lufick.common.pdf_helper.IPDFFontFamily;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class o4 implements g5.h7 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Preference f51536a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51537b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ IPDFFontFamily f51538c;

    public /* synthetic */ o4(Preference preference, String str, IPDFFontFamily iPDFFontFamily) {
        this.f51536a = preference;
        this.f51537b = str;
        this.f51538c = iPDFFontFamily;
    }

    @Override // g5.h7
    public final void a() {
        PdfHeaderFooterSetting.q0(this.f51536a, this.f51537b, this.f51538c);
    }
}
