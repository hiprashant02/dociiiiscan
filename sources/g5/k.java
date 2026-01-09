package g5;

import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r0 f43188a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43189b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43190c;

    public /* synthetic */ k(r0 r0Var, ArrayList arrayList, ArrayList arrayList2) {
        this.f43188a = r0Var;
        this.f43189b = arrayList;
        this.f43190c = arrayList2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object U0;
        U0 = this.f43188a.U0(this.f43189b, this.f43190c);
        return U0;
    }
}
