package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class he {

    /* renamed from: a  reason: collision with root package name */
    private final of f24659a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<String, Object> f24660b;

    /* renamed from: c  reason: collision with root package name */
    private final AtomicBoolean f24661c;

    /* renamed from: d  reason: collision with root package name */
    private final AtomicBoolean f24662d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f24663a;

        a(Context context) {
            this.f24663a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                he.this.e(this.f24663a);
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
            he.this.f24661c.set(false);
        }
    }

    /* loaded from: classes4.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        static volatile he f24665a = new he(null);

        private b() {
        }
    }

    private he() {
        this.f24661c = new AtomicBoolean(false);
        this.f24662d = new AtomicBoolean(false);
        this.f24659a = nm.S().f();
        this.f24660b = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static he b() {
        return b.f24665a;
    }

    private void d(Context context) {
        if (context == null || this.f24662d.getAndSet(true)) {
            return;
        }
        a(ge.K0, this.f24659a.t(context));
        a(ge.B, this.f24659a.e());
        a(ge.f24556t, this.f24659a.g());
        a(ge.E, this.f24659a.m());
        a(ge.f24544p, this.f24659a.r(context));
        String p10 = this.f24659a.p();
        if (p10 != null) {
            a(ge.F, p10.replaceAll("[^0-9/.]", ""));
            a(ge.I, p10);
        }
        a(ge.f24499a, String.valueOf(this.f24659a.l()));
        String j10 = this.f24659a.j(context);
        if (!TextUtils.isEmpty(j10)) {
            a(ge.N0, j10);
        }
        String e10 = c4.e(context);
        if (!TextUtils.isEmpty(e10)) {
            a(ge.f24541o, e10);
        }
        String i10 = this.f24659a.i(context);
        if (!TextUtils.isEmpty(i10)) {
            a(ge.f24557t0, i10);
        }
        a(ge.f24514f, context.getPackageName());
        a(ge.f24562v, String.valueOf(this.f24659a.h(context)));
        a(ge.f24500a0, "2.0");
        a(ge.f24503b0, Long.valueOf(c4.f(context)));
        a(ge.Z, Long.valueOf(c4.d(context)));
        a(ge.f24508d, c4.b(context));
        a(ge.N, Integer.valueOf(x8.f(context)));
        a(ge.X, x8.g(context));
        a("stid", ep.c(context));
        a(ge.G, "android");
        a(ge.f24574z, this.f24659a.i());
        a(ge.f24571y, this.f24659a.a(this.f24659a.z(context)));
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Context context) {
        if (context == null) {
            return;
        }
        try {
            String p10 = this.f24659a.p(context);
            if (!TextUtils.isEmpty(p10)) {
                a(ge.S0, p10);
            }
            String a10 = this.f24659a.a(context);
            if (!TextUtils.isEmpty(a10)) {
                a(ge.f24553s, Boolean.valueOf(Boolean.parseBoolean(a10)));
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private void f(Context context) {
        if (context == null) {
            return;
        }
        a(context);
        String G = this.f24659a.G(context);
        if (!TextUtils.isEmpty(G)) {
            a(ge.I0, G);
        } else if (a(ge.I0)) {
            b(ge.I0);
        }
        a(ge.L0, this.f24659a.w(context));
        String b10 = this.f24659a.b(context);
        if (!TextUtils.isEmpty(b10)) {
            a(ge.f24547q, b10.toUpperCase(Locale.getDefault()));
        }
        a(ge.f24550r, this.f24659a.I(context));
        String b11 = this.f24659a.b();
        if (!TextUtils.isEmpty(b11)) {
            a("tz", b11);
        }
        String b12 = y8.b(context);
        if (!TextUtils.isEmpty(b12) && !b12.equals("none")) {
            a(ge.f24526j, b12);
        }
        String d10 = y8.d(context);
        if (!TextUtils.isEmpty(d10)) {
            a(ge.f24529k, d10);
        }
        a("vpn", Boolean.valueOf(y8.e(context)));
        String n10 = this.f24659a.n(context);
        if (!TextUtils.isEmpty(n10)) {
            a("icc", n10);
        }
        int B = this.f24659a.B(context);
        if (B >= 0) {
            a(ge.f24522h1, Integer.valueOf(B));
        }
        a(ge.f24525i1, this.f24659a.D(context));
        a(ge.f24528j1, this.f24659a.K(context));
        a(ge.f24515f0, Float.valueOf(this.f24659a.m(context)));
        a(ge.f24535m, String.valueOf(this.f24659a.o()));
        a(ge.Q, Integer.valueOf(this.f24659a.d()));
        a(ge.P, Integer.valueOf(this.f24659a.k()));
        a(ge.V0, String.valueOf(this.f24659a.j()));
        a(ge.f24513e1, String.valueOf(this.f24659a.q()));
        a("mcc", Integer.valueOf(x8.b(context)));
        a("mnc", Integer.valueOf(x8.c(context)));
        a(ge.S, Boolean.valueOf(this.f24659a.c()));
        a(ge.f24517g, Boolean.valueOf(this.f24659a.J(context)));
        a(ge.f24520h, Integer.valueOf(this.f24659a.l(context)));
        a(ge.f24502b, Boolean.valueOf(this.f24659a.c(context)));
        a(ge.J, Boolean.valueOf(this.f24659a.d(context)));
        a("rt", Boolean.valueOf(this.f24659a.f()));
        a(ge.Y, String.valueOf(this.f24659a.h()));
        a(ge.f24511e, Integer.valueOf(this.f24659a.y(context)));
        a(ge.W0, Boolean.valueOf(this.f24659a.q(context)));
        a(ge.f24505c, this.f24659a.f(context));
        a(ge.f24506c0, this.f24659a.t());
        z zVar = new z(nm.S().k());
        HashMap hashMap = new HashMap();
        zVar.a(hashMap);
        a(ge.B0, hashMap);
        a(ge.K, ConfigFile.getConfigFile().getPluginType());
        a(ge.L, ConfigFile.getConfigFile().getPluginVersion());
        a(ge.M, ConfigFile.getConfigFile().getPluginFrameworkVersion());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(Context context) {
        try {
            d(context);
            f(context);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    /* synthetic */ he(a aVar) {
        this();
    }

    private void a() {
        String a10 = jv.f24973a.a();
        if (a10 != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(ge.A1, a10);
            HashMap hashMap2 = new HashMap();
            hashMap2.put(ge.C1, hashMap);
            Map<String, Object> hashMap3 = new HashMap<>();
            hashMap3.put(ge.f24576z1, hashMap2);
            a(hashMap3);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JSONObject b(Context context) {
        f(context);
        return new JSONObject(je.a(this.f24660b));
    }

    private void a(Context context) {
        if (this.f24661c.get()) {
            return;
        }
        try {
            this.f24661c.set(true);
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(context));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            this.f24661c.set(false);
        }
    }

    protected void b(String str) {
        if (str == null) {
            return;
        }
        try {
            this.f24660b.remove(str);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(String str, Object obj) {
        a(str, obj);
    }

    private void a(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            if (obj instanceof Boolean) {
                obj = Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
            }
            this.f24660b.put(str, obj);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Object obj = this.f24660b.get(str);
            if (!(obj instanceof JSONObject)) {
                a(str, (Object) jSONObject);
                return;
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject2.putOpt(next, jSONObject.opt(next));
            }
            a(str, (Object) jSONObject2);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            for (String str : map.keySet()) {
                if (map.containsKey(str)) {
                    a(str, map.get(str));
                }
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private boolean a(String str) {
        return str != null && this.f24660b.containsKey(str);
    }
}
