package g5;

import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r0 f43030a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43031b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43032c;

    public /* synthetic */ g(r0 r0Var, ArrayList arrayList, ArrayList arrayList2) {
        this.f43030a = r0Var;
        this.f43031b = arrayList;
        this.f43032c = arrayList2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object N0;
        N0 = this.f43030a.N0(this.f43031b, this.f43032c);
        return N0;
    }
}
