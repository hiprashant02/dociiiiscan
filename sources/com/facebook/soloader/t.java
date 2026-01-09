package com.facebook.soloader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import com.ironsource.b9;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: SoLoader.java */
/* loaded from: classes2.dex */
public class t {

    /* renamed from: b  reason: collision with root package name */
    static r f16014b;

    /* renamed from: l  reason: collision with root package name */
    private static int f16024l;

    /* renamed from: c  reason: collision with root package name */
    private static final ReentrantReadWriteLock f16015c = new ReentrantReadWriteLock();

    /* renamed from: d  reason: collision with root package name */
    static Context f16016d = null;

    /* renamed from: e  reason: collision with root package name */
    private static volatile z[] f16017e = null;

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicInteger f16018f = new AtomicInteger(0);

    /* renamed from: g  reason: collision with root package name */
    private static g9.g f16019g = null;

    /* renamed from: h  reason: collision with root package name */
    private static final HashSet<String> f16020h = new HashSet<>();

    /* renamed from: i  reason: collision with root package name */
    private static final Map<String, Object> f16021i = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    private static final Set<String> f16022j = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: k  reason: collision with root package name */
    private static boolean f16023k = true;

    /* renamed from: m  reason: collision with root package name */
    private static int f16025m = 0;

    /* renamed from: a  reason: collision with root package name */
    static final boolean f16013a = true;

    /* compiled from: SoLoader.java */
    /* loaded from: classes2.dex */
    public static final class a extends UnsatisfiedLinkError {
        a(Throwable th2, String str) {
            super("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil.j()) + " error: " + str);
            initCause(th2);
        }
    }

    private static void a(ArrayList<z> arrayList, int i10) {
        com.facebook.soloader.a aVar = new com.facebook.soloader.a(f16016d, i10);
        l.a("SoLoader", "Adding application source: " + aVar.toString());
        arrayList.add(0, aVar);
    }

    private static void b(Context context, ArrayList<z> arrayList, int i10) {
        if ((f16024l & 8) != 0) {
            File n10 = b0.n(context, "lib-main");
            try {
                if (n10.exists()) {
                    SysUtil.c(n10);
                    return;
                }
                return;
            } catch (Throwable th2) {
                l.h("SoLoader", "Failed to delete " + n10.getCanonicalPath(), th2);
                return;
            }
        }
        File file = new File(context.getApplicationInfo().sourceDir);
        ArrayList arrayList2 = new ArrayList();
        c cVar = new c(context, file, "lib-main", i10);
        arrayList2.add(cVar);
        l.a("SoLoader", "adding backup source from : " + cVar.toString());
        c(context, i10, arrayList2);
        arrayList.addAll(0, arrayList2);
    }

    private static void c(Context context, int i10, ArrayList<b0> arrayList) {
        if (context.getApplicationInfo().splitSourceDirs != null) {
            l.a("SoLoader", "adding backup sources from split apks");
            String[] strArr = context.getApplicationInfo().splitSourceDirs;
            int length = strArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                File file = new File(strArr[i11]);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("lib-");
                int i13 = i12 + 1;
                sb2.append(i12);
                c cVar = new c(context, file, sb2.toString(), i10);
                l.a("SoLoader", "adding backup source: " + cVar.toString());
                if (cVar.v()) {
                    arrayList.add(cVar);
                }
                i11++;
                i12 = i13;
            }
        }
    }

    private static void d(Context context, ArrayList<z> arrayList) {
        d dVar = new d(context);
        l.a("SoLoader", "validating/adding directApk source: " + dVar.toString());
        if (dVar.n()) {
            arrayList.add(0, dVar);
        }
    }

    private static void e(ArrayList<z> arrayList) {
        String str;
        if (SysUtil.k()) {
            str = "/system/lib64:/vendor/lib64";
        } else {
            str = "/system/lib:/vendor/lib";
        }
        String str2 = System.getenv("LD_LIBRARY_PATH");
        if (str2 != null && !str2.equals("")) {
            str = str2 + ":" + str;
        }
        for (String str3 : new HashSet(Arrays.asList(str.split(":")))) {
            l.a("SoLoader", "adding system library source: " + str3);
            arrayList.add(new e(new File(str3), 2));
        }
    }

    private static void f(Context context, ArrayList<z> arrayList) {
        a0 a0Var = new a0();
        l.a("SoLoader", "adding systemLoadWrapper source: " + a0Var);
        arrayList.add(0, a0Var);
    }

    private static void g() {
        if (r()) {
            return;
        }
        throw new IllegalStateException("SoLoader.init() not yet called");
    }

    private static void h(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        boolean z10;
        ReentrantReadWriteLock reentrantReadWriteLock = f16015c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (f16017e != null) {
                reentrantReadWriteLock.readLock().unlock();
                if (threadPolicy == null) {
                    threadPolicy = StrictMode.allowThreadDiskReads();
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (f16013a) {
                    Api18TraceUtils.a("SoLoader.loadLibrary[", str, b9.i.f23668e);
                }
                try {
                    reentrantReadWriteLock.readLock().lock();
                    try {
                        for (z zVar : f16017e) {
                            if (zVar.d(str, i10, threadPolicy) != 0) {
                                if (z10) {
                                    return;
                                }
                                return;
                            }
                        }
                        throw w.b(str, f16016d, f16017e);
                    } catch (IOException e10) {
                        x xVar = new x(str, e10.toString());
                        xVar.initCause(e10);
                        throw xVar;
                    }
                } finally {
                    if (f16013a) {
                        Api18TraceUtils.b();
                    }
                    if (z10) {
                        StrictMode.setThreadPolicy(threadPolicy);
                    }
                }
            }
            l.b("SoLoader", "Could not load: " + str + " because SoLoader is not initialized");
            throw new UnsatisfiedLinkError("SoLoader not initialized, couldn't find DSO to load: " + str);
        } finally {
            f16015c.readLock().unlock();
        }
    }

    private static int i(Context context) {
        int i10 = f16025m;
        if (i10 != 0) {
            return i10;
        }
        int i11 = 1;
        if (context == null) {
            l.a("SoLoader", "context is null, fallback to THIRD_PARTY_APP appType");
            return 1;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i12 = applicationInfo.flags;
        if ((i12 & 1) != 0) {
            if ((i12 & 128) != 0) {
                i11 = 3;
            } else {
                i11 = 2;
            }
        }
        l.a("SoLoader", "ApplicationInfo.flags is: " + applicationInfo.flags + " appType is: " + i11);
        return i11;
    }

    private static int j() {
        int i10 = f16025m;
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return 1;
            }
            throw new RuntimeException("Unsupported app type, we should not reach here");
        }
        return 0;
    }

    private static synchronized g9.f k() {
        g9.f fVar;
        synchronized (t.class) {
            g9.g gVar = f16019g;
            if (gVar == null) {
                fVar = null;
            } else {
                fVar = gVar.get();
            }
        }
        return fVar;
    }

    public static void l(Context context, int i10) {
        m(context, i10, null);
    }

    public static void m(Context context, int i10, r rVar) {
        if (r()) {
            l.g("SoLoader", "SoLoader already initialized");
            return;
        }
        l.g("SoLoader", "Initializing SoLoader: " + i10);
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            boolean o10 = o(context);
            f16023k = o10;
            if (o10) {
                int i11 = i(context);
                f16025m = i11;
                if ((i10 & 128) == 0 && SysUtil.l(context, i11)) {
                    i10 |= 8;
                }
                p(context, rVar);
                q(context, i10);
                l.f("SoLoader", "Init SoLoader delegate");
                f9.a.b(new p());
            } else {
                n();
                l.f("SoLoader", "Init System Loader delegate");
                f9.a.b(new f9.c());
            }
            l.g("SoLoader", "SoLoader initialized: " + i10);
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
        }
    }

    private static void n() {
        if (f16017e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f16015c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (f16017e != null) {
                reentrantReadWriteLock.writeLock().unlock();
                return;
            }
            f16017e = new z[0];
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th2) {
            f16015c.writeLock().unlock();
            throw th2;
        }
    }

    private static boolean o(Context context) {
        String str;
        Bundle bundle = null;
        try {
            str = context.getPackageName();
        } catch (Exception e10) {
            e = e10;
            str = null;
        }
        try {
            bundle = context.getPackageManager().getApplicationInfo(str, 128).metaData;
        } catch (Exception e11) {
            e = e11;
            l.h("SoLoader", "Unexpected issue with package manager (" + str + ")", e);
            return bundle == null ? true : true;
        }
        if (bundle == null && !bundle.getBoolean("com.facebook.soloader.enabled", true)) {
            return false;
        }
    }

    private static synchronized void p(Context context, r rVar) {
        synchronized (t.class) {
            if (context != null) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext == null) {
                        l.g("SoLoader", "context.getApplicationContext returned null, holding reference to original context.ApplicationSoSource fallbacks to: " + context.getApplicationInfo().nativeLibraryDir);
                    } else {
                        context = applicationContext;
                    }
                    f16016d = context;
                    f16019g = new g9.d(context);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (rVar == null && f16014b != null) {
                return;
            }
            if (rVar != null) {
                f16014b = rVar;
            } else {
                f16014b = new s();
            }
        }
    }

    private static void q(Context context, int i10) {
        boolean z10;
        if (f16017e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f16015c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (f16017e != null) {
                reentrantReadWriteLock.writeLock().unlock();
                return;
            }
            f16024l = i10;
            ArrayList arrayList = new ArrayList();
            if ((i10 & 512) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                f(context, arrayList);
            } else {
                e(arrayList);
                if (context != null) {
                    if ((i10 & 1) != 0) {
                        a(arrayList, j());
                        l.a("SoLoader", "Adding exo package source: lib-main");
                        arrayList.add(0, new i(context, "lib-main"));
                    } else {
                        if (SysUtil.l(context, f16025m)) {
                            d(context, arrayList);
                        }
                        a(arrayList, j());
                        b(context, arrayList, 1);
                    }
                }
            }
            z[] zVarArr = (z[]) arrayList.toArray(new z[arrayList.size()]);
            int y10 = y();
            int length = zVarArr.length;
            while (true) {
                int i11 = length - 1;
                if (length > 0) {
                    l.a("SoLoader", "Preparing SO source: " + zVarArr[i11]);
                    boolean z11 = f16013a;
                    if (z11) {
                        Api18TraceUtils.a("SoLoader", "_", zVarArr[i11].getClass().getSimpleName());
                    }
                    zVarArr[i11].e(y10);
                    if (z11) {
                        Api18TraceUtils.b();
                    }
                    length = i11;
                } else {
                    f16017e = zVarArr;
                    f16018f.getAndIncrement();
                    l.a("SoLoader", "init finish: " + f16017e.length + " SO sources prepared");
                    return;
                }
            }
        } finally {
            f16015c.writeLock().unlock();
        }
    }

    public static boolean r() {
        boolean z10 = true;
        if (f16017e != null) {
            return true;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f16015c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (f16017e == null) {
                z10 = false;
            }
            reentrantReadWriteLock.readLock().unlock();
            return z10;
        } catch (Throwable th2) {
            f16015c.readLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void s(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        w(str, null, null, i10 | 1, threadPolicy);
    }

    public static boolean t(String str) {
        if (f16023k) {
            return u(str, 0);
        }
        return f9.a.d(str);
    }

    public static boolean u(String str, int i10) {
        String str2;
        Boolean x10 = x(str);
        if (x10 != null) {
            return x10.booleanValue();
        }
        if (!f16023k) {
            return f9.a.d(str);
        }
        if (f16025m != 2) {
        }
        String b10 = m.b(str);
        if (b10 != null) {
            str2 = b10;
        } else {
            str2 = str;
        }
        return v(System.mapLibraryName(str2), str, b10, i10, null);
    }

    private static boolean v(String str, String str2, String str3, int i10, StrictMode.ThreadPolicy threadPolicy) {
        g9.f fVar = null;
        while (true) {
            try {
                return w(str, str2, str3, i10, threadPolicy);
            } catch (UnsatisfiedLinkError e10) {
                l.h("SoLoader", "Starting recovery for " + str, e10);
                f16015c.writeLock().lock();
                if (fVar == null) {
                    try {
                        try {
                            fVar = k();
                        } catch (NoBaseApkException e11) {
                            l.c("SoLoader", "Base APK not found during recovery", e11);
                            throw e11;
                        } catch (Exception e12) {
                            l.c("SoLoader", "Got an exception during recovery, will throw the initial error instead", e12);
                            throw e10;
                        }
                    } catch (Throwable th2) {
                        f16015c.writeLock().unlock();
                        throw th2;
                    }
                }
                if (fVar != null && fVar.a(e10, f16017e)) {
                    f16018f.getAndIncrement();
                    l.g("SoLoader", "Attempting to load library again");
                    f16015c.writeLock().unlock();
                } else {
                    f16015c.writeLock().unlock();
                    l.g("SoLoader", "Failed to recover");
                    throw e10;
                }
            }
        }
        f16015c.writeLock().unlock();
        l.g("SoLoader", "Failed to recover");
        throw e10;
    }

    private static boolean w(String str, String str2, String str3, int i10, StrictMode.ThreadPolicy threadPolicy) {
        boolean z10;
        Object obj;
        boolean z11 = false;
        if (!TextUtils.isEmpty(str2) && f16022j.contains(str2)) {
            return false;
        }
        synchronized (t.class) {
            HashSet<String> hashSet = f16020h;
            if (hashSet.contains(str)) {
                if (str3 == null) {
                    return false;
                }
                z10 = true;
            } else {
                z10 = false;
            }
            Map<String, Object> map = f16021i;
            if (map.containsKey(str)) {
                obj = map.get(str);
            } else {
                Object obj2 = new Object();
                map.put(str, obj2);
                obj = obj2;
            }
            ReentrantReadWriteLock reentrantReadWriteLock = f16015c;
            reentrantReadWriteLock.readLock().lock();
            try {
                synchronized (obj) {
                    if (!z10) {
                        synchronized (t.class) {
                            if (hashSet.contains(str)) {
                                if (str3 == null) {
                                    reentrantReadWriteLock.readLock().unlock();
                                    return false;
                                }
                                z10 = true;
                            }
                            if (!z10) {
                                try {
                                    l.a("SoLoader", "About to load: " + str);
                                    h(str, i10, threadPolicy);
                                    l.a("SoLoader", "Loaded: " + str);
                                    synchronized (t.class) {
                                        hashSet.add(str);
                                    }
                                } catch (UnsatisfiedLinkError e10) {
                                    String message = e10.getMessage();
                                    if (message != null && message.contains("unexpected e_machine:")) {
                                        throw new a(e10, message.substring(message.lastIndexOf("unexpected e_machine:")));
                                    }
                                    throw e10;
                                }
                            }
                        }
                    }
                    if ((i10 & 16) == 0) {
                        if (!TextUtils.isEmpty(str2) && f16022j.contains(str2)) {
                            z11 = true;
                        }
                        if (str3 != null && !z11) {
                            boolean z12 = f16013a;
                            if (z12) {
                                Api18TraceUtils.a("MergedSoMapping.invokeJniOnload[", str2, b9.i.f23668e);
                            }
                            try {
                                try {
                                    l.a("SoLoader", "About to merge: " + str2 + " / " + str);
                                    m.a(str2);
                                    f16022j.add(str2);
                                    if (z12) {
                                        Api18TraceUtils.b();
                                    }
                                } catch (UnsatisfiedLinkError e11) {
                                    throw new RuntimeException("Failed to call JNI_OnLoad from '" + str2 + "', which has been merged into '" + str + "'.  See comment for details.", e11);
                                }
                            } catch (Throwable th2) {
                                if (f16013a) {
                                    Api18TraceUtils.b();
                                }
                                throw th2;
                            }
                        }
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    return !z10;
                }
            } catch (Throwable th3) {
                f16015c.readLock().unlock();
                throw th3;
            }
        }
    }

    private static Boolean x(String str) {
        Boolean valueOf;
        if (f16017e == null) {
            ReentrantReadWriteLock reentrantReadWriteLock = f16015c;
            reentrantReadWriteLock.readLock().lock();
            try {
                if (f16017e == null) {
                    if ("http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                        g();
                    } else {
                        synchronized (t.class) {
                            boolean z10 = !f16020h.contains(str);
                            if (z10) {
                                System.loadLibrary(str);
                            }
                            valueOf = Boolean.valueOf(z10);
                        }
                        reentrantReadWriteLock.readLock().unlock();
                        return valueOf;
                    }
                }
                reentrantReadWriteLock.readLock().unlock();
                return null;
            } catch (Throwable th2) {
                f16015c.readLock().unlock();
                throw th2;
            }
        }
        return null;
    }

    private static int y() {
        int i10;
        ReentrantReadWriteLock reentrantReadWriteLock = f16015c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            int i11 = f16024l;
            if ((i11 & 2) != 0) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 256) != 0) {
                i10 |= 4;
            }
            reentrantReadWriteLock.writeLock().unlock();
            return i10;
        } catch (Throwable th2) {
            f16015c.writeLock().unlock();
            throw th2;
        }
    }
}
