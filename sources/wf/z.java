package wf;

import android.content.DialogInterface;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class z implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ yf.h f54331a;

    public /* synthetic */ z(yf.h hVar) {
        this.f54331a = hVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f54331a.onRetry();
    }
}
