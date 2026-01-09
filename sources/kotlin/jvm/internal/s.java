package kotlin.jvm.internal;

import java.io.Serializable;
/* compiled from: Lambda.kt */
/* loaded from: classes5.dex */
public abstract class s<R> implements m<R>, Serializable {
    private final int arity;

    public s(int i10) {
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.m
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String i10 = g0.i(this);
        r.f(i10, "renderLambdaToString(...)");
        return i10;
    }
}
