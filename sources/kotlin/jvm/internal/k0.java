package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
/* compiled from: TypeIntrinsics.java */
/* loaded from: classes5.dex */
public class k0 {
    public static Collection a(Object obj) {
        if ((obj instanceof kk.a) && !(obj instanceof kk.b)) {
            m(obj, "kotlin.collections.MutableCollection");
        }
        return e(obj);
    }

    public static List b(Object obj) {
        if ((obj instanceof kk.a) && !(obj instanceof kk.c)) {
            m(obj, "kotlin.collections.MutableList");
        }
        return f(obj);
    }

    public static Map c(Object obj) {
        if ((obj instanceof kk.a) && !(obj instanceof kk.d)) {
            m(obj, "kotlin.collections.MutableMap");
        }
        return g(obj);
    }

    public static Object d(Object obj, int i10) {
        if (obj != null && !i(obj, i10)) {
            m(obj, "kotlin.jvm.functions.Function" + i10);
        }
        return obj;
    }

    public static Collection e(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            throw l(e10);
        }
    }

    public static List f(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            throw l(e10);
        }
    }

    public static Map g(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            throw l(e10);
        }
    }

    public static int h(Object obj) {
        if (obj instanceof m) {
            return ((m) obj).getArity();
        }
        if (obj instanceof jk.a) {
            return 0;
        }
        if (obj instanceof jk.l) {
            return 1;
        }
        if (obj instanceof jk.p) {
            return 2;
        }
        if (obj instanceof jk.q) {
            return 3;
        }
        if (obj instanceof jk.r) {
            return 4;
        }
        if (obj instanceof jk.s) {
            return 5;
        }
        if (obj instanceof jk.t) {
            return 6;
        }
        if (obj instanceof jk.u) {
            return 7;
        }
        if (obj instanceof jk.v) {
            return 8;
        }
        if (obj instanceof jk.w) {
            return 9;
        }
        if (obj instanceof jk.b) {
            return 10;
        }
        if (obj instanceof jk.c) {
            return 11;
        }
        if (obj instanceof jk.d) {
            return 12;
        }
        if (obj instanceof jk.e) {
            return 13;
        }
        if (obj instanceof jk.f) {
            return 14;
        }
        if (obj instanceof jk.g) {
            return 15;
        }
        if (obj instanceof jk.h) {
            return 16;
        }
        if (obj instanceof jk.i) {
            return 17;
        }
        if (obj instanceof jk.j) {
            return 18;
        }
        if (obj instanceof jk.k) {
            return 19;
        }
        if (obj instanceof jk.m) {
            return 20;
        }
        if (obj instanceof jk.n) {
            return 21;
        }
        if (obj instanceof jk.o) {
            return 22;
        }
        return -1;
    }

    public static boolean i(Object obj, int i10) {
        if ((obj instanceof xj.g) && h(obj) == i10) {
            return true;
        }
        return false;
    }

    public static boolean j(Object obj) {
        if ((obj instanceof List) && (!(obj instanceof kk.a) || (obj instanceof kk.c))) {
            return true;
        }
        return false;
    }

    private static <T extends Throwable> T k(T t10) {
        return (T) r.o(t10, k0.class.getName());
    }

    public static ClassCastException l(ClassCastException classCastException) {
        throw ((ClassCastException) k(classCastException));
    }

    public static void m(Object obj, String str) {
        String name;
        if (obj == null) {
            name = "null";
        } else {
            name = obj.getClass().getName();
        }
        n(name + " cannot be cast to " + str);
    }

    public static void n(String str) {
        throw l(new ClassCastException(str));
    }
}
