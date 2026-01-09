package z;

import androidx.concurrent.futures.c;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.a f55454a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.f f55455b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f55456c;

    public /* synthetic */ f(c.a aVar, com.google.common.util.concurrent.f fVar, long j10) {
        this.f55454a = aVar;
        this.f55455b = fVar;
        this.f55456c = j10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Boolean q10;
        q10 = n.q(this.f55454a, this.f55455b, this.f55456c);
        return q10;
    }
}
