package com.apm.insight.g;

import android.os.Looper;
import android.os.SystemClock;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.ICrashFilter;
import com.apm.insight.IOOMCallback;
import com.apm.insight.e;
import com.apm.insight.k.h;
import com.apm.insight.l.e;
import com.apm.insight.l.f;
import com.apm.insight.l.j;
import com.apm.insight.l.m;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.k;
import com.apm.insight.runtime.n;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
/* compiled from: CrashCatchDispatcher.java */
/* loaded from: classes.dex */
public final class a implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    private static a f8945a = null;

    /* renamed from: i  reason: collision with root package name */
    private static volatile boolean f8946i = false;

    /* renamed from: j  reason: collision with root package name */
    private static volatile ThreadLocal<Boolean> f8947j = new ThreadLocal<>();

    /* renamed from: l  reason: collision with root package name */
    private static ArrayList<b> f8948l = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f8949b;

    /* renamed from: c  reason: collision with root package name */
    private c f8950c;

    /* renamed from: d  reason: collision with root package name */
    private c f8951d;

    /* renamed from: e  reason: collision with root package name */
    private volatile int f8952e = 0;

    /* renamed from: f  reason: collision with root package name */
    private volatile int f8953f = 0;

    /* renamed from: g  reason: collision with root package name */
    private ConcurrentHashMap<String, Object> f8954g = new ConcurrentHashMap<>();

    /* renamed from: h  reason: collision with root package name */
    private ConcurrentHashMap<String, Object> f8955h = new ConcurrentHashMap<>();

    /* renamed from: k  reason: collision with root package name */
    private JSONArray f8956k;

    private a() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            this.f8949b = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    public static a a() {
        if (f8945a == null) {
            f8945a = new a();
        }
        return f8945a;
    }

    private void c(Thread thread, Throwable th2) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f8949b;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th2);
    }

    private void d() {
        synchronized (this) {
            this.f8953f--;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (this.f8953f != 0 && SystemClock.uptimeMillis() - uptimeMillis < 10000) {
            SystemClock.sleep(50L);
        }
    }

    private static void e() {
        File a10 = j.a(e.g());
        File a11 = j.a();
        if (f.b(a10) && f.b(a11)) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (!h.a() && SystemClock.uptimeMillis() - uptimeMillis < 10000) {
            try {
                SystemClock.sleep(500L);
            } catch (Throwable unused) {
            }
        }
    }

    private static int f() {
        int i10 = 0;
        for (int i11 = 0; i11 < f8948l.size(); i11++) {
            try {
                try {
                    i10 |= f8948l.get(i11).a();
                } catch (Throwable th2) {
                    com.apm.insight.c.a();
                    k.a(th2, "NPTH_CATCH");
                }
            } catch (Throwable unused) {
            }
        }
        return i10;
    }

    private static Throwable g() {
        for (int i10 = 0; i10 < f8948l.size(); i10++) {
            try {
                f8948l.get(i10);
            } catch (Throwable unused) {
            }
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            try {
                Looper.loop();
                return null;
            } catch (Throwable th2) {
                return th2;
            }
        }
        return null;
    }

    public final void b(c cVar) {
        this.f8951d = cVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        do {
            th2 = a(thread, th2);
        } while (th2 != null);
    }

    private static boolean b(Thread thread, Throwable th2) {
        ICrashFilter b10 = e.b().b();
        if (b10 != null) {
            try {
                if (!b10.onJavaCrashFilter(th2, thread)) {
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    public static void c(final String str) {
        if (str == null) {
            return;
        }
        try {
            n.a().a(new Runnable() { // from class: com.apm.insight.g.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.apm.insight.entity.a aVar = new com.apm.insight.entity.a();
                        aVar.a("data", (Object) str);
                        aVar.a("userdefine", (Object) 1);
                        com.apm.insight.entity.a a10 = com.apm.insight.runtime.a.f.a().a(CrashType.CUSTOM_JAVA, aVar);
                        if (a10 != null) {
                            com.apm.insight.k.d.a().c(a10.c());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static boolean c() {
        Boolean bool = f8947j.get();
        return bool != null && bool.booleanValue();
    }

    public final void a(c cVar) {
        this.f8950c = cVar;
    }

    public final boolean b(String str) {
        return this.f8954g.containsKey(str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:5|(1:7)|8|(1:162)(1:12)|(2:13|14)|(3:149|150|(23:152|17|18|(2:146|147)(2:20|21)|22|23|(15:(1:26)|76|77|78|(1:80)(1:139)|(2:(2:134|135)(1:132)|133)(1:83)|84|(1:86)(1:129)|(3:89|90|91)|96|97|(2:99|(4:102|103|104|(4:(2:108|109)|110|42|43)(3:1a7|115|116)))|123|(3:125|(1:127)|104)|(0)(0))|142|77|78|(0)(0)|(0)|(0)(0)|133|84|(0)(0)|(3:89|90|91)|96|97|(0)|123|(0)|(0)(0)))|16|17|18|(0)(0)|22|23|(0)|142|77|78|(0)(0)|(0)|(0)(0)|133|84|(0)(0)|(0)|96|97|(0)|123|(0)|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(30:5|(1:7)|8|(1:162)(1:12)|13|14|(3:149|150|(23:152|17|18|(2:146|147)(2:20|21)|22|23|(15:(1:26)|76|77|78|(1:80)(1:139)|(2:(2:134|135)(1:132)|133)(1:83)|84|(1:86)(1:129)|(3:89|90|91)|96|97|(2:99|(4:102|103|104|(4:(2:108|109)|110|42|43)(3:1a7|115|116)))|123|(3:125|(1:127)|104)|(0)(0))|142|77|78|(0)(0)|(0)|(0)(0)|133|84|(0)(0)|(3:89|90|91)|96|97|(0)|123|(0)|(0)(0)))|16|17|18|(0)(0)|22|23|(0)|142|77|78|(0)(0)|(0)|(0)(0)|133|84|(0)(0)|(0)|96|97|(0)|123|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01bb, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01bc, code lost:
        r2 = r9;
        r5 = r11;
        r4 = 1;
        r19 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a8, code lost:
        if (com.apm.insight.e.i().isCrashIgnored(r10) != false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x018a, code lost:
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d0 A[Catch: all -> 0x01fd, TRY_LEAVE, TryCatch #13 {all -> 0x01fd, blocks: (B:105:0x01ca, B:107:0x01d0), top: B:170:0x01ca }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cf A[Catch: all -> 0x01bb, TRY_ENTER, TryCatch #12 {all -> 0x01bb, blocks: (B:43:0x00b0, B:59:0x00ec, B:58:0x00d1, B:57:0x00cf), top: B:168:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0132 A[Catch: all -> 0x011a, TRY_LEAVE, TryCatch #11 {all -> 0x011a, blocks: (B:66:0x0116, B:69:0x011c, B:71:0x0132), top: B:166:0x0116 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0164 A[Catch: all -> 0x018a, TryCatch #3 {all -> 0x018a, blocks: (B:75:0x0145, B:78:0x0164, B:80:0x0168), top: B:150:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a7  */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.apm.insight.g.a] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r5v13, types: [long] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Throwable a(java.lang.Thread r21, java.lang.Throwable r22) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.g.a.a(java.lang.Thread, java.lang.Throwable):java.lang.Throwable");
    }

    public static boolean b() {
        return f8946i;
    }

    private String a(File file, Throwable th2, Thread thread, boolean z10) {
        String absolutePath = file.getAbsolutePath();
        this.f8955h.put(file.getName(), file);
        try {
            file.getParentFile().mkdirs();
            file.createNewFile();
            NativeImpl.c(absolutePath);
        } catch (Throwable unused) {
        }
        String str = null;
        if (z10) {
            int h10 = NativeImpl.h(absolutePath);
            if (h10 > 0) {
                try {
                    NativeImpl.a(h10, com.apm.insight.l.a.d(e.g()));
                    NativeImpl.a(h10, "\n");
                    NativeImpl.a(h10, th2.getMessage());
                    NativeImpl.a(h10, "\n");
                    NativeImpl.a(h10, th2.getClass().getName());
                    if (th2.getMessage() != null) {
                        NativeImpl.a(h10, ": ");
                        NativeImpl.a(h10, th2.getMessage());
                    }
                    NativeImpl.a(h10, "\n");
                    NativeImpl.a(h10, thread.getName());
                    NativeImpl.a(h10, "\n");
                } catch (Throwable unused2) {
                }
                try {
                    NativeImpl.a(h10, "stack:");
                    NativeImpl.a(h10, "\n");
                } catch (Throwable unused3) {
                }
                m.a(th2, h10);
                NativeImpl.b(h10);
            }
        } else {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                try {
                    fileOutputStream.write((com.apm.insight.l.a.d(e.g()) + "\n").getBytes());
                    fileOutputStream.write((th2.getMessage() + "\n").getBytes());
                    fileOutputStream.write((th2 + "\n").getBytes());
                    fileOutputStream.write((thread.getName() + "\n").getBytes());
                } catch (Throwable unused4) {
                }
                try {
                    fileOutputStream.write("stack:\n".getBytes());
                } catch (Throwable unused5) {
                }
                try {
                    str = m.a(th2, new PrintStream(fileOutputStream), Looper.getMainLooper() == Looper.myLooper() ? new e.a() { // from class: com.apm.insight.g.a.1

                        /* renamed from: a  reason: collision with root package name */
                        private boolean f8957a = false;

                        @Override // com.apm.insight.l.e.a
                        public final boolean a(String str2) {
                            if (!this.f8957a && str2.contains("android.os.Looper.loop")) {
                                this.f8957a = true;
                            }
                            if (!this.f8957a) {
                                return true;
                            }
                            return false;
                        }
                    } : new e.a());
                    com.apm.insight.a.a((Closeable) fileOutputStream);
                } catch (Throwable th3) {
                    try {
                        th2.printStackTrace(new PrintStream(fileOutputStream));
                    } catch (Throwable th4) {
                        try {
                            fileOutputStream.write("err:\n".getBytes());
                            fileOutputStream.write((th3 + "\n").getBytes());
                            fileOutputStream.write((th4 + "\n").getBytes());
                        } catch (Throwable unused6) {
                        }
                    }
                }
                com.apm.insight.a.a((Closeable) fileOutputStream);
            } catch (Throwable unused7) {
            }
        }
        return str;
    }

    public final void a(Thread thread, Throwable th2, boolean z10, com.apm.insight.entity.a aVar) {
        List<ICrashCallback> c10;
        CrashType crashType;
        if (z10) {
            c10 = com.apm.insight.runtime.m.a().b();
            crashType = CrashType.LAUNCH;
        } else {
            c10 = com.apm.insight.runtime.m.a().c();
            crashType = CrashType.JAVA;
        }
        for (ICrashCallback iCrashCallback : c10) {
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(crashType, m.a(th2), thread, this.f8956k);
                } else {
                    iCrashCallback.onCrash(crashType, m.a(th2), thread);
                }
                aVar.b("callback_cost_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            } catch (Throwable th3) {
                com.apm.insight.a.b(th3);
                aVar.b("callback_err_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
        }
    }

    private void a(Thread thread, Throwable th2, boolean z10, long j10) {
        List<IOOMCallback> a10 = com.apm.insight.runtime.m.a().a();
        CrashType crashType = z10 ? CrashType.LAUNCH : CrashType.JAVA;
        for (IOOMCallback iOOMCallback : a10) {
            try {
                if (iOOMCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iOOMCallback).a(crashType, th2, thread, j10, this.f8956k);
                } else {
                    iOOMCallback.onCrash(crashType, th2, thread, j10);
                }
            } catch (Throwable th3) {
                com.apm.insight.a.b(th3);
            }
        }
    }

    public final void a(String str) {
        this.f8954g.put(str, new Object());
    }

    public static void a(final Throwable th2) {
        if (th2 == null) {
            return;
        }
        try {
            n.a().a(new Runnable() { // from class: com.apm.insight.g.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.apm.insight.entity.a a10 = com.apm.insight.entity.a.a(System.currentTimeMillis(), com.apm.insight.e.g(), th2);
                        a10.a("userdefine", (Object) 1);
                        com.apm.insight.entity.a a11 = com.apm.insight.runtime.a.f.a().a(CrashType.CUSTOM_JAVA, a10);
                        if (a11 != null) {
                            com.apm.insight.k.d.a().c(a11.c());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
