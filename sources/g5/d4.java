package g5;

import android.content.DialogInterface;
import com.google.android.material.radiobutton.MaterialRadioButton;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d4 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r4 f42966a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialRadioButton f42967b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MaterialRadioButton f42968c;

    public /* synthetic */ d4(r4 r4Var, MaterialRadioButton materialRadioButton, MaterialRadioButton materialRadioButton2) {
        this.f42966a = r4Var;
        this.f42967b = materialRadioButton;
        this.f42968c = materialRadioButton2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f42966a.Z(this.f42967b, this.f42968c, dialogInterface, i10);
    }
}
