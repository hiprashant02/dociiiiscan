package com.ironsource;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.b9;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronLog;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.lang.Thread;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class o9 {

    /* renamed from: k  reason: collision with root package name */
    private static final String f26492k = "1.0.6";

    /* renamed from: l  reason: collision with root package name */
    public static String f26493l = "";

    /* renamed from: a  reason: collision with root package name */
    private final of f26494a;

    /* renamed from: b  reason: collision with root package name */
    private String f26495b;

    /* renamed from: c  reason: collision with root package name */
    private String f26496c;

    /* renamed from: d  reason: collision with root package name */
    private String f26497d;

    /* renamed from: e  reason: collision with root package name */
    private String f26498e;

    /* renamed from: f  reason: collision with root package name */
    private ContextProvider f26499f;

    /* renamed from: g  reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f26500g;

    /* renamed from: h  reason: collision with root package name */
    public String f26501h;

    /* renamed from: i  reason: collision with root package name */
    private String f26502i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f26503j;

    /* loaded from: classes4.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f26505a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f26506b;

        b(Context context, String str) {
            this.f26505a = context;
            this.f26506b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String p10 = o9.this.f26494a.p(this.f26505a);
                if (!TextUtils.isEmpty(p10)) {
                    o9.this.f26496c = p10;
                }
                String a10 = o9.this.f26494a.a(this.f26505a);
                if (!TextUtils.isEmpty(a10)) {
                    o9.this.f26498e = a10;
                }
                SharedPreferences.Editor edit = this.f26505a.getSharedPreferences("CRep", 0).edit();
                edit.putString("String1", o9.this.f26496c);
                edit.putString("sId", this.f26506b);
                edit.apply();
            } catch (Exception e10) {
                IronLog.INTERNAL.error(e10.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class c extends p9 {
        c(JSONObject jSONObject) {
            super(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        static volatile o9 f26509a = new o9(null);

        private d() {
        }
    }

    private o9() {
        this.f26503j = false;
        this.f26494a = nm.S().f();
        this.f26499f = ContextProvider.getInstance();
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        this.f26500g = defaultUncaughtExceptionHandler;
        this.f26502i = TokenAuthenticationScheme.SCHEME_DELIMITER;
        this.f26501h = "https://o-crash.mediation.unity3d.com/reporter";
        Thread.setDefaultUncaughtExceptionHandler(new m9(defaultUncaughtExceptionHandler));
    }

    static List<lc> c() {
        return null;
    }

    public static o9 d() {
        return d.f26509a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context a() {
        return this.f26499f.getApplicationContext();
    }

    public String b() {
        return f26492k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String e() {
        return this.f26502i;
    }

    /* synthetic */ o9(a aVar) {
        this();
    }

    private String a(Context context) {
        ConnectivityManager connectivityManager;
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
            try {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities == null) {
                    return "none";
                }
                return networkCapabilities.hasTransport(1) ? x8.f28357b : networkCapabilities.hasTransport(0) ? x8.f28362g : "none";
            } catch (Exception e10) {
                IronLog.INTERNAL.error(e10.toString());
                return "none";
            }
        }
        return "none";
    }

    private void a(Context context, HashSet<String> hashSet) {
        String a10 = a(a());
        if (a10.equals("none")) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("CRep", 0);
        String string = sharedPreferences.getString("String1", this.f26496c);
        String string2 = sharedPreferences.getString("sId", this.f26497d);
        List<lc> b10 = fa.b();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("reportList size " + b10.size());
        for (lc lcVar : b10) {
            JSONObject jSONObject = new JSONObject();
            String b11 = lcVar.b();
            String e10 = lcVar.e();
            String d10 = lcVar.d();
            String packageName = context.getPackageName();
            JSONObject jSONObject2 = new JSONObject();
            try {
                ActivityManager.MemoryInfo z10 = this.f26494a.z(context);
                if (z10 != null) {
                    jSONObject2.put("availRam", this.f26494a.c(z10));
                    jSONObject2.put(ge.f24568x, this.f26494a.b(z10));
                    jSONObject2.put(ge.f24571y, this.f26494a.a(z10));
                }
                String i10 = this.f26494a.i();
                if (i10 != null) {
                    jSONObject2.put(ge.f24574z, i10);
                }
                jSONObject2.put("crashDate", b11);
                jSONObject2.put("stacktraceCrash", e10);
                jSONObject2.put("crashType", d10);
                jSONObject2.put("CrashReporterVersion", f26492k);
                jSONObject2.put(b9.i.f23692q, "8.8.0");
                jSONObject2.put(b9.i.f23701x, this.f26494a.b(context));
                jSONObject2.put(b9.i.W, c4.b(context, packageName));
                jSONObject2.put(b9.i.f23686n, this.f26494a.p());
                jSONObject2.put("network", a10);
                jSONObject2.put(b9.i.f23690p, this.f26494a.l());
                jSONObject2.put(b9.i.f23682l, this.f26494a.e());
                jSONObject2.put("totalRam", this.f26494a.h(context));
                jSONObject2.put("deviceOS", this.f26494a.m());
                jSONObject2.put("advertisingId", string);
                jSONObject2.put(b9.i.f23680k, this.f26494a.g());
                jSONObject2.put("systemProperties", System.getProperties());
                jSONObject2.put("bundleId", packageName);
                jSONObject2.put("sId", string2);
                if (!TextUtils.isEmpty(this.f26498e)) {
                    jSONObject2.put(b9.i.M, Boolean.parseBoolean(this.f26498e));
                }
                if (hashSet == null || hashSet.isEmpty()) {
                    jSONObject = jSONObject2;
                } else {
                    Iterator<String> it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        String next = it2.next();
                        try {
                            if (jSONObject2.has(next)) {
                                jSONObject.put(next, jSONObject2.opt(next));
                            }
                        } catch (Exception e11) {
                            IronLog.INTERNAL.error(e11.toString());
                        }
                    }
                }
            } catch (Exception unused) {
            }
            if (jSONObject.length() == 0) {
                Log.d("ISCrashReport", " Is Empty");
            } else {
                new Thread(new c(jSONObject)).start();
            }
        }
        fa.a();
    }

    public void a(Throwable th2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("isInitialized=" + this.f26503j);
        if (!this.f26503j || th2 == null) {
            return;
        }
        String b10 = new n9(th2).b();
        new lc(b10, "" + System.currentTimeMillis(), "Caught_IS_Crash").a();
    }

    public void a(HashSet<String> hashSet, String str, String str2, boolean z10, String str3, int i10, boolean z11) {
        Context applicationContext = this.f26499f.getApplicationContext();
        if (applicationContext != null) {
            Log.d("automation_log", "init ISCrashReporter");
            if (!TextUtils.isEmpty(str2)) {
                this.f26502i = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                this.f26501h = str;
            }
            this.f26497d = str3;
            if (z10) {
                new com.ironsource.a(i10).a(z11).b(true).a(new a()).start();
            }
            a(applicationContext, hashSet);
            new Thread(new b(applicationContext, str3)).start();
        }
        this.f26503j = true;
        IronLog.INTERNAL.verbose("initialized");
    }

    /* loaded from: classes4.dex */
    class a implements com.ironsource.b {
        a() {
        }

        @Override // com.ironsource.b
        public void a() {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            StringBuilder sb2 = new StringBuilder(128);
            for (Thread thread : allStackTraces.keySet()) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace != null && stackTrace.length > 0) {
                    sb2.append("*** Thread Name ");
                    sb2.append(thread.getName());
                    sb2.append(" Thread ID ");
                    sb2.append(thread.getId());
                    sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
                    sb2.append("(");
                    sb2.append(thread.getState().toString());
                    sb2.append(")");
                    sb2.append(" ***\n");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        sb2.append(stackTraceElement.toString());
                        sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
                        sb2.append(thread.getState().toString());
                        sb2.append("\n");
                    }
                }
            }
            o9.f26493l = sb2.toString();
        }

        @Override // com.ironsource.b
        public void b() {
        }
    }
}
