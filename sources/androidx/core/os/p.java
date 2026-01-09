package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;
/* compiled from: TraceCompat.java */
@Deprecated
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    private static long f4690a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f4691b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f4692c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f4693d;

    /* renamed from: e  reason: collision with root package name */
    private static Method f4694e;

    /* compiled from: TraceCompat.java */
    /* loaded from: classes.dex */
    static class a {
        static void a(String str) {
            Trace.beginSection(str);
        }

        static void b() {
            Trace.endSection();
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f4690a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f4691b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f4692c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f4693d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f4694e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e10) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e10);
            }
        }
    }

    public static void a(String str) {
        a.a(str);
    }

    public static void b() {
        a.b();
    }
}
