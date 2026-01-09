package com.apm.insight.k;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.b;
import com.apm.insight.k.c;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.n;
import com.apm.insight.runtime.q;
import com.google.android.gms.ads.RequestConfiguration;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.zk;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: CrashFileCollector.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b  reason: collision with root package name */
    private static volatile b f9000b;

    /* renamed from: a  reason: collision with root package name */
    private Context f9001a;

    /* renamed from: f  reason: collision with root package name */
    private C0149b f9005f;

    /* renamed from: g  reason: collision with root package name */
    private HashMap<String, C0149b> f9006g;

    /* renamed from: c  reason: collision with root package name */
    private List<File> f9002c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private List<File> f9003d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private int f9004e = -1;

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f9007h = false;

    /* renamed from: i  reason: collision with root package name */
    private Runnable f9008i = new Runnable() { // from class: com.apm.insight.k.b.1
        @Override // java.lang.Runnable
        public final void run() {
            b.this.f();
        }
    };

    /* renamed from: j  reason: collision with root package name */
    private Runnable f9009j = new Runnable() { // from class: com.apm.insight.k.b.2
        @Override // java.lang.Runnable
        public final void run() {
            b.this.d();
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CrashFileCollector.java */
    /* renamed from: com.apm.insight.k.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0149b {

        /* renamed from: a  reason: collision with root package name */
        String f9024a;

        /* renamed from: d  reason: collision with root package name */
        a f9027d;

        /* renamed from: e  reason: collision with root package name */
        a f9028e;

        /* renamed from: b  reason: collision with root package name */
        List<a> f9025b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        List<a> f9026c = new ArrayList();

        /* renamed from: f  reason: collision with root package name */
        boolean f9029f = false;

        /* renamed from: g  reason: collision with root package name */
        int f9030g = 0;

        C0149b(String str) {
            this.f9024a = str;
        }
    }

    private b(Context context) {
        this.f9001a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (!this.f9007h && this.f9006g != null) {
            if (!com.apm.insight.l.k.b(this.f9001a)) {
                e();
            }
            boolean z10 = false;
            if (this.f9004e == -1) {
                if (com.apm.insight.runtime.a.a() && com.apm.insight.runtime.a.f()) {
                    this.f9004e = 1;
                } else {
                    this.f9004e = 0;
                }
            }
            if (this.f9004e == 1) {
                z10 = true;
            }
            com.apm.insight.runtime.g gVar = new com.apm.insight.runtime.g(this.f9001a);
            for (C0149b c0149b : this.f9006g.values()) {
                b(c0149b, z10, gVar);
            }
            for (C0149b c0149b2 : this.f9006g.values()) {
                a(c0149b2, z10, gVar);
            }
            for (C0149b c0149b3 : this.f9006g.values()) {
                com.apm.insight.l.f.a(com.apm.insight.l.j.a(this.f9001a, c0149b3.f9024a));
            }
            gVar.a();
            com.apm.insight.runtime.b.a();
            e();
        }
    }

    private void e() {
        this.f9007h = true;
        this.f9006g = null;
        NativeImpl.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.f9007h) {
            return;
        }
        if (com.apm.insight.l.k.b(this.f9001a) && (System.currentTimeMillis() - com.apm.insight.e.j() > TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL || !com.apm.insight.e.i().isApmExists() || Npth.hasCrash())) {
            d();
        } else {
            n.a().a(this.f9008i, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
        }
    }

    private void g() {
        File[] listFiles = com.apm.insight.l.j.i(this.f9001a).listFiles();
        if (listFiles == null) {
            return;
        }
        for (int i10 = 0; i10 < listFiles.length && i10 < 5; i10++) {
            File file = listFiles[i10];
            if (file.getName().endsWith(".atmp")) {
                com.apm.insight.a.a.a();
                file.getAbsolutePath();
            } else {
                try {
                    com.apm.insight.f.b c10 = com.apm.insight.l.f.c(file.getAbsolutePath());
                    if (c10 != null) {
                        if (c10.b() != null) {
                            c10.b().put("upload_scene", "launch_scan");
                        }
                        if (e.a(e.d(), c10.e(), c10.d(), c10.f(), c10.g())) {
                            com.apm.insight.l.f.a(file);
                            String c11 = c10.c();
                            if (!TextUtils.isEmpty(c11)) {
                                com.apm.insight.l.f.a(new File(c11));
                            }
                        }
                    } else {
                        com.apm.insight.l.f.a(file);
                    }
                } catch (Throwable th2) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.k.a(th2, "NPTH_CATCH");
                }
            }
        }
    }

    public static b a() {
        if (f9000b == null) {
            synchronized (b.class) {
                if (f9000b == null) {
                    f9000b = new b(com.apm.insight.e.g());
                }
            }
        }
        return f9000b;
    }

    public final void b() {
        try {
            if (!this.f9007h && com.apm.insight.l.a.c(com.apm.insight.e.g())) {
                n.a().a(this.f9009j);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean c() {
        return this.f9007h;
    }

    private void b(HashMap<String, C0149b> hashMap) {
        File[] listFiles = com.apm.insight.l.j.d(this.f9001a).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (int i10 = 0; i10 < listFiles.length && i10 < 5; i10++) {
            File file = listFiles[i10];
            try {
                if (!file.isDirectory()) {
                    com.apm.insight.l.f.a(file);
                } else if (file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    C0149b c0149b = hashMap.get(name);
                    if (c0149b == null) {
                        c0149b = new C0149b(name);
                        hashMap.put(name, c0149b);
                    }
                    c0149b.f9026c.add(new a(file, CrashType.NATIVE));
                } else {
                    com.apm.insight.l.f.a(file);
                }
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.k.a(th2, "NPTH_CATCH");
                com.apm.insight.l.f.a(file);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CrashFileCollector.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        File f9019a;

        /* renamed from: b  reason: collision with root package name */
        long f9020b;

        /* renamed from: c  reason: collision with root package name */
        long f9021c;

        /* renamed from: d  reason: collision with root package name */
        CrashType f9022d;

        /* renamed from: e  reason: collision with root package name */
        String f9023e;

        a(File file, CrashType crashType) {
            this.f9020b = -1L;
            this.f9021c = -1L;
            this.f9019a = file;
            this.f9022d = crashType;
            this.f9023e = file.getName();
        }

        a(File file, long j10, CrashType crashType) {
            this.f9021c = -1L;
            this.f9019a = file;
            this.f9020b = j10;
            this.f9022d = crashType;
            this.f9023e = file.getName();
        }
    }

    public final void a(boolean z10) {
        if (!Npth.isStopUpload() && z10) {
            if (this.f9005f == null) {
                this.f9005f = new C0149b("old_uuid");
                HashMap<String, C0149b> hashMap = new HashMap<>();
                this.f9006g = hashMap;
                a(hashMap);
                a(this.f9006g, this.f9005f);
                com.apm.insight.l.f.a(com.apm.insight.l.j.b(this.f9001a));
                b(this.f9006g);
                b(this.f9005f, true, null);
                a(this.f9005f, true, null);
                this.f9005f = null;
                if (this.f9006g.isEmpty()) {
                    e();
                } else {
                    f();
                }
            }
            g();
            com.apm.insight.a.c();
        }
    }

    private void b(final C0149b c0149b, boolean z10, com.apm.insight.runtime.g gVar) {
        Iterator<a> it2;
        boolean z11;
        JSONObject a10;
        a aVar;
        if (c0149b.f9026c.size() <= 1 && c0149b.f9026c.isEmpty()) {
            c0149b.f9028e = c0149b.f9027d;
            return;
        }
        boolean b10 = com.apm.insight.l.k.b(this.f9001a);
        c0149b.f9028e = c0149b.f9027d;
        com.apm.insight.nativecrash.a aVar2 = new com.apm.insight.nativecrash.a(this.f9001a);
        Iterator<a> it3 = c0149b.f9026c.iterator();
        while (it3.hasNext()) {
            a next = it3.next();
            final File file = next.f9019a;
            try {
                aVar2.a(file);
                a10 = a(aVar2);
            } catch (Throwable th2) {
                th = th2;
                it2 = it3;
            }
            if (a10 != null && a10.length() != 0) {
                if (a10.length() != 0) {
                    if (!z10) {
                        long optLong = a10.optLong("crash_time");
                        try {
                            aVar = c0149b.f9028e;
                        } catch (Throwable th3) {
                            th = th3;
                            it2 = it3;
                            z11 = b10;
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.k.a(th, "NPTH_CATCH");
                            com.apm.insight.l.f.a(file);
                            b10 = z11;
                            it3 = it2;
                        }
                        if (aVar == null) {
                            c0149b.f9028e = next;
                            c0149b.f9029f = true;
                            if (gVar == null || gVar.a("default")) {
                                it2 = it3;
                                z11 = b10;
                            } else {
                                aVar2.i();
                            }
                        } else {
                            it2 = it3;
                            try {
                            } catch (Throwable th4) {
                                th = th4;
                                z11 = b10;
                            }
                            if (c0149b.f9029f) {
                                z11 = b10;
                            } else {
                                z11 = b10;
                                try {
                                } catch (Throwable th5) {
                                    th = th5;
                                    com.apm.insight.c.a();
                                    com.apm.insight.runtime.k.a(th, "NPTH_CATCH");
                                    com.apm.insight.l.f.a(file);
                                    b10 = z11;
                                    it3 = it2;
                                }
                                if (optLong < aVar.f9020b) {
                                    c0149b.f9028e = next;
                                    if (gVar != null && !gVar.a("default")) {
                                        aVar2.i();
                                        b10 = z11;
                                        it3 = it2;
                                    } else {
                                        a(file);
                                        c0149b.f9029f = true;
                                    }
                                }
                            }
                            com.apm.insight.entity.a.a(a10, "filters", zk.f28659b, String.valueOf(a10.optJSONObject("header").opt(zk.f28659b)));
                            a10.optJSONObject("header").put(zk.f28659b, 2010);
                        }
                    } else {
                        it2 = it3;
                        z11 = b10;
                        if (gVar != null && !gVar.a("default")) {
                            aVar2.i();
                        }
                    }
                    com.apm.insight.entity.a.a(a10, "filters", "start_uuid", c0149b.f9024a);
                    com.apm.insight.entity.a.a(a10, "filters", "crash_thread_name", a10.optString("crash_thread_name", "unknown"));
                    if (z11) {
                        try {
                            c.a aVar3 = new c.a(a10, CrashType.NATIVE);
                            com.apm.insight.entity.b.a(a10, com.apm.insight.entity.b.a(aVar3.c(), aVar3.a(), q.a().b(aVar3.b() == -1 ? System.currentTimeMillis() : aVar3.b())), new b.a() { // from class: com.apm.insight.k.b.4
                                @Override // com.apm.insight.entity.b.a
                                public final void a(JSONObject jSONObject) {
                                    d.a();
                                    d.a(jSONObject, file, com.apm.insight.l.j.a(b.this.f9001a, c0149b.f9024a));
                                }
                            });
                            if (!aVar2.i()) {
                                aVar2.f();
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.k.a(th, "NPTH_CATCH");
                            com.apm.insight.l.f.a(file);
                            b10 = z11;
                            it3 = it2;
                        }
                    }
                    c.a(CrashType.NATIVE, a10);
                } else {
                    it2 = it3;
                    z11 = b10;
                }
                b10 = z11;
                it3 = it2;
            }
            it2 = it3;
            z11 = b10;
            aVar2.i();
            b10 = z11;
            it3 = it2;
        }
    }

    private void a(HashMap<String, C0149b> hashMap) {
        File[] listFiles = com.apm.insight.l.j.f(this.f9001a).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (int i10 = 0; i10 < listFiles.length && i10 < 5; i10++) {
            File file = listFiles[i10];
            try {
                if (!file.isDirectory()) {
                    com.apm.insight.l.f.a(file);
                } else if (file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    C0149b c0149b = hashMap.get(name);
                    if (c0149b == null) {
                        c0149b = new C0149b(name);
                        hashMap.put(name, c0149b);
                    }
                    JSONArray a10 = com.apm.insight.nativecrash.b.a(com.apm.insight.l.j.l(file), com.apm.insight.l.j.m(file));
                    int length = a10.length();
                    c0149b.f9030g = length;
                    if (length > 0) {
                        try {
                            com.apm.insight.l.f.a(com.apm.insight.l.j.n(file), a10);
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    com.apm.insight.l.f.a(file);
                }
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.k.a(th2, "NPTH_CATCH");
                com.apm.insight.l.f.a(file);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d2 A[Catch: all -> 0x012e, TryCatch #1 {all -> 0x012e, blocks: (B:9:0x0023, B:11:0x0031, B:12:0x0036, B:15:0x003e, B:18:0x004e, B:20:0x0054, B:21:0x0059, B:23:0x0065, B:25:0x0070, B:29:0x008a, B:55:0x00d4, B:57:0x00dc, B:58:0x00e4, B:60:0x00ef, B:68:0x0107, B:63:0x00f9, B:65:0x00fd, B:67:0x0105, B:52:0x00cc, B:53:0x00cf, B:54:0x00d2, B:36:0x00a3, B:39:0x00ad, B:42:0x00b7, B:70:0x012a, B:27:0x007c), top: B:76:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dc A[Catch: all -> 0x012e, TryCatch #1 {all -> 0x012e, blocks: (B:9:0x0023, B:11:0x0031, B:12:0x0036, B:15:0x003e, B:18:0x004e, B:20:0x0054, B:21:0x0059, B:23:0x0065, B:25:0x0070, B:29:0x008a, B:55:0x00d4, B:57:0x00dc, B:58:0x00e4, B:60:0x00ef, B:68:0x0107, B:63:0x00f9, B:65:0x00fd, B:67:0x0105, B:52:0x00cc, B:53:0x00cf, B:54:0x00d2, B:36:0x00a3, B:39:0x00ad, B:42:0x00b7, B:70:0x012a, B:27:0x007c), top: B:76:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ef A[Catch: all -> 0x012e, TryCatch #1 {all -> 0x012e, blocks: (B:9:0x0023, B:11:0x0031, B:12:0x0036, B:15:0x003e, B:18:0x004e, B:20:0x0054, B:21:0x0059, B:23:0x0065, B:25:0x0070, B:29:0x008a, B:55:0x00d4, B:57:0x00dc, B:58:0x00e4, B:60:0x00ef, B:68:0x0107, B:63:0x00f9, B:65:0x00fd, B:67:0x0105, B:52:0x00cc, B:53:0x00cf, B:54:0x00d2, B:36:0x00a3, B:39:0x00ad, B:42:0x00b7, B:70:0x012a, B:27:0x007c), top: B:76:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.util.HashMap<java.lang.String, com.apm.insight.k.b.C0149b> r17, com.apm.insight.k.b.C0149b r18) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.b.a(java.util.HashMap, com.apm.insight.k.b$b):void");
    }

    private static JSONObject a(com.apm.insight.nativecrash.a aVar) {
        JSONObject b10 = aVar.b();
        if (b10 == null || b10.length() == 0) {
            if (com.apm.insight.e.d()) {
                aVar.j();
            }
            if (!aVar.a()) {
                aVar.i();
                return null;
            } else if (!aVar.d()) {
                aVar.i();
                return null;
            } else if (aVar.e()) {
                aVar.i();
                return null;
            } else {
                aVar.c();
                return aVar.h();
            }
        }
        return b10;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0152 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:64:0x0146, B:66:0x0152, B:67:0x0161), top: B:85:0x0146 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(final com.apm.insight.k.b.C0149b r21, boolean r22, com.apm.insight.runtime.g r23) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.b.a(com.apm.insight.k.b$b, boolean, com.apm.insight.runtime.g):void");
    }

    private static boolean a(File file) {
        String[] list = file.list();
        if (list == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.endsWith("")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009f A[Catch: all -> 0x01de, TryCatch #4 {all -> 0x01de, blocks: (B:21:0x004b, B:23:0x0055, B:26:0x005a, B:28:0x006f, B:31:0x007d, B:34:0x008a, B:36:0x0093, B:42:0x009f, B:43:0x00a6, B:47:0x00b6, B:56:0x0177, B:58:0x0182, B:59:0x018c, B:61:0x0192, B:62:0x0197, B:64:0x01a7, B:65:0x01d2, B:30:0x007a, B:66:0x01d9, B:49:0x014c, B:53:0x0166), top: B:79:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0182 A[Catch: all -> 0x01de, TryCatch #4 {all -> 0x01de, blocks: (B:21:0x004b, B:23:0x0055, B:26:0x005a, B:28:0x006f, B:31:0x007d, B:34:0x008a, B:36:0x0093, B:42:0x009f, B:43:0x00a6, B:47:0x00b6, B:56:0x0177, B:58:0x0182, B:59:0x018c, B:61:0x0192, B:62:0x0197, B:64:0x01a7, B:65:0x01d2, B:30:0x007a, B:66:0x01d9, B:49:0x014c, B:53:0x0166), top: B:79:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0192 A[Catch: all -> 0x01de, TryCatch #4 {all -> 0x01de, blocks: (B:21:0x004b, B:23:0x0055, B:26:0x005a, B:28:0x006f, B:31:0x007d, B:34:0x008a, B:36:0x0093, B:42:0x009f, B:43:0x00a6, B:47:0x00b6, B:56:0x0177, B:58:0x0182, B:59:0x018c, B:61:0x0192, B:62:0x0197, B:64:0x01a7, B:65:0x01d2, B:30:0x007a, B:66:0x01d9, B:49:0x014c, B:53:0x0166), top: B:79:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a7 A[Catch: all -> 0x01de, TryCatch #4 {all -> 0x01de, blocks: (B:21:0x004b, B:23:0x0055, B:26:0x005a, B:28:0x006f, B:31:0x007d, B:34:0x008a, B:36:0x0093, B:42:0x009f, B:43:0x00a6, B:47:0x00b6, B:56:0x0177, B:58:0x0182, B:59:0x018c, B:61:0x0192, B:62:0x0197, B:64:0x01a7, B:65:0x01d2, B:30:0x007a, B:66:0x01d9, B:49:0x014c, B:53:0x0166), top: B:79:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d2 A[Catch: all -> 0x01de, TryCatch #4 {all -> 0x01de, blocks: (B:21:0x004b, B:23:0x0055, B:26:0x005a, B:28:0x006f, B:31:0x007d, B:34:0x008a, B:36:0x0093, B:42:0x009f, B:43:0x00a6, B:47:0x00b6, B:56:0x0177, B:58:0x0182, B:59:0x018c, B:61:0x0192, B:62:0x0197, B:64:0x01a7, B:65:0x01d2, B:30:0x007a, B:66:0x01d9, B:49:0x014c, B:53:0x0166), top: B:79:0x004b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.apm.insight.f.b a(java.io.File r20, com.apm.insight.CrashType r21, java.lang.String r22, long r23, long r25) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.b.a(java.io.File, com.apm.insight.CrashType, java.lang.String, long, long):com.apm.insight.f.b");
    }
}
