package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import kotlin.jvm.internal.r;
import xj.e0;
import xj.p;
import xj.q;
/* compiled from: ContinuationImpl.kt */
/* loaded from: classes5.dex */
public abstract class a implements bk.e<Object>, e, Serializable {
    private final bk.e<Object> completion;

    public a(bk.e<Object> eVar) {
        this.completion = eVar;
    }

    public bk.e<e0> create(bk.e<?> completion) {
        r.g(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public e getCallerFrame() {
        bk.e<Object> eVar = this.completion;
        if (eVar instanceof e) {
            return (e) eVar;
        }
        return null;
    }

    public final bk.e<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return g.d(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bk.e
    public final void resumeWith(Object obj) {
        Object invokeSuspend;
        Object f10;
        bk.e eVar = this;
        while (true) {
            h.b(eVar);
            a aVar = (a) eVar;
            bk.e eVar2 = aVar.completion;
            r.d(eVar2);
            try {
                invokeSuspend = aVar.invokeSuspend(obj);
                f10 = ck.c.f();
            } catch (Throwable th2) {
                p.a aVar2 = p.f54856b;
                obj = p.b(q.a(th2));
            }
            if (invokeSuspend == f10) {
                return;
            }
            obj = p.b(invokeSuspend);
            aVar.releaseIntercepted();
            if (eVar2 instanceof a) {
                eVar = eVar2;
            } else {
                eVar2.resumeWith(obj);
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb2.append(stackTraceElement);
        return sb2.toString();
    }

    public bk.e<e0> create(Object obj, bk.e<?> completion) {
        r.g(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    protected void releaseIntercepted() {
    }
}
