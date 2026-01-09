package com.ironsource;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.b9;
import com.ironsource.ci;
import com.ironsource.fh;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.p0;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class wj implements hr, v9, u9, s9, t9, ck, po {

    /* renamed from: m  reason: collision with root package name */
    private static final String f28255m = "IronSourceAdsPublisherAgent";

    /* renamed from: n  reason: collision with root package name */
    private static wj f28256n;

    /* renamed from: a  reason: collision with root package name */
    private com.ironsource.sdk.controller.e f28257a;

    /* renamed from: b  reason: collision with root package name */
    private String f28258b;

    /* renamed from: c  reason: collision with root package name */
    private String f28259c;

    /* renamed from: d  reason: collision with root package name */
    private wa f28260d;

    /* renamed from: e  reason: collision with root package name */
    private qn f28261e;

    /* renamed from: g  reason: collision with root package name */
    private e9 f28263g;

    /* renamed from: f  reason: collision with root package name */
    private boolean f28262f = false;

    /* renamed from: h  reason: collision with root package name */
    private FeaturesManager f28264h = FeaturesManager.getInstance();

    /* renamed from: i  reason: collision with root package name */
    private ci.a f28265i = nm.M().g();

    /* renamed from: j  reason: collision with root package name */
    private p0.a f28266j = nm.M().E();

    /* renamed from: k  reason: collision with root package name */
    private p0 f28267k = nm.S().F();

    /* renamed from: l  reason: collision with root package name */
    private dh f28268l = nm.S().z();

    /* loaded from: classes4.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28269a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f28270b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ va f28271c;

        a(String str, String str2, va vaVar) {
            this.f28269a = str;
            this.f28270b = str2;
            this.f28271c = vaVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            wj.this.f28257a.a(this.f28269a, this.f28270b, this.f28271c, (v9) wj.this);
        }
    }

    /* loaded from: classes4.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JSONObject f28273a;

        b(JSONObject jSONObject) {
            this.f28273a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            wj.this.f28257a.a(this.f28273a, (v9) wj.this);
        }
    }

    /* loaded from: classes4.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28275a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f28276b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ va f28277c;

        c(String str, String str2, va vaVar) {
            this.f28275a = str;
            this.f28276b = str2;
            this.f28277c = vaVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            wj.this.f28257a.a(this.f28275a, this.f28276b, this.f28277c, (u9) wj.this);
        }
    }

    /* loaded from: classes4.dex */
    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28279a;

        d(String str) {
            this.f28279a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            wj.this.f28257a.a(this.f28279a, wj.this);
        }
    }

    /* loaded from: classes4.dex */
    class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JSONObject f28281a;

        e(JSONObject jSONObject) {
            this.f28281a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            wj.this.f28257a.a(this.f28281a, (u9) wj.this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ sj f28283a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f28284b;

        f(sj sjVar, Map map) {
            this.f28283a = sjVar;
            this.f28284b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            fh.e eVar;
            if (this.f28283a.i()) {
                eVar = fh.e.Banner;
            } else {
                eVar = fh.e.Interstitial;
            }
            va a10 = wj.this.f28260d.a(eVar, this.f28283a);
            hh hhVar = new hh();
            hhVar.a(cc.f23851x, Boolean.valueOf(this.f28283a.j())).a(cc.G, Boolean.valueOf(this.f28283a.m())).a(cc.f23849v, this.f28283a.g()).a(cc.f23850w, dk.a(this.f28283a)).a(cc.I, Long.valueOf(m0.f25233a.b(this.f28283a.e())));
            mh.a(fr.f24388h, hhVar.a());
            if (eVar == fh.e.Banner) {
                wj.this.f28257a.a(wj.this.f28258b, wj.this.f28259c, a10, (t9) wj.this);
                wj.this.f28257a.a(a10, this.f28284b, (t9) wj.this);
                return;
            }
            wj.this.f28257a.a(wj.this.f28258b, wj.this.f28259c, a10, (u9) wj.this);
            wj.this.f28257a.b(a10, this.f28284b, wj.this);
        }
    }

    /* loaded from: classes4.dex */
    class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ va f28286a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f28287b;

        g(va vaVar, Map map) {
            this.f28286a = vaVar;
            this.f28287b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            wj.this.f28257a.a(this.f28286a, this.f28287b, (u9) wj.this);
        }
    }

    /* loaded from: classes4.dex */
    class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ sj f28289a;

        h(sj sjVar) {
            this.f28289a = sjVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            fh.e eVar;
            if (this.f28289a.i()) {
                eVar = fh.e.Banner;
            } else {
                eVar = fh.e.Interstitial;
            }
            va a10 = wj.this.f28260d.a(eVar, this.f28289a);
            hh hhVar = new hh();
            hhVar.a(cc.f23851x, Boolean.valueOf(this.f28289a.j())).a(cc.f23849v, this.f28289a.g()).a(cc.f23850w, dk.a(this.f28289a)).a("isMultipleAdObjects", Boolean.valueOf(this.f28289a.l()));
            mh.a(fr.f24393m, hhVar.a());
            if (eVar == fh.e.Banner) {
                wj.this.f28257a.a(a10);
                return;
            }
            a10.a(false);
            wj.this.f28257a.b(a10);
        }
    }

    private wj(Context context, int i10) {
        c(context);
    }

    public static ck a(Context context, String str, String str2) {
        return a(str, str2, context);
    }

    private mo b(va vaVar) {
        if (vaVar == null) {
            return null;
        }
        return (mo) vaVar.i();
    }

    private ro c(va vaVar) {
        if (vaVar == null) {
            return null;
        }
        return (ro) vaVar.i();
    }

    private va d(fh.e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f28260d.a(eVar, str);
    }

    @Override // com.ironsource.u9
    public void onInterstitialAdRewarded(String str, int i10) {
        va d10 = d(fh.e.Interstitial, str);
        mo b10 = b(d10);
        if (d10 != null && b10 != null) {
            b10.onInterstitialAdRewarded(str, i10);
        }
    }

    @Override // com.ironsource.hr, com.ironsource.ck
    public void onPause(Activity activity) {
        if (this.f28262f) {
            return;
        }
        b(activity);
    }

    @Override // com.ironsource.hr, com.ironsource.ck
    public void onResume(Activity activity) {
        if (this.f28262f) {
            return;
        }
        c(activity);
    }

    wj(String str, String str2, Context context) {
        this.f28258b = str;
        this.f28259c = str2;
        c(context);
    }

    public static synchronized ck a(String str, String str2, Context context) {
        wj wjVar;
        synchronized (wj.class) {
            if (f28256n == null) {
                mh.a(fr.f24381a);
                f28256n = new wj(str, str2, context);
            }
            wjVar = f28256n;
        }
        return wjVar;
    }

    private ko a(va vaVar) {
        if (vaVar == null) {
            return null;
        }
        return (ko) vaVar.i();
    }

    public static synchronized wj b(Context context) {
        wj a10;
        synchronized (wj.class) {
            a10 = a(context, 0);
        }
        return a10;
    }

    @Override // com.ironsource.po
    public void c(Activity activity) {
        this.f28263g.a(activity);
        this.f28257a.f();
        this.f28257a.b(activity);
    }

    @Override // com.ironsource.v9
    public void d(String str, String str2) {
        ro c10;
        va d10 = d(fh.e.RewardedVideo, str);
        if (d10 == null || (c10 = c(d10)) == null) {
            return;
        }
        c10.a(str2);
    }

    private void c(Context context) {
        try {
            SDKUtils.getNetworkConfiguration();
            jk.a(context);
            IronSourceStorageUtils.initializeCacheDirectory(context, new st(SDKUtils.getNetworkConfiguration().optJSONObject(b9.a.f23510k)));
            jk.e().d(SDKUtils.getSDKVersion());
            this.f28260d = new wa();
            e9 e9Var = new e9();
            this.f28263g = e9Var;
            if (context instanceof Activity) {
                e9Var.a((Activity) context);
            }
            int debugMode = this.f28264h.getDebugMode();
            this.f28261e = new qn();
            this.f28257a = new com.ironsource.sdk.controller.e(context, this.f28263g, this.f28260d, ig.f24794a, debugMode, this.f28264h.getDataManagerConfig(), this.f28258b, this.f28259c, this.f28261e);
            Logger.enableLogging(debugMode);
            Logger.i(f28255m, "C'tor");
            a(context);
            this.f28261e.d();
            this.f28261e.e();
            this.f28261e.a(context);
            this.f28261e.b();
            this.f28261e.a();
            this.f28261e.b(context);
            this.f28261e.c();
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // com.ironsource.ck
    public com.ironsource.sdk.controller.e a() {
        return this.f28257a;
    }

    @Override // com.ironsource.po
    public void b(Activity activity) {
        try {
            this.f28257a.d();
            this.f28257a.a((Context) activity);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // com.ironsource.ek
    public void b(Activity activity, sj sjVar, Map<String, String> map) {
        if (nm.S().d().f()) {
            this.f28263g.a(activity);
        }
        a(sjVar, map);
    }

    @Override // com.ironsource.s9
    public void c(fh.e eVar, String str) {
        ko a10;
        va d10 = d(eVar, str);
        if (d10 != null) {
            if (eVar == fh.e.RewardedVideo) {
                ro c10 = c(d10);
                if (c10 != null) {
                    c10.d();
                }
            } else if (eVar == fh.e.Interstitial) {
                mo b10 = b(d10);
                if (b10 != null) {
                    b10.onInterstitialClick();
                }
            } else if (eVar != fh.e.Banner || (a10 = a(d10)) == null) {
            } else {
                a10.onBannerClick();
            }
        }
    }

    public static synchronized wj a(Context context, int i10) {
        wj wjVar;
        synchronized (wj.class) {
            Logger.i(f28255m, "getInstance()");
            if (f28256n == null) {
                f28256n = new wj(context, i10);
            }
            wjVar = f28256n;
        }
        return wjVar;
    }

    private void c(sj sjVar, Map<String, String> map) {
        try {
            map = a(map);
        } catch (Exception e10) {
            o9.d().a(e10);
            hh a10 = new hh().a(cc.A, e10.getMessage()).a(cc.f23851x, Boolean.valueOf(sjVar.j())).a(cc.G, Boolean.valueOf(sjVar.m())).a(cc.f23849v, sjVar.g()).a(cc.f23850w, dk.a(sjVar)).a(cc.I, Long.valueOf(m0.f25233a.b(sjVar.e())));
            m0.f25233a.a(sjVar.e());
            mh.a(fr.f24391k, a10.a());
            IronLog.INTERNAL.error(e10.toString());
            Logger.d(f28255m, "loadInAppBiddingAd failed decoding  ADM " + e10.getMessage());
        }
        b(sjVar, map);
    }

    @Override // com.ironsource.s9
    public void b(fh.e eVar, String str) {
        ro c10;
        va d10 = d(eVar, str);
        if (d10 != null) {
            if (eVar == fh.e.Interstitial) {
                mo b10 = b(d10);
                if (b10 != null) {
                    b10.onInterstitialOpen();
                }
            } else if (eVar != fh.e.RewardedVideo || (c10 = c(d10)) == null) {
            } else {
                c10.a();
            }
        }
    }

    private Map<String, String> a(Map<String, String> map) {
        map.put("adm", SDKUtils.decodeString(map.get("adm")));
        return map;
    }

    @Override // com.ironsource.ek
    public void b(sj sjVar) {
        Logger.d(f28255m, "destroyInstance " + sjVar.e());
        if (c(sjVar)) {
            this.f28266j.a(n1.DESTROYED, sjVar.e());
            this.f28265i.a(new xs(this.f28267k.a(sjVar.e())));
        }
        this.f28257a.a(new h(sjVar));
    }

    @Override // com.ironsource.v9
    public void c(String str) {
        ro c10;
        va d10 = d(fh.e.RewardedVideo, str);
        if (d10 == null || (c10 = c(d10)) == null) {
            return;
        }
        c10.b();
    }

    private void b(sj sjVar, Map<String, String> map) {
        Logger.d(f28255m, "loadOnNewInstance " + sjVar.e());
        this.f28257a.a(new f(sjVar, map));
    }

    @Override // com.ironsource.hr, com.ironsource.ck
    public void a(Activity activity) {
        try {
            Logger.i(f28255m, "release()");
            za.g();
            this.f28263g.b();
            this.f28257a.a((Context) activity);
            this.f28257a.destroy();
            this.f28257a = null;
        } catch (Exception e10) {
            o9.d().a(e10);
        }
        f28256n = null;
    }

    @Override // com.ironsource.u9
    public void c(String str, String str2) {
        fh.e eVar = fh.e.Interstitial;
        va d10 = d(eVar, str);
        hh hhVar = new hh();
        hhVar.a(cc.A, str2).a(cc.f23849v, str);
        if (d10 != null) {
            hh a10 = hhVar.a(cc.f23850w, nh.a(d10, eVar)).a(cc.f23852y, d10.e() == 2 ? cc.E : cc.F).a(cc.f23851x, Boolean.valueOf(nh.a(d10)));
            m0 m0Var = m0.f25233a;
            a10.a(cc.I, Long.valueOf(m0Var.b(d10.h())));
            m0Var.a(d10.h());
            mo b10 = b(d10);
            if (b10 != null) {
                b10.onInterstitialLoadFailed(str2);
            }
        }
        mh.a(fr.f24387g, hhVar.a());
    }

    @Override // com.ironsource.ek
    public void a(Activity activity, sj sjVar, Map<String, String> map) {
        this.f28263g.a(activity);
        Logger.i(f28255m, "showAd " + sjVar.e());
        va a10 = this.f28260d.a(fh.e.Interstitial, sjVar.e());
        if (a10 == null) {
            return;
        }
        this.f28257a.a(new g(a10, map));
    }

    @Override // com.ironsource.u9
    public void b(String str) {
        va d10 = d(fh.e.Interstitial, str);
        if (d10 != null) {
            sj c10 = d10.c();
            this.f28266j.a(n1.SHOW_SUCCESS, c10.e());
            if (c(c10)) {
                this.f28265i.a(new bt(this.f28267k.a(c10.e())));
            }
            mo b10 = b(d10);
            if (b10 != null) {
                b10.onInterstitialShowSuccess();
            }
        }
    }

    @Override // com.ironsource.hr
    public void c(JSONObject jSONObject) {
        this.f28257a.a(new e(jSONObject));
    }

    public void a(Context context) {
        this.f28262f = false;
        Boolean c10 = this.f28268l.c(b9.a.f23506g);
        if (c10 == null) {
            c10 = Boolean.FALSE;
        }
        boolean booleanValue = c10.booleanValue();
        this.f28262f = booleanValue;
        if (booleanValue) {
            try {
                ((Application) context).registerActivityLifecycleCallbacks(new i(this));
            } catch (Throwable th2) {
                o9.d().a(th2);
                hh hhVar = new hh();
                hhVar.a(cc.f23852y, th2.getMessage());
                mh.a(fr.f24401u, hhVar.a());
            }
        }
    }

    @Override // com.ironsource.u9
    public void b(String str, String str2) {
        va d10 = d(fh.e.Interstitial, str);
        if (d10 != null) {
            sj c10 = d10.c();
            this.f28266j.a(n1.SHOW_FAIL, c10.e());
            if (c(c10)) {
                this.f28265i.a(new at(this.f28267k.a(c10.e())));
            }
            mo b10 = b(d10);
            if (b10 != null) {
                b10.onInterstitialShowFailed(str2);
            }
        }
    }

    public boolean c(sj sjVar) {
        return sjVar.l() && !sjVar.i() && a(sjVar);
    }

    @Override // com.ironsource.s9
    public void a(fh.e eVar, String str) {
        mo b10;
        va d10 = d(eVar, str);
        if (d10 != null) {
            if (eVar == fh.e.RewardedVideo) {
                ro c10 = c(d10);
                if (c10 != null) {
                    c10.c();
                }
            } else if (eVar != fh.e.Interstitial || (b10 = b(d10)) == null) {
            } else {
                b10.onInterstitialClose();
            }
        }
    }

    @Override // com.ironsource.hr
    public void b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("demandSourceName");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        this.f28257a.a(new d(optString));
    }

    @Override // com.ironsource.s9
    public void a(fh.e eVar, String str, z2 z2Var) {
        ko a10;
        va d10 = d(eVar, str);
        if (d10 != null) {
            d10.b(2);
            if (eVar == fh.e.RewardedVideo) {
                ro c10 = c(d10);
                if (c10 != null) {
                    c10.a(z2Var);
                }
            } else if (eVar == fh.e.Interstitial) {
                mo b10 = b(d10);
                if (b10 != null) {
                    b10.onInterstitialInitSuccess();
                }
            } else if (eVar != fh.e.Banner || (a10 = a(d10)) == null) {
            } else {
                a10.onBannerInitSuccess();
            }
        }
    }

    @Override // com.ironsource.s9
    public void a(fh.e eVar, String str, String str2) {
        ko a10;
        va d10 = d(eVar, str);
        hh a11 = new hh().a(cc.f23849v, str).a(cc.f23850w, eVar).a(cc.A, str2);
        if (d10 != null) {
            m0 m0Var = m0.f25233a;
            a11.a(cc.I, Long.valueOf(m0Var.b(d10.h())));
            a11.a(cc.f23851x, Boolean.valueOf(nh.a(d10)));
            m0Var.a(d10.h());
            d10.b(3);
            if (eVar == fh.e.RewardedVideo) {
                ro c10 = c(d10);
                if (c10 != null) {
                    c10.b(str2);
                }
            } else if (eVar == fh.e.Interstitial) {
                mo b10 = b(d10);
                if (b10 != null) {
                    b10.onInterstitialInitFailed(str2);
                }
            } else if (eVar == fh.e.Banner && (a10 = a(d10)) != null) {
                a10.onBannerLoadFail(str2);
            }
        }
        mh.a(fr.f24389i, a11.a());
    }

    @Override // com.ironsource.s9
    public void a(fh.e eVar, String str, String str2, JSONObject jSONObject) {
        ko a10;
        va d10 = d(eVar, str);
        if (d10 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            Logger.i(f28255m, "Received Event Notification: " + str2 + " for demand source: " + d10.f());
            if (eVar == fh.e.Interstitial) {
                mo b10 = b(d10);
                if (b10 != null) {
                    jSONObject.put("demandSourceName", str);
                    b10.onInterstitialEventNotificationReceived(str2, jSONObject);
                }
            } else if (eVar == fh.e.RewardedVideo) {
                ro c10 = c(d10);
                if (c10 != null) {
                    jSONObject.put("demandSourceName", str);
                    c10.a(str2, jSONObject);
                }
            } else if (eVar == fh.e.Banner && (a10 = a(d10)) != null) {
                jSONObject.put("demandSourceName", str);
                if (str2.equalsIgnoreCase("impressions")) {
                    a10.onBannerShowSuccess();
                }
            }
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // com.ironsource.ek
    public void a(sj sjVar, Map<String, String> map) {
        long currentTimeMillis = System.currentTimeMillis();
        map.put(b9.h.f23657y0, String.valueOf(currentTimeMillis));
        m0.f25233a.a(sjVar.e(), currentTimeMillis);
        hh hhVar = new hh();
        hhVar.a(cc.f23851x, Boolean.valueOf(sjVar.j())).a(cc.G, Boolean.valueOf(sjVar.m())).a(cc.f23849v, sjVar.g()).a(cc.f23850w, dk.a(sjVar)).a(cc.I, Long.valueOf(currentTimeMillis));
        mh.a(fr.f24386f, hhVar.a());
        Logger.d(f28255m, "loadAd " + sjVar.e());
        o0 o0Var = new o0(sjVar);
        this.f28266j.a(o0Var);
        this.f28266j.a(new JSONObject(map), n1.LOAD_REQUEST, o0Var.c());
        if (c(sjVar)) {
            this.f28265i.a(new ys(o0Var));
        }
        if (sjVar.k()) {
            c(sjVar, map);
        } else {
            b(sjVar, map);
        }
    }

    @Override // com.ironsource.v9
    public void a(String str, int i10) {
        ro c10;
        va d10 = d(fh.e.RewardedVideo, str);
        if (d10 == null || (c10 = c(d10)) == null) {
            return;
        }
        c10.a(i10);
    }

    @Override // com.ironsource.t9
    public void a(String str, wg wgVar) {
        ko a10;
        va d10 = d(fh.e.Banner, str);
        if (d10 == null || (a10 = a(d10)) == null) {
            return;
        }
        a10.onBannerLoadSuccess(d10.c(), wgVar);
    }

    @Override // com.ironsource.t9
    public void a(String str, String str2) {
        ko a10;
        va d10 = d(fh.e.Banner, str);
        if (d10 == null || (a10 = a(d10)) == null) {
            return;
        }
        a10.onBannerLoadFail(str2);
    }

    @Override // com.ironsource.hr
    public void a(String str, String str2, int i10) {
        fh.e productType;
        va a10;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (productType = SDKUtils.getProductType(str)) == null || (a10 = this.f28260d.a(productType, str2)) == null) {
            return;
        }
        a10.c(i10);
    }

    @Override // com.ironsource.hr
    public void a(String str, String str2, String str3, Map<String, String> map, mo moVar) {
        this.f28258b = str;
        this.f28259c = str2;
        this.f28257a.a(new c(str, str2, this.f28260d.a(fh.e.Interstitial, str3, map, moVar)));
    }

    @Override // com.ironsource.hr
    public void a(String str, String str2, String str3, Map<String, String> map, ro roVar) {
        this.f28258b = str;
        this.f28259c = str2;
        this.f28257a.a(new a(str, str2, this.f28260d.a(fh.e.RewardedVideo, str3, map, roVar)));
    }

    @Override // com.ironsource.u9
    public void a(String str, JSONObject jSONObject) {
        fh.e eVar = fh.e.Interstitial;
        va d10 = d(eVar, str);
        hh a10 = new hh().a(cc.f23849v, str);
        if (d10 != null) {
            sj c10 = d10.c();
            this.f28266j.a(jSONObject, n1.LOAD_SUCCESS, c10.e());
            if (c(c10)) {
                this.f28265i.a(new zs(this.f28267k.a(c10.e())));
            }
            hh a11 = a10.a(cc.f23850w, nh.a(d10, eVar)).a(cc.f23851x, Boolean.valueOf(nh.a(d10)));
            m0 m0Var = m0.f25233a;
            a11.a(cc.I, Long.valueOf(m0Var.b(d10.h())));
            m0Var.a(d10.h());
            mo b10 = b(d10);
            if (b10 != null) {
                b10.onInterstitialLoadSuccess(d10.c());
            }
        }
        mh.a(fr.f24392l, a10.a());
    }

    @Override // com.ironsource.hr
    public void a(JSONObject jSONObject) {
        this.f28257a.a(new b(jSONObject));
    }

    @Override // com.ironsource.ek
    public boolean a(sj sjVar) {
        Logger.d(f28255m, "isAdAvailable " + sjVar.e());
        va a10 = this.f28260d.a(fh.e.Interstitial, sjVar.e());
        if (a10 == null) {
            return false;
        }
        return a10.d();
    }

    @Override // com.ironsource.hr
    public boolean a(String str) {
        return this.f28257a.a(str);
    }
}
