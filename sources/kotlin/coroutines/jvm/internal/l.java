package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.r;
/* compiled from: ContinuationImpl.kt */
/* loaded from: classes5.dex */
public abstract class l extends d implements m<Object> {
    private final int arity;

    public l(int i10, bk.e<Object> eVar) {
        super(eVar);
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.m
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public String toString() {
        if (getCompletion() == null) {
            String h10 = g0.h(this);
            r.f(h10, "renderLambdaToString(...)");
            return h10;
        }
        return super.toString();
    }

    public l(int i10) {
        this(i10, null);
    }
}
