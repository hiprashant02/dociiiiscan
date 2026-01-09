package g5;

import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class m7 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p7 f43244a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43245b;

    public /* synthetic */ m7(p7 p7Var, ArrayList arrayList) {
        this.f43244a = p7Var;
        this.f43245b = arrayList;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Throwable t10;
        t10 = this.f43244a.t(this.f43245b);
        return t10;
    }
}
