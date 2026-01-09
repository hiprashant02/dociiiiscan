package g5;

import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class x implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43586a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.k3 f43587b;

    public /* synthetic */ x(ArrayList arrayList, com.cv.lufick.common.helper.k3 k3Var) {
        this.f43586a = arrayList;
        this.f43587b = k3Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ArrayList E0;
        E0 = r0.E0(this.f43586a, this.f43587b);
        return E0;
    }
}
