package g5;

import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r0 f42958a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f42959b;

    public /* synthetic */ d0(r0 r0Var, ArrayList arrayList) {
        this.f42958a = r0Var;
        this.f42959b = arrayList;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object P0;
        P0 = this.f42958a.P0(this.f42959b);
        return P0;
    }
}
