package x;

import android.graphics.Bitmap;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q0 f54511a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f54512b;

    public /* synthetic */ l0(q0 q0Var, Bitmap bitmap) {
        this.f54511a = q0Var;
        this.f54512b = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54511a.r(this.f54512b);
    }
}
