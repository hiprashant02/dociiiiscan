package g5;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k7 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p7 f43203a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f43204b;

    public /* synthetic */ k7(p7 p7Var, boolean z10) {
        this.f43203a = p7Var;
        this.f43204b = z10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Throwable v10;
        v10 = this.f43203a.v(this.f43204b);
        return v10;
    }
}
