package g5;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n9 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s9 f43272a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int[] f43273b;

    public /* synthetic */ n9(s9 s9Var, int[] iArr) {
        this.f43272a = s9Var;
        this.f43273b = iArr;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f43272a.I(this.f43273b, view, i10, i11, i12, i13, i14, i15, i16, i17);
    }
}
