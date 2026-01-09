package x;

import android.graphics.Bitmap;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f1 f54471a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f54472b;

    public /* synthetic */ c1(f1 f1Var, Bitmap bitmap) {
        this.f54471a = f1Var;
        this.f54472b = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54471a.s(this.f54472b);
    }
}
