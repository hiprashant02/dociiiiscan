package y1;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* compiled from: Trace.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static long f54991a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f54992b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f54993c;

    public static void a(String str) {
        b.a(h(str));
    }

    public static void b() {
        b.b();
    }

    private static void c(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static boolean d() {
        if (Build.VERSION.SDK_INT >= 29) {
            return e.a();
        }
        return e();
    }

    private static boolean e() {
        try {
            if (f54992b == null) {
                f54991a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f54992b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f54992b.invoke(null, Long.valueOf(f54991a))).booleanValue();
        } catch (Exception e10) {
            c("isTagEnabled", e10);
            return false;
        }
    }

    public static void f(String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            e.b(h(str), i10);
        } else {
            g(h(str), i10);
        }
    }

    private static void g(String str, int i10) {
        try {
            if (f54993c == null) {
                f54993c = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            f54993c.invoke(null, Long.valueOf(f54991a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            c("traceCounter", e10);
        }
    }

    private static String h(String str) {
        if (str.length() <= 127) {
            return str;
        }
        return str.substring(0, 127);
    }
}
