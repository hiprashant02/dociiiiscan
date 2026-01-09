package androidx.core.os;

import android.os.OutcomeReceiver;
import java.lang.Throwable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.r;
import xj.p;
/* compiled from: OutcomeReceiver.kt */
/* loaded from: classes.dex */
final class g<R, E extends Throwable> extends AtomicBoolean implements OutcomeReceiver<R, E> {

    /* renamed from: a  reason: collision with root package name */
    private final bk.e<R> f4684a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(bk.e<? super R> continuation) {
        super(false);
        r.g(continuation, "continuation");
        this.f4684a = continuation;
    }

    @Override // android.os.OutcomeReceiver
    public void onError(E error) {
        r.g(error, "error");
        if (compareAndSet(false, true)) {
            bk.e<R> eVar = this.f4684a;
            p.a aVar = xj.p.f54856b;
            eVar.resumeWith(xj.p.b(xj.q.a(error)));
        }
    }

    @Override // android.os.OutcomeReceiver
    public void onResult(R r10) {
        if (compareAndSet(false, true)) {
            this.f4684a.resumeWith(xj.p.b(r10));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
