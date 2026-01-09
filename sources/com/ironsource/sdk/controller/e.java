package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.Log;
import com.ironsource.b9;
import com.ironsource.cc;
import com.ironsource.e9;
import com.ironsource.fh;
import com.ironsource.fr;
import com.ironsource.gb;
import com.ironsource.gh;
import com.ironsource.hh;
import com.ironsource.ig;
import com.ironsource.m0;
import com.ironsource.mh;
import com.ironsource.mw;
import com.ironsource.nh;
import com.ironsource.nm;
import com.ironsource.o9;
import com.ironsource.pm;
import com.ironsource.q8;
import com.ironsource.qm;
import com.ironsource.qn;
import com.ironsource.re;
import com.ironsource.s3;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.controller.f;
import com.ironsource.sdk.controller.l;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.t9;
import com.ironsource.te;
import com.ironsource.u9;
import com.ironsource.v9;
import com.ironsource.va;
import com.ironsource.vc;
import com.ironsource.wa;
import com.ironsource.wc;
import com.ironsource.x9;
import com.ironsource.y9;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class e implements com.ironsource.sdk.controller.c, com.ironsource.sdk.controller.l {

    /* renamed from: b */
    private com.ironsource.sdk.controller.l f27187b;

    /* renamed from: d */
    private CountDownTimer f27189d;

    /* renamed from: g */
    private final ig f27192g;

    /* renamed from: h */
    private final mw f27193h;

    /* renamed from: k */
    private final qn f27196k;

    /* renamed from: a */
    private final String f27186a = e.class.getSimpleName();

    /* renamed from: c */
    private fh.b f27188c = fh.b.None;

    /* renamed from: e */
    private final q8 f27190e = new q8("NativeCommandExecutor");

    /* renamed from: f */
    private final q8 f27191f = new q8("ControllerCommandsExecutor");

    /* renamed from: i */
    private final Map<String, l.a> f27194i = new HashMap();

    /* renamed from: j */
    private final Map<String, l.b> f27195j = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f27197a;

        /* renamed from: b */
        final /* synthetic */ u9 f27198b;

        a(JSONObject jSONObject, u9 u9Var) {
            e.this = r1;
            this.f27197a = jSONObject;
            this.f27198b = u9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.a(this.f27197a, this.f27198b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ va f27200a;

        /* renamed from: b */
        final /* synthetic */ Map f27201b;

        /* renamed from: c */
        final /* synthetic */ u9 f27202c;

        b(va vaVar, Map map, u9 u9Var) {
            e.this = r1;
            this.f27200a = vaVar;
            this.f27201b = map;
            this.f27202c = u9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.a(this.f27200a, this.f27201b, this.f27202c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f27204a;

        /* renamed from: b */
        final /* synthetic */ String f27205b;

        /* renamed from: c */
        final /* synthetic */ va f27206c;

        /* renamed from: d */
        final /* synthetic */ t9 f27207d;

        c(String str, String str2, va vaVar, t9 t9Var) {
            e.this = r1;
            this.f27204a = str;
            this.f27205b = str2;
            this.f27206c = vaVar;
            this.f27207d = t9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.a(this.f27204a, this.f27205b, this.f27206c, this.f27207d);
            }
        }
    }

    /* loaded from: classes4.dex */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f27209a;

        /* renamed from: b */
        final /* synthetic */ t9 f27210b;

        d(JSONObject jSONObject, t9 t9Var) {
            e.this = r1;
            this.f27209a = jSONObject;
            this.f27210b = t9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.a(this.f27209a, this.f27210b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ironsource.sdk.controller.e$e */
    /* loaded from: classes4.dex */
    public class RunnableC0413e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ va f27212a;

        RunnableC0413e(va vaVar) {
            e.this = r1;
            this.f27212a = vaVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.a(this.f27212a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ va f27214a;

        f(va vaVar) {
            e.this = r1;
            this.f27214a = vaVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.b(this.f27214a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ va f27216a;

        /* renamed from: b */
        final /* synthetic */ Map f27217b;

        /* renamed from: c */
        final /* synthetic */ t9 f27218c;

        g(va vaVar, Map map, t9 t9Var) {
            e.this = r1;
            this.f27216a = vaVar;
            this.f27217b = map;
            this.f27218c = t9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.a(this.f27216a, this.f27217b, this.f27218c);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ l.a f27220a;

        /* renamed from: b */
        final /* synthetic */ f.c f27221b;

        h(l.a aVar, f.c cVar) {
            e.this = r1;
            this.f27220a = aVar;
            this.f27221b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                if (this.f27220a != null) {
                    e.this.f27194i.put(this.f27221b.f(), this.f27220a);
                }
                e.this.f27187b.a(this.f27221b, this.f27220a);
            }
        }
    }

    /* loaded from: classes4.dex */
    class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f27223a;

        i(JSONObject jSONObject) {
            e.this = r1;
            this.f27223a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.b(this.f27223a);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class j implements Runnable {
        j() {
            e.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.destroy();
                e.this.f27187b = null;
            }
        }
    }

    /* loaded from: classes4.dex */
    public class k extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(long j10, long j11) {
            super(j10, j11);
            e.this = r1;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.i(e.this.f27186a, "Global Controller Timer Finish");
            e.this.d(b9.c.f23536k);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            String str = e.this.f27186a;
            Logger.i(str, "Global Controller Timer Tick " + j10);
        }
    }

    /* loaded from: classes4.dex */
    public class l implements Runnable {
        l() {
            e.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.c();
        }
    }

    /* loaded from: classes4.dex */
    public class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f27228a;

        /* renamed from: b */
        final /* synthetic */ String f27229b;

        m(String str, String str2) {
            e.this = r1;
            this.f27228a = str;
            this.f27229b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                e eVar = e.this;
                eVar.f27187b = eVar.b(eVar.f27193h.b(), e.this.f27193h.d(), e.this.f27193h.f(), e.this.f27193h.e(), e.this.f27193h.g(), e.this.f27193h.c(), this.f27228a, this.f27229b);
                e.this.f27187b.a();
            } catch (Throwable th2) {
                o9.d().a(th2);
                e.this.d(Log.getStackTraceString(th2));
            }
        }
    }

    /* loaded from: classes4.dex */
    public class n extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(long j10, long j11) {
            super(j10, j11);
            e.this = r1;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.i(e.this.f27186a, "Recovered Controller | Global Controller Timer Finish");
            e.this.d(b9.c.f23536k);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            String str = e.this.f27186a;
            Logger.i(str, "Recovered Controller | Global Controller Timer Tick " + j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class o implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f27232a;

        /* renamed from: b */
        final /* synthetic */ String f27233b;

        /* renamed from: c */
        final /* synthetic */ va f27234c;

        /* renamed from: d */
        final /* synthetic */ v9 f27235d;

        o(String str, String str2, va vaVar, v9 v9Var) {
            e.this = r1;
            this.f27232a = str;
            this.f27233b = str2;
            this.f27234c = vaVar;
            this.f27235d = v9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.a(this.f27232a, this.f27233b, this.f27234c, this.f27235d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class p implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f27237a;

        /* renamed from: b */
        final /* synthetic */ v9 f27238b;

        p(JSONObject jSONObject, v9 v9Var) {
            e.this = r1;
            this.f27237a = jSONObject;
            this.f27238b = v9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.a(this.f27237a, this.f27238b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class q implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f27240a;

        /* renamed from: b */
        final /* synthetic */ String f27241b;

        /* renamed from: c */
        final /* synthetic */ va f27242c;

        /* renamed from: d */
        final /* synthetic */ u9 f27243d;

        q(String str, String str2, va vaVar, u9 u9Var) {
            e.this = r1;
            this.f27240a = str;
            this.f27241b = str2;
            this.f27242c = vaVar;
            this.f27243d = u9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.a(this.f27240a, this.f27241b, this.f27242c, this.f27243d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class r implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f27245a;

        /* renamed from: b */
        final /* synthetic */ u9 f27246b;

        r(String str, u9 u9Var) {
            e.this = r1;
            this.f27245a = str;
            this.f27246b = u9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f27187b != null) {
                e.this.f27187b.a(this.f27245a, this.f27246b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class s implements Runnable {

        /* renamed from: a */
        final /* synthetic */ va f27248a;

        /* renamed from: b */
        final /* synthetic */ Map f27249b;

        /* renamed from: c */
        final /* synthetic */ u9 f27250c;

        s(va vaVar, Map map, u9 u9Var) {
            e.this = r1;
            this.f27248a = vaVar;
            this.f27249b = map;
            this.f27250c = u9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            mh.a(fr.f24390j, new hh().a(cc.f23849v, this.f27248a.f()).a(cc.f23850w, nh.a(this.f27248a, fh.e.Interstitial)).a(cc.f23851x, Boolean.valueOf(nh.a(this.f27248a))).a(cc.I, Long.valueOf(m0.f25233a.b(this.f27248a.h()))).a());
            if (e.this.f27187b != null) {
                e.this.f27187b.b(this.f27248a, this.f27249b, this.f27250c);
            }
        }
    }

    public e(Context context, e9 e9Var, wa waVar, ig igVar, int i10, JSONObject jSONObject, String str, String str2, qn qnVar) {
        this.f27196k = qnVar;
        this.f27192g = igVar;
        String networkStorageDir = IronSourceStorageUtils.getNetworkStorageDir(context);
        gb a10 = gb.a(networkStorageDir, igVar, jSONObject);
        this.f27193h = new mw(context, e9Var, waVar, i10, a10, networkStorageDir);
        a(context, e9Var, waVar, i10, a10, networkStorageDir, str, str2);
    }

    private l.a h() {
        return new y(this);
    }

    private l.b i() {
        return new w(this);
    }

    private void k() {
        Logger.i(this.f27186a, "handleReadyState");
        this.f27188c = fh.b.Ready;
        CountDownTimer countDownTimer = this.f27189d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        m();
        this.f27191f.c();
        this.f27191f.a();
        com.ironsource.sdk.controller.l lVar = this.f27187b;
        if (lVar != null) {
            lVar.e();
        }
    }

    private boolean l() {
        return fh.b.Ready.equals(this.f27188c);
    }

    private void m() {
        this.f27193h.a(true);
        com.ironsource.sdk.controller.l lVar = this.f27187b;
        if (lVar != null) {
            lVar.a(this.f27193h.i());
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void destroy() {
        Logger.i(this.f27186a, "destroy controller");
        CountDownTimer countDownTimer = this.f27189d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        q8 q8Var = this.f27191f;
        if (q8Var != null) {
            q8Var.b();
        }
        this.f27189d = null;
        b(new j());
    }

    @Override // com.ironsource.sdk.controller.l
    @Deprecated
    public void e() {
    }

    @Override // com.ironsource.sdk.controller.l
    public void f() {
        com.ironsource.sdk.controller.l lVar;
        if (l() && (lVar = this.f27187b) != null) {
            lVar.f();
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public fh.c g() {
        com.ironsource.sdk.controller.l lVar = this.f27187b;
        if (lVar != null) {
            return lVar.g();
        }
        return fh.c.None;
    }

    public com.ironsource.sdk.controller.l j() {
        return this.f27187b;
    }

    private void e(String str) {
        IronSourceNetwork.updateInitFailed(new gh(1001, str));
    }

    public v b(Context context, e9 e9Var, wa waVar, int i10, gb gbVar, String str, String str2, String str3) {
        mh.a(fr.f24383c);
        v vVar = new v(context, waVar, e9Var, this, this.f27192g, i10, gbVar, str, h(), i(), str2, str3);
        wc wcVar = new wc(context, gbVar, new vc(this.f27192g.a()), new qm(gbVar.a()));
        vVar.a(new u(context));
        vVar.a(new com.ironsource.sdk.controller.o(context));
        vVar.a(new com.ironsource.sdk.controller.q(context));
        vVar.a(new com.ironsource.sdk.controller.i(context));
        vVar.a(new com.ironsource.sdk.controller.a(context));
        vVar.a(new com.ironsource.sdk.controller.j(gbVar.a(), wcVar));
        vVar.a(new s3());
        vVar.a(new y9(context, new x9()));
        return vVar;
    }

    @Override // com.ironsource.sdk.controller.c
    public void c() {
        Logger.i(this.f27186a, "handleControllerReady ");
        this.f27196k.a(g());
        if (fh.c.Web.equals(g())) {
            mh.a(fr.f24385e, new hh().a(cc.f23852y, String.valueOf(this.f27193h.l())).a());
            IronSourceNetwork.updateInitSucceeded();
        }
        k();
    }

    @Override // com.ironsource.sdk.controller.l
    public void d() {
        com.ironsource.sdk.controller.l lVar;
        if (!l() || (lVar = this.f27187b) == null) {
            return;
        }
        lVar.d();
    }

    public /* synthetic */ void c(Context context, e9 e9Var, wa waVar, int i10, gb gbVar, String str, String str2, String str3) {
        try {
            v b10 = b(context, e9Var, waVar, i10, gbVar, str, str2, str3);
            this.f27187b = b10;
            b10.a();
        } catch (Throwable th2) {
            o9.d().a(th2);
            d(Log.getStackTraceString(th2));
        }
    }

    public void d(String str) {
        mh.a(fr.f24384d, new hh().a(cc.A, str).a());
        this.f27188c = fh.b.Loading;
        this.f27187b = new com.ironsource.sdk.controller.n(str, this.f27192g);
        this.f27190e.c();
        this.f27190e.a();
        ig igVar = this.f27192g;
        if (igVar != null) {
            igVar.c(new l());
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a() {
    }

    @Override // com.ironsource.sdk.controller.c
    public void b() {
        Logger.i(this.f27186a, "handleControllerLoaded");
        this.f27188c = fh.b.Loaded;
        this.f27190e.c();
        this.f27190e.a();
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(Activity activity) {
        this.f27187b.a(activity);
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(Context context) {
        com.ironsource.sdk.controller.l lVar;
        if (!l() || (lVar = this.f27187b) == null) {
            return;
        }
        lVar.b(context);
    }

    @Override // com.ironsource.sdk.controller.c
    public void c(String str) {
        mh.a(fr.f24405y, new hh().a(cc.f23852y, str).a());
        CountDownTimer countDownTimer = this.f27189d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        d(str);
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(Context context) {
        com.ironsource.sdk.controller.l lVar;
        if (!l() || (lVar = this.f27187b) == null) {
            return;
        }
        lVar.a(context);
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(va vaVar) {
        this.f27191f.a(new f(vaVar));
    }

    private void a(Context context, e9 e9Var, wa waVar, int i10, gb gbVar, String str, String str2, String str3) {
        int c10 = nm.S().d().c();
        if (c10 > 0) {
            mh.a(fr.B, new hh().a(cc.f23852y, String.valueOf(c10)).a());
        }
        a(new x(this, context, e9Var, waVar, i10, gbVar, str, str2, str3), c10);
        this.f27189d = new k(200000L, 1000L).start();
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(va vaVar, Map<String, String> map, u9 u9Var) {
        this.f27191f.a(new s(vaVar, map, u9Var));
    }

    private void a(fh.e eVar, va vaVar, String str, String str2) {
        String str3 = this.f27186a;
        Logger.i(str3, "recoverWebController for product: " + eVar.toString());
        hh hhVar = new hh();
        hhVar.a(cc.f23850w, eVar.toString());
        hhVar.a(cc.f23849v, vaVar.f());
        mh.a(fr.f24382b, hhVar.a());
        this.f27193h.n();
        destroy();
        b(new m(str, str2));
        this.f27189d = new n(200000L, 1000L).start();
    }

    private void b(Runnable runnable) {
        a(runnable, 0L);
    }

    public /* synthetic */ void a(pm pmVar) {
        l.b bVar = this.f27195j.get(pmVar.d());
        if (bVar != null) {
            bVar.a(pmVar);
        }
    }

    @Override // com.ironsource.sdk.controller.c
    public void b(String str) {
        Logger.i(this.f27186a, "handleControllerFailed ");
        hh hhVar = new hh();
        hhVar.a(cc.A, str);
        hhVar.a(cc.f23852y, String.valueOf(this.f27193h.l()));
        mh.a(fr.f24395o, hhVar.a());
        this.f27193h.a(false);
        e(str);
        if (this.f27189d != null) {
            Logger.i(this.f27186a, "cancel timer mControllerReadyTimer");
            this.f27189d.cancel();
        }
        d(str);
    }

    @Override // com.ironsource.ve
    public void a(re reVar) {
        fr.a aVar;
        hh hhVar;
        StringBuilder sb2;
        te b10 = reVar.b();
        if (b10 == te.SendEvent) {
            aVar = fr.A;
            hhVar = new hh();
            sb2 = new StringBuilder();
        } else if (b10 != te.NativeController) {
            return;
        } else {
            com.ironsource.sdk.controller.n nVar = new com.ironsource.sdk.controller.n(reVar.a(), this.f27192g);
            this.f27187b = nVar;
            this.f27196k.a(nVar.g());
            fr.a aVar2 = fr.f24384d;
            hh hhVar2 = new hh();
            mh.a(aVar2, hhVar2.a(cc.A, reVar.a() + " : strategy: " + b10).a());
            aVar = fr.A;
            hhVar = new hh();
            sb2 = new StringBuilder();
        }
        sb2.append(reVar.a());
        sb2.append(" : strategy: ");
        sb2.append(b10);
        mh.a(aVar, hhVar.a(cc.f23852y, sb2.toString()).a());
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(JSONObject jSONObject) {
        this.f27191f.a(new i(jSONObject));
    }

    public /* synthetic */ void a(f.a aVar) {
        l.a remove = this.f27194i.remove(aVar.c());
        if (remove != null) {
            remove.a(aVar);
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(f.c cVar, l.a aVar) {
        this.f27191f.a(new h(aVar, cVar));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(va vaVar) {
        this.f27191f.a(new RunnableC0413e(vaVar));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(va vaVar, Map<String, String> map, t9 t9Var) {
        this.f27191f.a(new g(vaVar, map, t9Var));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(va vaVar, Map<String, String> map, u9 u9Var) {
        this.f27191f.a(new b(vaVar, map, u9Var));
    }

    public void a(Runnable runnable) {
        this.f27190e.a(runnable);
    }

    private void a(Runnable runnable, long j10) {
        ig igVar = this.f27192g;
        if (igVar != null) {
            igVar.d(runnable, j10);
        } else {
            Logger.e(this.f27186a, "mThreadManager = null");
        }
    }

    public void a(String str, l.b bVar) {
        this.f27195j.put(str, bVar);
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, u9 u9Var) {
        Logger.i(this.f27186a, "load interstitial");
        this.f27191f.a(new r(str, u9Var));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, va vaVar, t9 t9Var) {
        if (this.f27193h.a(g(), this.f27188c)) {
            a(fh.e.Banner, vaVar, str, str2);
        }
        this.f27191f.a(new c(str, str2, vaVar, t9Var));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, va vaVar, u9 u9Var) {
        if (this.f27193h.a(g(), this.f27188c)) {
            a(fh.e.Interstitial, vaVar, str, str2);
        }
        this.f27191f.a(new q(str, str2, vaVar, u9Var));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, va vaVar, v9 v9Var) {
        if (this.f27193h.a(g(), this.f27188c)) {
            a(fh.e.RewardedVideo, vaVar, str, str2);
        }
        this.f27191f.a(new o(str, str2, vaVar, v9Var));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, t9 t9Var) {
        this.f27191f.a(new d(jSONObject, t9Var));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, u9 u9Var) {
        this.f27191f.a(new a(jSONObject, u9Var));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, v9 v9Var) {
        this.f27191f.a(new p(jSONObject, v9Var));
    }

    @Override // com.ironsource.sdk.controller.l
    public boolean a(String str) {
        if (this.f27187b == null || !l()) {
            return false;
        }
        return this.f27187b.a(str);
    }
}
