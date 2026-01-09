package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.r;
/* compiled from: ContinuationImpl.kt */
/* loaded from: classes5.dex */
public abstract class k extends j implements m<Object> {

    /* renamed from: f  reason: collision with root package name */
    private final int f48035f;

    public k(int i10, bk.e<Object> eVar) {
        super(eVar);
        this.f48035f = i10;
    }

    @Override // kotlin.jvm.internal.m
    public int getArity() {
        return this.f48035f;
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
}
