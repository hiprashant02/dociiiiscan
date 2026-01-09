package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.fh;
import com.ironsource.ig;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o9;
import com.ironsource.sdk.controller.f;
import com.ironsource.sdk.controller.l;
import com.ironsource.t9;
import com.ironsource.u9;
import com.ironsource.v9;
import com.ironsource.va;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class n implements l {

    /* renamed from: a  reason: collision with root package name */
    private final ig f27305a;

    /* renamed from: b  reason: collision with root package name */
    private final String f27306b;

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l.a f27307a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f.c f27308b;

        a(l.a aVar, f.c cVar) {
            this.f27307a = aVar;
            this.f27308b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f27307a == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", false);
                jSONObject.put("reason", n.this.f27306b);
                this.f27307a.a(new f.a(this.f27308b.f(), jSONObject));
            } catch (JSONException e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }
    }

    /* loaded from: classes4.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v9 f27310a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ va f27311b;

        b(v9 v9Var, va vaVar) {
            this.f27310a = v9Var;
            this.f27311b = vaVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27310a.a(fh.e.RewardedVideo, this.f27311b.h(), n.this.f27306b);
        }
    }

    /* loaded from: classes4.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v9 f27313a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f27314b;

        c(v9 v9Var, JSONObject jSONObject) {
            this.f27313a = v9Var;
            this.f27314b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27313a.d(this.f27314b.optString("demandSourceName"), n.this.f27306b);
        }
    }

    /* loaded from: classes4.dex */
    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u9 f27316a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ va f27317b;

        d(u9 u9Var, va vaVar) {
            this.f27316a = u9Var;
            this.f27317b = vaVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27316a.a(fh.e.Interstitial, this.f27317b.h(), n.this.f27306b);
        }
    }

    /* loaded from: classes4.dex */
    class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u9 f27319a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f27320b;

        e(u9 u9Var, String str) {
            this.f27319a = u9Var;
            this.f27320b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27319a.c(this.f27320b, n.this.f27306b);
        }
    }

    /* loaded from: classes4.dex */
    class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u9 f27322a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ va f27323b;

        f(u9 u9Var, va vaVar) {
            this.f27322a = u9Var;
            this.f27323b = vaVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27322a.c(this.f27323b.h(), n.this.f27306b);
        }
    }

    /* loaded from: classes4.dex */
    class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u9 f27325a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f27326b;

        g(u9 u9Var, JSONObject jSONObject) {
            this.f27325a = u9Var;
            this.f27326b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27325a.b(this.f27326b.optString("demandSourceName"), n.this.f27306b);
        }
    }

    /* loaded from: classes4.dex */
    class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u9 f27328a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ va f27329b;

        h(u9 u9Var, va vaVar) {
            this.f27328a = u9Var;
            this.f27329b = vaVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27328a.b(this.f27329b.h(), n.this.f27306b);
        }
    }

    /* loaded from: classes4.dex */
    class i implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t9 f27331a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f27332b;

        i(t9 t9Var, Map map) {
            this.f27331a = t9Var;
            this.f27332b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27331a.a((String) this.f27332b.get("demandSourceName"), n.this.f27306b);
        }
    }

    /* loaded from: classes4.dex */
    class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t9 f27334a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f27335b;

        j(t9 t9Var, JSONObject jSONObject) {
            this.f27334a = t9Var;
            this.f27335b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27334a.a(this.f27335b.optString("demandSourceName"), n.this.f27306b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(String str, ig igVar) {
        this.f27305a = igVar;
        this.f27306b = str;
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(Context context) {
    }

    @Override // com.ironsource.sdk.controller.l
    public fh.c g() {
        return fh.c.Native;
    }

    @Override // com.ironsource.sdk.controller.l
    public void a() {
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(va vaVar) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(Activity activity) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(va vaVar, Map<String, String> map, u9 u9Var) {
        if (u9Var != null) {
            a(new f(u9Var, vaVar));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(Context context) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(f.c cVar, l.a aVar) {
        a(new a(aVar, cVar));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(va vaVar) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(va vaVar, Map<String, String> map, t9 t9Var) {
        if (t9Var != null) {
            a(new i(t9Var, map));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(va vaVar, Map<String, String> map, u9 u9Var) {
        if (u9Var != null) {
            a(new h(u9Var, vaVar));
        }
    }

    void a(Runnable runnable) {
        ig igVar = this.f27305a;
        if (igVar != null) {
            igVar.c(runnable);
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, u9 u9Var) {
        if (u9Var != null) {
            a(new e(u9Var, str));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, va vaVar, t9 t9Var) {
        if (t9Var != null) {
            t9Var.a(fh.e.Banner, vaVar.h(), this.f27306b);
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, va vaVar, u9 u9Var) {
        if (u9Var != null) {
            a(new d(u9Var, vaVar));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, va vaVar, v9 v9Var) {
        if (v9Var != null) {
            a(new b(v9Var, vaVar));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, t9 t9Var) {
        if (t9Var != null) {
            a(new j(t9Var, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, u9 u9Var) {
        if (u9Var != null) {
            a(new g(u9Var, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, v9 v9Var) {
        if (v9Var != null) {
            a(new c(v9Var, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public boolean a(String str) {
        return false;
    }

    @Override // com.ironsource.sdk.controller.l
    public void d() {
    }

    @Override // com.ironsource.sdk.controller.l
    public void destroy() {
    }

    @Override // com.ironsource.sdk.controller.l
    public void e() {
    }

    @Override // com.ironsource.sdk.controller.l
    public void f() {
    }
}
