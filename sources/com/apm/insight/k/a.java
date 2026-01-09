package com.apm.insight.k;

import com.apm.insight.runtime.n;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: ApmConfigFetcher.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static Runnable f8998a = new Runnable() { // from class: com.apm.insight.k.a.1
        @Override // java.lang.Runnable
        public final void run() {
            if (com.apm.insight.l.k.b(com.apm.insight.e.g())) {
                a.i();
            }
            if (a.f8999b > 0) {
                if (com.apm.insight.l.a.c(com.apm.insight.e.g())) {
                    n.a().a(a.f8998a, 15000L);
                } else {
                    n.a().a(a.f8998a, 60000L);
                }
            }
        }
    };

    /* renamed from: b  reason: collision with root package name */
    private static int f8999b = 0;

    public static void a() {
        f8999b = 40;
        n.a().a(f8998a);
    }

    public static void b() {
        if (!j.b()) {
            j.c();
        }
        if (com.apm.insight.l.k.b(com.apm.insight.e.g()) && j.g()) {
            i();
        }
    }

    public static boolean c() {
        return false;
    }

    private static byte[] h() {
        try {
            return e.a(com.apm.insight.e.i().getConfigUrl(), com.apm.insight.entity.b.a().toString().getBytes());
        } catch (Throwable th2) {
            com.apm.insight.a.a(th2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void i() {
        synchronized (a.class) {
            int i10 = f8999b;
            if (i10 > 0) {
                f8999b = i10 - 1;
            }
            com.apm.insight.a.a((Object) "try fetchApmConfig");
            if (com.apm.insight.l.a.c(com.apm.insight.e.g())) {
                JSONArray jSONArray = null;
                byte[] h10 = h();
                if (h10 != null) {
                    jSONArray = new JSONObject(new String(h10)).optJSONArray("data");
                }
                com.apm.insight.a.a((Object) "after fetchApmConfig net ".concat(String.valueOf(jSONArray)));
                if (jSONArray != null) {
                    com.apm.insight.runtime.a.a(jSONArray, true);
                    f8999b = 0;
                    return;
                }
                f8999b -= 10;
                return;
            }
            j.c();
            if (j.a()) {
                f8999b = 0;
            }
        }
    }

    public static void d() {
    }
}
