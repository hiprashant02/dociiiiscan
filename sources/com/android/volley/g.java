package com.android.volley;

import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.internal.ads.zzapv;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
/* compiled from: VolleyLog.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static String f8727a = "Volley";

    /* renamed from: b  reason: collision with root package name */
    public static boolean f8728b = Log.isLoggable(zzapv.zza, 2);

    /* renamed from: c  reason: collision with root package name */
    private static final String f8729c = g.class.getName();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VolleyLog.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: c  reason: collision with root package name */
        public static final boolean f8730c = g.f8728b;

        /* renamed from: a  reason: collision with root package name */
        private final List<C0147a> f8731a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private boolean f8732b = false;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: VolleyLog.java */
        /* renamed from: com.android.volley.g$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0147a {

            /* renamed from: a  reason: collision with root package name */
            public final String f8733a;

            /* renamed from: b  reason: collision with root package name */
            public final long f8734b;

            /* renamed from: c  reason: collision with root package name */
            public final long f8735c;

            public C0147a(String str, long j10, long j11) {
                this.f8733a = str;
                this.f8734b = j10;
                this.f8735c = j11;
            }
        }

        private long c() {
            if (this.f8731a.size() == 0) {
                return 0L;
            }
            long j10 = this.f8731a.get(0).f8735c;
            List<C0147a> list = this.f8731a;
            return list.get(list.size() - 1).f8735c - j10;
        }

        public synchronized void a(String str, long j10) {
            if (!this.f8732b) {
                this.f8731a.add(new C0147a(str, j10, SystemClock.elapsedRealtime()));
            } else {
                throw new IllegalStateException("Marker added to finished log");
            }
        }

        public synchronized void b(String str) {
            this.f8732b = true;
            long c10 = c();
            if (c10 <= 0) {
                return;
            }
            long j10 = this.f8731a.get(0).f8735c;
            g.b("(%-4d ms) %s", Long.valueOf(c10), str);
            for (C0147a c0147a : this.f8731a) {
                long j11 = c0147a.f8735c;
                g.b("(+%-4d) [%2d] %s", Long.valueOf(j11 - j10), Long.valueOf(c0147a.f8734b), c0147a.f8733a);
                j10 = j11;
            }
        }

        protected void finalize() {
            if (!this.f8732b) {
                b("Request on the loose");
                g.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
            }
        }
    }

    private static String a(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i10 = 2;
        while (true) {
            if (i10 < stackTrace.length) {
                if (!stackTrace[i10].getClassName().equals(f8729c)) {
                    String className = stackTrace[i10].getClassName();
                    String substring = className.substring(className.lastIndexOf(46) + 1);
                    str2 = substring.substring(substring.lastIndexOf(36) + 1) + "." + stackTrace[i10].getMethodName();
                    break;
                }
                i10++;
            } else {
                str2 = "<unknown>";
                break;
            }
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    public static void b(String str, Object... objArr) {
        Log.d(f8727a, a(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        Log.e(f8727a, a(str, objArr));
    }

    public static void d(Throwable th2, String str, Object... objArr) {
        Log.e(f8727a, a(str, objArr), th2);
    }

    public static void e(String str, Object... objArr) {
        if (f8728b) {
            Log.v(f8727a, a(str, objArr));
        }
    }

    public static void f(String str, Object... objArr) {
        Log.wtf(f8727a, a(str, objArr));
    }
}
