package u4;

import java.io.File;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ File f53412a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.p f53413b;

    public /* synthetic */ q(File file, com.cv.lufick.common.model.p pVar) {
        this.f53412a = file;
        this.f53413b = pVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object Q;
        Q = v.Q(this.f53412a, this.f53413b);
        return Q;
    }
}
