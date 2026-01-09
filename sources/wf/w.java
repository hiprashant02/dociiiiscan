package wf;

import android.content.DialogInterface;
import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class w implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f54330a;

    public /* synthetic */ w(View.OnClickListener onClickListener) {
        this.f54330a = onClickListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f54330a.onClick(null);
    }
}
