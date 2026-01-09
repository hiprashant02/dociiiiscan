package y5;

import java.util.concurrent.Callable;
import y5.r;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.p f55142a;

    public /* synthetic */ p(com.cv.lufick.common.model.p pVar) {
        this.f55142a = pVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object i10;
        i10 = r.a.i(this.f55142a);
        return i10;
    }
}
