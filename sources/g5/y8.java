package g5;

import java.io.File;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class y8 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d9 f43642a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f43643b;

    public /* synthetic */ y8(d9 d9Var, boolean z10) {
        this.f43642a = d9Var;
        this.f43643b = z10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        File l10;
        l10 = this.f43642a.l(this.f43643b);
        return l10;
    }
}
