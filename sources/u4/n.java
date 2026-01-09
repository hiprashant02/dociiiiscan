package u4;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f53401a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f53402b;

    public /* synthetic */ n(p pVar, View.OnClickListener onClickListener) {
        this.f53401a = pVar;
        this.f53402b = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f53401a.u0(this.f53402b, view);
    }
}
