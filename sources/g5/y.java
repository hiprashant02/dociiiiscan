package g5;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class y implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r0 f43616a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int[] f43617b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.c f43618c;

    public /* synthetic */ y(r0 r0Var, int[] iArr, androidx.appcompat.app.c cVar) {
        this.f43616a = r0Var;
        this.f43617b = iArr;
        this.f43618c = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f43616a.a1(this.f43617b, this.f43618c, view);
    }
}
