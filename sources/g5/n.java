package g5;

import android.content.DialogInterface;
import com.google.android.material.button.MaterialButton;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int[] f43251a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialButton f43252b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MaterialButton f43253c;

    public /* synthetic */ n(int[] iArr, MaterialButton materialButton, MaterialButton materialButton2) {
        this.f43251a = iArr;
        this.f43252b = materialButton;
        this.f43253c = materialButton2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        r0.Z0(this.f43251a, this.f43252b, this.f43253c, dialogInterface, i10);
    }
}
