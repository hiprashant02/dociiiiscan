package com.apm.insight.runtime.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: ActivityDataManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f9163a = true;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f9164b = false;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f9165c = false;

    /* renamed from: d  reason: collision with root package name */
    private static int f9166d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f9167e = false;

    /* renamed from: f  reason: collision with root package name */
    private static long f9168f = -1;

    /* renamed from: z  reason: collision with root package name */
    private static volatile b f9169z;
    private int B;

    /* renamed from: g  reason: collision with root package name */
    private Application f9170g;

    /* renamed from: h  reason: collision with root package name */
    private Context f9171h;

    /* renamed from: n  reason: collision with root package name */
    private String f9177n;

    /* renamed from: o  reason: collision with root package name */
    private long f9178o;

    /* renamed from: p  reason: collision with root package name */
    private String f9179p;

    /* renamed from: q  reason: collision with root package name */
    private long f9180q;

    /* renamed from: r  reason: collision with root package name */
    private String f9181r;

    /* renamed from: s  reason: collision with root package name */
    private long f9182s;

    /* renamed from: t  reason: collision with root package name */
    private String f9183t;

    /* renamed from: u  reason: collision with root package name */
    private long f9184u;

    /* renamed from: v  reason: collision with root package name */
    private String f9185v;

    /* renamed from: w  reason: collision with root package name */
    private long f9186w;

    /* renamed from: i  reason: collision with root package name */
    private List<String> f9172i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private List<Long> f9173j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private List<String> f9174k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    private List<Long> f9175l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    private LinkedList<a> f9176m = new LinkedList<>();

    /* renamed from: x  reason: collision with root package name */
    private boolean f9187x = false;

    /* renamed from: y  reason: collision with root package name */
    private long f9188y = -1;
    private int A = 50;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActivityDataManager.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f9190a;

        /* renamed from: b  reason: collision with root package name */
        String f9191b;

        /* renamed from: c  reason: collision with root package name */
        long f9192c;

        a(String str, String str2, long j10) {
            this.f9191b = str2;
            this.f9192c = j10;
            this.f9190a = str;
        }

        public final String toString() {
            return com.apm.insight.l.b.a().format(new Date(this.f9192c)) + " : " + this.f9190a + ' ' + this.f9191b;
        }
    }

    private b(Application application) {
        this.f9171h = application;
        this.f9170g = application;
        if (application != null) {
            try {
                this.f9170g.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.apm.insight.runtime.a.b.1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                        boolean z10;
                        b.this.f9177n = activity.getClass().getName();
                        b.this.f9178o = System.currentTimeMillis();
                        if (bundle != null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean unused = b.f9164b = z10;
                        boolean unused2 = b.f9165c = true;
                        b.this.f9172i.add(b.this.f9177n);
                        b.this.f9173j.add(Long.valueOf(b.this.f9178o));
                        b bVar = b.this;
                        b.a(bVar, bVar.f9177n, b.this.f9178o, "onCreate");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                        String name = activity.getClass().getName();
                        int indexOf = b.this.f9172i.indexOf(name);
                        if (indexOf >= 0 && indexOf < b.this.f9172i.size()) {
                            b.this.f9172i.remove(indexOf);
                            b.this.f9173j.remove(indexOf);
                        }
                        b.this.f9174k.add(name);
                        long currentTimeMillis = System.currentTimeMillis();
                        b.this.f9175l.add(Long.valueOf(currentTimeMillis));
                        b.a(b.this, name, currentTimeMillis, "onDestroy");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        b.this.f9183t = activity.getClass().getName();
                        b.this.f9184u = System.currentTimeMillis();
                        b.l(b.this);
                        if (b.this.B == 0) {
                            b.this.f9187x = false;
                            boolean unused = b.f9165c = false;
                            b.this.f9188y = SystemClock.uptimeMillis();
                        } else if (b.this.B < 0) {
                            b.n(b.this);
                            b.this.f9187x = false;
                            boolean unused2 = b.f9165c = false;
                            b.this.f9188y = SystemClock.uptimeMillis();
                        }
                        b bVar = b.this;
                        b.a(bVar, bVar.f9183t, b.this.f9184u, b9.h.f23647t0);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        b.this.f9181r = activity.getClass().getName();
                        b.this.f9182s = System.currentTimeMillis();
                        b.g(b.this);
                        if (!b.this.f9187x) {
                            if (b.f9163a) {
                                b.k();
                                int unused = b.f9166d = 1;
                                long unused2 = b.f9168f = b.this.f9182s;
                            }
                            if (!b.this.f9181r.equals(b.this.f9183t)) {
                                return;
                            }
                            if (b.f9165c && !b.f9164b) {
                                int unused3 = b.f9166d = 4;
                                long unused4 = b.f9168f = b.this.f9182s;
                                return;
                            } else if (!b.f9165c) {
                                int unused5 = b.f9166d = 3;
                                long unused6 = b.f9168f = b.this.f9182s;
                                return;
                            }
                        }
                        b.this.f9187x = true;
                        b bVar = b.this;
                        b.a(bVar, bVar.f9181r, b.this.f9182s, b9.h.f23649u0);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        b.this.f9179p = activity.getClass().getName();
                        b.this.f9180q = System.currentTimeMillis();
                        b bVar = b.this;
                        b.a(bVar, bVar.f9179p, b.this.f9180q, "onStart");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        b.this.f9185v = activity.getClass().getName();
                        b.this.f9186w = System.currentTimeMillis();
                        b bVar = b.this;
                        b.a(bVar, bVar.f9185v, b.this.f9186w, "onStop");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    static /* synthetic */ int g(b bVar) {
        int i10 = bVar.B;
        bVar.B = i10 + 1;
        return i10;
    }

    static /* synthetic */ int l(b bVar) {
        int i10 = bVar.B;
        bVar.B = i10 - 1;
        return i10;
    }

    static /* synthetic */ int n(b bVar) {
        bVar.B = 0;
        return 0;
    }

    static /* synthetic */ boolean k() {
        f9163a = false;
        return false;
    }

    private JSONArray n() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f9172i;
        if (list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < this.f9172i.size(); i10++) {
                try {
                    jSONArray.put(a(this.f9172i.get(i10), this.f9173j.get(i10).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    private JSONArray o() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f9174k;
        if (list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < this.f9174k.size(); i10++) {
                try {
                    jSONArray.put(a(this.f9174k.get(i10), this.f9175l.get(i10).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public final JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_create_activity", a(this.f9177n, this.f9178o));
            jSONObject.put("last_start_activity", a(this.f9179p, this.f9180q));
            jSONObject.put("last_resume_activity", a(this.f9181r, this.f9182s));
            jSONObject.put("last_pause_activity", a(this.f9183t, this.f9184u));
            jSONObject.put("last_stop_activity", a(this.f9185v, this.f9186w));
            jSONObject.put("alive_activities", n());
            jSONObject.put("finish_activities", o());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final String h() {
        return String.valueOf(this.f9181r);
    }

    public final JSONArray i() {
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = new ArrayList(this.f9176m).iterator();
        while (it2.hasNext()) {
            jSONArray.put(((a) it2.next()).toString());
        }
        return jSONArray;
    }

    public final boolean f() {
        return this.f9187x;
    }

    public static long c() {
        return f9168f;
    }

    public static b d() {
        if (f9169z == null) {
            synchronized (b.class) {
                if (f9169z == null) {
                    f9169z = new b(com.apm.insight.e.h());
                }
            }
        }
        return f9169z;
    }

    public final long e() {
        return SystemClock.uptimeMillis() - this.f9188y;
    }

    public static int b() {
        int i10 = f9166d;
        return i10 == 1 ? f9167e ? 2 : 1 : i10;
    }

    public static void a() {
        f9167e = true;
    }

    private static JSONObject a(String str, long j10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("time", j10);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    static /* synthetic */ void a(b bVar, String str, long j10, String str2) {
        a aVar;
        try {
            if (bVar.f9176m.size() >= bVar.A) {
                aVar = bVar.f9176m.poll();
                if (aVar != null) {
                    bVar.f9176m.add(aVar);
                }
            } else {
                aVar = null;
            }
            if (aVar == null) {
                aVar = new a(str, str2, j10);
                bVar.f9176m.add(aVar);
            }
            aVar.f9191b = str2;
            aVar.f9190a = str;
            aVar.f9192c = j10;
        } catch (Throwable unused) {
        }
    }
}
