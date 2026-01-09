package com.google.common.base;
/* compiled from: Preconditions.java */
/* loaded from: classes3.dex */
public final class o {
    private static String a(int i10, int i11, String str) {
        if (i10 < 0) {
            return t.b("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return t.b("%s (%s) must be less than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException("negative size: " + i11);
    }

    private static String b(int i10, int i11, String str) {
        if (i10 < 0) {
            return t.b("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return t.b("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException("negative size: " + i11);
    }

    private static String c(int i10, int i11, int i12) {
        if (i10 >= 0 && i10 <= i12) {
            if (i11 >= 0 && i11 <= i12) {
                return t.b("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            return b(i11, i12, "end index");
        }
        return b(i10, i12, "start index");
    }

    public static void d(boolean z10) {
        if (z10) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void e(boolean z10, Object obj) {
        if (z10) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    public static void f(boolean z10, String str, char c10) {
        if (z10) {
            return;
        }
        throw new IllegalArgumentException(t.b(str, Character.valueOf(c10)));
    }

    public static void g(boolean z10, String str, char c10, Object obj) {
        if (z10) {
            return;
        }
        throw new IllegalArgumentException(t.b(str, Character.valueOf(c10), obj));
    }

    public static void h(boolean z10, String str, int i10) {
        if (z10) {
            return;
        }
        throw new IllegalArgumentException(t.b(str, Integer.valueOf(i10)));
    }

    public static void i(boolean z10, String str, long j10) {
        if (z10) {
            return;
        }
        throw new IllegalArgumentException(t.b(str, Long.valueOf(j10)));
    }

    public static void j(boolean z10, String str, Object obj) {
        if (z10) {
            return;
        }
        throw new IllegalArgumentException(t.b(str, obj));
    }

    public static void k(boolean z10, String str, Object obj, Object obj2) {
        if (z10) {
            return;
        }
        throw new IllegalArgumentException(t.b(str, obj, obj2));
    }

    public static int l(int i10, int i11) {
        return m(i10, i11, "index");
    }

    public static int m(int i10, int i11, String str) {
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        throw new IndexOutOfBoundsException(a(i10, i11, str));
    }

    public static <T> T n(T t10) {
        t10.getClass();
        return t10;
    }

    public static <T> T o(T t10, Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static <T> T p(T t10, String str, Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(t.b(str, obj));
    }

    public static int q(int i10, int i11) {
        return r(i10, i11, "index");
    }

    public static int r(int i10, int i11, String str) {
        if (i10 >= 0 && i10 <= i11) {
            return i10;
        }
        throw new IndexOutOfBoundsException(b(i10, i11, str));
    }

    public static void s(int i10, int i11, int i12) {
        if (i10 >= 0 && i11 >= i10 && i11 <= i12) {
            return;
        }
        throw new IndexOutOfBoundsException(c(i10, i11, i12));
    }

    public static void t(boolean z10) {
        if (z10) {
            return;
        }
        throw new IllegalStateException();
    }

    public static void u(boolean z10, Object obj) {
        if (z10) {
            return;
        }
        throw new IllegalStateException(String.valueOf(obj));
    }

    public static void v(boolean z10, String str, int i10) {
        if (z10) {
            return;
        }
        throw new IllegalStateException(t.b(str, Integer.valueOf(i10)));
    }

    public static void w(boolean z10, String str, Object obj) {
        if (z10) {
            return;
        }
        throw new IllegalStateException(t.b(str, obj));
    }
}
