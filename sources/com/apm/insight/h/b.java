package com.apm.insight.h;

import android.text.TextUtils;
import android.util.Log;
import com.apm.insight.e;
import com.apm.insight.l.f;
import com.apm.insight.l.j;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.k;
import com.apm.insight.runtime.n;
import com.apm.insight.runtime.p;
import com.ironsource.b9;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
/* compiled from: NpthSoData.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static HashMap<String, String> f8975a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f8976b;

    public b(File file) {
        String a10;
        File c10 = j.c(file);
        if (!c10.exists() || c10.length() == 0 || (a10 = NativeImpl.a(c10.getAbsolutePath())) == null) {
            return;
        }
        String[] split = a10.split("\n");
        this.f8976b = new HashMap();
        for (String str : split) {
            String[] split2 = str.split(b9.i.f23662b);
            if (split2.length == 2) {
                this.f8976b.put(split2[0], split2[1]);
            }
        }
    }

    public static String a(String str) {
        return e.g().getFilesDir() + "/apminsight/selflib/lib" + str + ".so";
    }

    public static void b(final String str) {
        n.a().a(new Runnable() { // from class: com.apm.insight.h.b.1

            /* renamed from: a  reason: collision with root package name */
            private boolean f8977a = false;

            @Override // java.lang.Runnable
            public final void run() {
                String str2;
                b.b();
                if (!b.c(str)) {
                    p.a("updateSo", str);
                    File file = new File(b.a(str));
                    file.getParentFile().mkdirs();
                    if (file.exists()) {
                        file.delete();
                    }
                    String str3 = "doUnpackLibrary: " + str;
                    if (e.i().isDebugMode()) {
                        Log.w("npth", str3);
                    }
                    try {
                        str2 = c.a(e.g(), str, file);
                    } catch (Throwable th2) {
                        p.a("updateSoError", str);
                        com.apm.insight.c.a();
                        k.a(th2, "NPTH_CATCH");
                        str2 = null;
                    }
                    if (str2 == null) {
                        b.f8975a.put(file.getName(), "1.3.8.nourl-rc.1");
                        try {
                            f.a(new File(e.g().getFilesDir() + "/apminsight/selflib/" + str + ".ver"), "1.3.8.nourl-rc.1", false);
                        } catch (Throwable unused) {
                        }
                        p.a("updateSoSuccess", str);
                    } else if (!this.f8977a) {
                        this.f8977a = true;
                        p.a("updateSoPostRetry", str);
                        n.a().a(this, 3000L);
                    } else {
                        p.a("updateSoFailed", str);
                    }
                }
            }
        });
    }

    public final boolean d() {
        Map<String, String> map = this.f8976b;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(this.f8976b.get("process_name")) || TextUtils.isEmpty(this.f8976b.get("crash_thread_name")) || TextUtils.isEmpty(this.f8976b.get("pid")) || TextUtils.isEmpty(this.f8976b.get("tid")) || TextUtils.isEmpty(this.f8976b.get("start_time")) || TextUtils.isEmpty(this.f8976b.get("crash_time")) || TextUtils.isEmpty(this.f8976b.get("signal_line"))) {
            return false;
        }
        return true;
    }

    public final String e() {
        return this.f8976b.get("signal_line");
    }

    public final Map<String, String> f() {
        return this.f8976b;
    }

    public static String a() {
        return e.g().getFilesDir() + "/apminsight/selflib/";
    }

    static /* synthetic */ void b() {
        if (f8975a == null) {
            f8975a = new HashMap<>();
            File file = new File(e.g().getFilesDir(), "/apminsight/selflib/");
            String[] list = file.list();
            if (list != null) {
                for (String str : list) {
                    if (str.endsWith(".ver")) {
                        try {
                            f8975a.put(str.substring(0, str.length() - 4), f.a(file.getAbsolutePath() + "/" + str, "\n"));
                        } catch (Throwable th2) {
                            com.apm.insight.c.a();
                            k.a(th2, "NPTH_CATCH");
                        }
                    } else if (!str.endsWith(".so")) {
                        f.a(new File(file, str));
                    }
                }
            }
        }
    }

    static /* synthetic */ boolean c(String str) {
        return "1.3.8.nourl-rc.1".equals(f8975a.get(str)) && new File(a(str)).exists();
    }
}
