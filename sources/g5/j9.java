package g5;

import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j9 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s9 f43185a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f43186b;

    public /* synthetic */ j9(s9 s9Var, RelativeLayout relativeLayout) {
        this.f43185a = s9Var;
        this.f43186b = relativeLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f43185a.w(this.f43186b);
    }
}
