package p4;

import android.content.DialogInterface;
import h6.l;
import p4.e;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f50021a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ug.a f50022b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f50023c;

    public /* synthetic */ b(l lVar, ug.a aVar, int i10) {
        this.f50021a = lVar;
        this.f50022b = aVar;
        this.f50023c = i10;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        e.a.j(this.f50021a, this.f50022b, this.f50023c, dialogInterface, i10);
    }
}
