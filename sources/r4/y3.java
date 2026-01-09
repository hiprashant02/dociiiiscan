package r4;

import android.content.DialogInterface;
import androidx.preference.Preference;
import com.cv.docscanner.activity.PdfHeaderFooterSetting;
import com.google.android.material.textfield.TextInputEditText;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class y3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextInputEditText f51664a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextInputEditText f51665b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TextInputEditText f51666c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TextInputEditText f51667d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Preference f51668e;

    public /* synthetic */ y3(TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, Preference preference) {
        this.f51664a = textInputEditText;
        this.f51665b = textInputEditText2;
        this.f51666c = textInputEditText3;
        this.f51667d = textInputEditText4;
        this.f51668e = preference;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        PdfHeaderFooterSetting.A0(this.f51664a, this.f51665b, this.f51666c, this.f51667d, this.f51668e, dialogInterface, i10);
    }
}
