package r4;

import androidx.preference.Preference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class t3 implements g5.h7 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Preference f51596a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51597b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f51598c;

    public /* synthetic */ t3(Preference preference, String str, int i10) {
        this.f51596a = preference;
        this.f51597b = str;
        this.f51598c = i10;
    }

    @Override // g5.h7
    public final void a() {
        PdfHeaderFooterSetting.s0(this.f51596a, this.f51597b, this.f51598c);
    }
}
