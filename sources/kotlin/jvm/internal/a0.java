package kotlin.jvm.internal;

import pk.i;
/* compiled from: PropertyReference1.java */
/* loaded from: classes5.dex */
public abstract class a0 extends c0 implements pk.i {
    public a0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // pk.i
    public i.a c() {
        ((pk.i) getReflected()).c();
        return null;
    }

    @Override // kotlin.jvm.internal.e
    protected pk.b computeReflected() {
        return g0.g(this);
    }

    @Override // jk.l
    public Object invoke(Object obj) {
        return get(obj);
    }
}
