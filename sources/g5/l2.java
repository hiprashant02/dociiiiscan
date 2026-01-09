package g5;

import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l2 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n2 f43218a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f43219b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43220c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f43221d;

    public /* synthetic */ l2(n2 n2Var, int i10, ArrayList arrayList, boolean z10) {
        this.f43218a = n2Var;
        this.f43219b = i10;
        this.f43220c = arrayList;
        this.f43221d = z10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return n2.a(this.f43218a, this.f43219b, this.f43220c, this.f43221d);
    }
}
