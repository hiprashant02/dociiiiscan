package g5;

import android.content.Context;
import android.content.DialogInterface;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.q f43261a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f43262b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.e f43263c;

    public /* synthetic */ n3(com.cv.lufick.common.model.q qVar, Context context, com.cv.lufick.common.model.e eVar) {
        this.f43261a = qVar;
        this.f43262b = context;
        this.f43263c = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        v3.y(this.f43261a, this.f43262b, this.f43263c, dialogInterface, i10);
    }
}
