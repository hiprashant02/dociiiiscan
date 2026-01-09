package kotlin.jvm.internal;

import pk.i;
/* compiled from: MutablePropertyReference1.java */
/* loaded from: classes5.dex */
public abstract class u extends w implements pk.g {
    public u(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // pk.i
    public i.a c() {
        ((pk.g) getReflected()).c();
        return null;
    }

    @Override // kotlin.jvm.internal.e
    protected pk.b computeReflected() {
        return g0.e(this);
    }

    @Override // jk.l
    public Object invoke(Object obj) {
        return get(obj);
    }
}
