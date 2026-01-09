package kotlin.jvm.internal;
/* compiled from: PropertyReference0.java */
/* loaded from: classes5.dex */
public abstract class y extends c0 implements pk.h {
    public y(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.e
    protected pk.b computeReflected() {
        return g0.f(this);
    }

    @Override // jk.a
    public Object invoke() {
        return get();
    }
}
