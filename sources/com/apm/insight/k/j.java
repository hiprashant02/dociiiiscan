package com.apm.insight.k;

import android.util.Log;
import com.apm.insight.runtime.n;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
/* compiled from: NpthConfigFetcher.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private static File f9075a = null;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f9076b = false;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f9077c = false;

    /* renamed from: d  reason: collision with root package name */
    private static Map<String, String> f9078d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a() {
        return f9076b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b() {
        return f9077c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c() {
        if (f9076b) {
            return;
        }
        f9077c = true;
        File file = new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/configCrash/configFile");
        if (!file.exists()) {
            return;
        }
        try {
            com.apm.insight.runtime.a.a(new JSONArray(com.apm.insight.l.f.a(file, "\n")), false);
            f9076b = true;
        } catch (Throwable unused) {
            com.apm.insight.runtime.a.a((JSONArray) null, false);
        }
    }

    public static void d() {
        c();
        if (g()) {
            a.a();
        }
    }

    public static void e() {
        n.a().a(new Runnable() { // from class: com.apm.insight.k.j.1
            @Override // java.lang.Runnable
            public final void run() {
                if (j.g()) {
                    a.a();
                }
            }
        });
    }

    public static void f() {
        Map<String, String> map = f9078d;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean g() {
        File h10 = h();
        try {
            Map<String, String> map = f9078d;
            if (map == null) {
                map = com.apm.insight.l.f.c(h10);
            }
            f9078d = map;
            if (map == null) {
                f9078d = new HashMap();
                return true;
            } else if (map.size() < com.apm.insight.entity.b.c()) {
                return true;
            } else {
                for (String str : com.apm.insight.entity.b.d()) {
                    if (!f9078d.containsKey(str)) {
                        return true;
                    }
                }
                long currentTimeMillis = System.currentTimeMillis();
                boolean z10 = false;
                for (Map.Entry<String, String> entry : f9078d.entrySet()) {
                    if (currentTimeMillis - Long.decode(entry.getValue()).longValue() > com.apm.insight.runtime.d.d(entry.getKey())) {
                        z10 = true;
                    }
                }
                if (z10) {
                    com.apm.insight.a.a((Object) "config should be updated");
                } else {
                    com.apm.insight.a.a((Object) "config should not be updated");
                }
                return z10;
            }
        } catch (Throwable th2) {
            Log.e("npth", "err", th2);
            return true;
        }
    }

    private static File h() {
        if (f9075a == null) {
            f9075a = new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/configCrash/configInvalid");
        }
        return f9075a;
    }

    public static void a(JSONArray jSONArray) {
        try {
            com.apm.insight.l.f.a(new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/configCrash/configFile"), jSONArray);
        } catch (IOException unused) {
        }
        try {
            com.apm.insight.l.f.a(h(), f9078d);
        } catch (Throwable unused2) {
        }
    }

    public static void a(String str) {
        if (f9078d == null) {
            f9078d = new HashMap();
        }
        f9078d.put(str, String.valueOf(System.currentTimeMillis()));
    }
}
