package j5;

import com.cv.lufick.common.helper.k3;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k3 f46950a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f46951b;

    public /* synthetic */ o(k3 k3Var, ArrayList arrayList) {
        this.f46950a = k3Var;
        this.f46951b = arrayList;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return s.f(this.f46950a, this.f46951b);
    }
}
