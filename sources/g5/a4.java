package g5;

import android.content.DialogInterface;
import java.util.ArrayList;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a4 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r4 f42883a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f42884b;

    public /* synthetic */ a4(r4 r4Var, ArrayList arrayList) {
        this.f42883a = r4Var;
        this.f42884b = arrayList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        r4.q(this.f42883a, this.f42884b, dialogInterface, i10);
    }
}
