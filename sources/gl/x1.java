package gl;

import java.util.Map;
/* compiled from: Primitives.kt */
/* loaded from: classes5.dex */
public final class x1 {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<pk.c<? extends Object>, cl.c<? extends Object>> f43985a;

    static {
        Map<pk.c<? extends Object>, cl.c<? extends Object>> j10;
        j10 = yj.m0.j(xj.u.a(kotlin.jvm.internal.g0.b(String.class), dl.a.B(kotlin.jvm.internal.j0.f48060a)), xj.u.a(kotlin.jvm.internal.g0.b(Character.TYPE), dl.a.v(kotlin.jvm.internal.f.f48047a)), xj.u.a(kotlin.jvm.internal.g0.b(char[].class), dl.a.d()), xj.u.a(kotlin.jvm.internal.g0.b(Double.TYPE), dl.a.w(kotlin.jvm.internal.k.f48061a)), xj.u.a(kotlin.jvm.internal.g0.b(double[].class), dl.a.e()), xj.u.a(kotlin.jvm.internal.g0.b(Float.TYPE), dl.a.x(kotlin.jvm.internal.l.f48062a)), xj.u.a(kotlin.jvm.internal.g0.b(float[].class), dl.a.f()), xj.u.a(kotlin.jvm.internal.g0.b(Long.TYPE), dl.a.z(kotlin.jvm.internal.t.f48071a)), xj.u.a(kotlin.jvm.internal.g0.b(long[].class), dl.a.i()), xj.u.a(kotlin.jvm.internal.g0.b(xj.z.class), dl.a.F(xj.z.f54880b)), xj.u.a(kotlin.jvm.internal.g0.b(xj.a0.class), dl.a.q()), xj.u.a(kotlin.jvm.internal.g0.b(Integer.TYPE), dl.a.y(kotlin.jvm.internal.q.f48070a)), xj.u.a(kotlin.jvm.internal.g0.b(int[].class), dl.a.g()), xj.u.a(kotlin.jvm.internal.g0.b(xj.x.class), dl.a.E(xj.x.f54875b)), xj.u.a(kotlin.jvm.internal.g0.b(xj.y.class), dl.a.p()), xj.u.a(kotlin.jvm.internal.g0.b(Short.TYPE), dl.a.A(kotlin.jvm.internal.i0.f48059a)), xj.u.a(kotlin.jvm.internal.g0.b(short[].class), dl.a.m()), xj.u.a(kotlin.jvm.internal.g0.b(xj.c0.class), dl.a.G(xj.c0.f54834b)), xj.u.a(kotlin.jvm.internal.g0.b(xj.d0.class), dl.a.r()), xj.u.a(kotlin.jvm.internal.g0.b(Byte.TYPE), dl.a.u(kotlin.jvm.internal.d.f48043a)), xj.u.a(kotlin.jvm.internal.g0.b(byte[].class), dl.a.c()), xj.u.a(kotlin.jvm.internal.g0.b(xj.v.class), dl.a.D(xj.v.f54870b)), xj.u.a(kotlin.jvm.internal.g0.b(xj.w.class), dl.a.o()), xj.u.a(kotlin.jvm.internal.g0.b(Boolean.TYPE), dl.a.t(kotlin.jvm.internal.c.f48041a)), xj.u.a(kotlin.jvm.internal.g0.b(boolean[].class), dl.a.b()), xj.u.a(kotlin.jvm.internal.g0.b(xj.e0.class), dl.a.H(xj.e0.f54843a)), xj.u.a(kotlin.jvm.internal.g0.b(rk.a.class), dl.a.C(rk.a.f51954b)));
        f43985a = j10;
    }

    public static final el.f a(String serialName, el.e kind) {
        kotlin.jvm.internal.r.g(serialName, "serialName");
        kotlin.jvm.internal.r.g(kind, "kind");
        d(serialName);
        return new w1(serialName, kind);
    }

    public static final <T> cl.c<T> b(pk.c<T> cVar) {
        kotlin.jvm.internal.r.g(cVar, "<this>");
        return (cl.c<T>) f43985a.get(cVar);
    }

    private static final String c(String str) {
        boolean z10;
        String valueOf;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            StringBuilder sb2 = new StringBuilder();
            char charAt = str.charAt(0);
            if (Character.isLowerCase(charAt)) {
                valueOf = kotlin.text.d.e(charAt);
            } else {
                valueOf = String.valueOf(charAt);
            }
            sb2.append((Object) valueOf);
            String substring = str.substring(1);
            kotlin.jvm.internal.r.f(substring, "this as java.lang.String).substring(startIndex)");
            sb2.append(substring);
            return sb2.toString();
        }
        return str;
    }

    private static final void d(String str) {
        boolean x10;
        String j10;
        boolean x11;
        for (pk.c<? extends Object> cVar : f43985a.keySet()) {
            String e10 = cVar.e();
            kotlin.jvm.internal.r.d(e10);
            String c10 = c(e10);
            x10 = kotlin.text.u.x(str, "kotlin." + c10, true);
            if (!x10) {
                x11 = kotlin.text.u.x(str, c10, true);
                if (x11) {
                }
            }
            j10 = kotlin.text.n.j("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + str + " there already exist " + c(c10) + "Serializer.\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
            throw new IllegalArgumentException(j10);
        }
    }
}
