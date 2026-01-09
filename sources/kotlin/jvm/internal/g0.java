package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
/* compiled from: Reflection.java */
/* loaded from: classes5.dex */
public class g0 {

    /* renamed from: a  reason: collision with root package name */
    private static final h0 f48049a;

    /* renamed from: b  reason: collision with root package name */
    private static final pk.c[] f48050b;

    static {
        h0 h0Var = null;
        try {
            h0Var = (h0) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (h0Var == null) {
            h0Var = new h0();
        }
        f48049a = h0Var;
        f48050b = new pk.c[0];
    }

    public static pk.f a(n nVar) {
        return f48049a.a(nVar);
    }

    public static pk.c b(Class cls) {
        return f48049a.b(cls);
    }

    public static pk.e c(Class cls) {
        return f48049a.c(cls, "");
    }

    public static pk.k d(pk.k kVar) {
        return f48049a.d(kVar);
    }

    public static pk.g e(u uVar) {
        return f48049a.e(uVar);
    }

    public static pk.h f(y yVar) {
        return f48049a.f(yVar);
    }

    public static pk.i g(a0 a0Var) {
        return f48049a.g(a0Var);
    }

    public static String h(m mVar) {
        return f48049a.h(mVar);
    }

    public static String i(s sVar) {
        return f48049a.i(sVar);
    }

    public static pk.k j(Class cls) {
        return f48049a.j(b(cls), Collections.emptyList(), false);
    }

    public static pk.k k(Class cls, pk.l lVar) {
        return f48049a.j(b(cls), Collections.singletonList(lVar), false);
    }

    public static pk.k l(Class cls, pk.l lVar, pk.l lVar2) {
        return f48049a.j(b(cls), Arrays.asList(lVar, lVar2), false);
    }
}
