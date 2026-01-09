package kotlin.jvm.internal;

import java.util.List;
/* compiled from: ReflectionFactory.java */
/* loaded from: classes5.dex */
public class h0 {
    public pk.c b(Class cls) {
        return new h(cls);
    }

    public pk.e c(Class cls, String str) {
        return new x(cls, str);
    }

    public pk.k d(pk.k kVar) {
        m0 m0Var = (m0) kVar;
        return new m0(kVar.d(), kVar.g(), m0Var.l(), m0Var.k() | 2);
    }

    public String h(m mVar) {
        String obj = mVar.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }

    public String i(s sVar) {
        return h(sVar);
    }

    public pk.k j(pk.d dVar, List<pk.l> list, boolean z10) {
        return new m0(dVar, list, z10);
    }

    public pk.f a(n nVar) {
        return nVar;
    }

    public pk.g e(u uVar) {
        return uVar;
    }

    public pk.h f(y yVar) {
        return yVar;
    }

    public pk.i g(a0 a0Var) {
        return a0Var;
    }
}
