package com.ironsource;

import android.content.Context;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.jp;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
/* loaded from: classes4.dex */
public final class yr {

    /* renamed from: b */
    private static ps f28555b;

    /* renamed from: h */
    private static lr f28561h;

    /* renamed from: i */
    private static nr f28562i;

    /* renamed from: j */
    private static boolean f28563j;

    /* renamed from: k */
    private static long f28564k;

    /* renamed from: a */
    public static final yr f28554a = new yr();

    /* renamed from: c */
    private static final xj.j f28556c = xj.k.a(a.f28565a);

    /* renamed from: d */
    private static final String f28557d = yr.class.getSimpleName();

    /* renamed from: e */
    private static final cs f28558e = new cs();

    /* renamed from: f */
    private static final ks f28559f = new ks();

    /* renamed from: g */
    private static final List<rr> f28560g = new ArrayList();

    /* loaded from: classes4.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<cf> {

        /* renamed from: a */
        public static final a f28565a = new a();

        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final cf invoke() {
            return nm.f26352r.d().v();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements rr {

        /* renamed from: a */
        final /* synthetic */ Context f28566a;

        b(Context context) {
            this.f28566a = context;
        }

        public static final void a(Context applicationContext, lr sdkConfig) {
            kotlin.jvm.internal.r.g(sdkConfig, "$sdkConfig");
            yr yrVar = yr.f28554a;
            kotlin.jvm.internal.r.f(applicationContext, "applicationContext");
            yrVar.a(applicationContext, sdkConfig);
        }

        public static final void b(nr error) {
            kotlin.jvm.internal.r.g(error, "$error");
            yr.f28554a.a(error);
        }

        @Override // com.ironsource.rr
        public void a(lr sdkConfig) {
            kotlin.jvm.internal.r.g(sdkConfig, "sdkConfig");
            yr.f28558e.a(new x20(this.f28566a, sdkConfig));
        }

        @Override // com.ironsource.rr
        public void a(nr error) {
            kotlin.jvm.internal.r.g(error, "error");
            yr.f28558e.a(new w20(error));
        }
    }

    private yr() {
    }

    public static final void f() {
        f28554a.a(true);
    }

    public final void e() {
        f28558e.c(new q20());
    }

    private final void a(Context context, bk bkVar, ms msVar) {
        bkVar.h(msVar.f().h());
        bkVar.b(msVar.f().d());
        a4 b10 = msVar.c().b();
        kotlin.jvm.internal.r.d(b10);
        bkVar.a(b10.a());
        bkVar.c(b10.b().b());
        bkVar.b(b10.j().b());
        bkVar.a(Boolean.valueOf(IronSourceUtils.getFirstSession(context)));
        a4 b11 = msVar.c().b();
        kotlin.jvm.internal.r.d(b11);
        bkVar.b(b11.e().b());
    }

    private final as b() {
        return f28561h != null ? as.INITIATED : f28562i != null ? as.INIT_FAILED : f28563j ? as.INIT_IN_PROGRESS : as.NOT_INIT;
    }

    private final cf c() {
        return (cf) f28556c.getValue();
    }

    private final void d() {
        if (nm.f26352r.d().d().g()) {
            br.i().a(new zb(IronSourceConstants.EP_CONFIG_RECEIVED, null));
        }
    }

    public final void a(Context context, lr lrVar) {
        b(lrVar);
        k4 a10 = lrVar.a();
        xa xaVar = xa.f28366a;
        xaVar.c(a10.g());
        nm.f26352r.a().x().a(a10.c());
        xaVar.a(a10.f());
        xaVar.a(a10.j());
        IronSourceThreadManager.INSTANCE.setUseSharedExecutorService(a10.h());
        c().a(a10);
        cs csVar = f28558e;
        a(context, csVar.c(), lrVar.d());
        csVar.a(new Date().getTime() - f28564k, lrVar.f());
        ps psVar = new ps();
        f28555b = psVar;
        psVar.a(c());
        IronSourceUtils.saveLastResponse(context, lrVar.d().toString());
        pj.i().c(true);
        br.i().c(true);
        jp.P.c(true);
        b(context, lrVar);
        IronSourceLoggerManager.getLogger(0).setDebugLevel(lrVar.e().b());
        d4 b10 = lrVar.b();
        if (b10.f()) {
            csVar.a(b10);
        }
        a(lrVar);
        new jp.a().a();
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void b(android.content.Context r8, com.ironsource.lr r9) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.yr.b(android.content.Context, com.ironsource.lr):void");
    }

    public static final void c(nr error) {
        kotlin.jvm.internal.r.g(error, "$error");
        f28554a.a(error);
    }

    public static final void a(Context context, rr listener, sr initRequest, Context context2) {
        kotlin.jvm.internal.r.g(context, "$context");
        kotlin.jvm.internal.r.g(listener, "$listener");
        kotlin.jvm.internal.r.g(initRequest, "$initRequest");
        j.f24866a.a(context);
        lr lrVar = f28561h;
        if (lrVar != null) {
            f28554a.a(listener, lrVar);
            return;
        }
        f28560g.add(listener);
        if (f28563j) {
            return;
        }
        f28562i = null;
        f28554a.a(true);
        f28564k = new Date().getTime();
        f28559f.a(context, initRequest, f28558e, new b(context2));
    }

    private final void b(h4 h4Var, Context context, ms msVar) {
        br.i().a(h4Var.c(), context);
        br.i().b(h4Var.d(), context);
        br.i().b(h4Var.f());
        br.i().a(h4Var.e());
        br.i().c(h4Var.a());
        br.i().c(h4Var.i(), context);
        br.i().a(h4Var.h(), context);
        br.i().b(h4Var.j(), context);
        br.i().d(h4Var.g(), context);
        br i10 = br.i();
        a4 b10 = msVar.c().b();
        kotlin.jvm.internal.r.d(b10);
        i10.a(b10.i());
        br.i().a(h4Var.k());
        br.i().d(h4Var.b());
    }

    private final void b(lr lrVar) {
        f28561h = lrVar;
        a(false);
    }

    public final void a(Context context, sr initRequest, rr listener) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(initRequest, "initRequest");
        kotlin.jvm.internal.r.g(listener, "listener");
        f28558e.c(new r20(context, listener, initRequest, context.getApplicationContext()));
    }

    private final void a(h4 h4Var, Context context, ms msVar) {
        pj.i().a(h4Var.c(), context);
        pj.i().b(h4Var.d(), context);
        pj.i().b(h4Var.f());
        pj.i().a(h4Var.e());
        pj.i().c(h4Var.a());
        pj.i().c(h4Var.i(), context);
        pj.i().a(h4Var.h(), context);
        pj.i().b(h4Var.j(), context);
        pj.i().d(h4Var.g(), context);
        pj i10 = pj.i();
        a4 b10 = msVar.c().b();
        kotlin.jvm.internal.r.d(b10);
        i10.a(b10.i());
        pj.i().a(h4Var.k());
        pj.i().d(h4Var.b());
    }

    public final void b(nr error) {
        kotlin.jvm.internal.r.g(error, "error");
        f28558e.c(new s20(error));
    }

    private final void a(lr lrVar) {
        for (rr rrVar : f28560g) {
            a(rrVar, lrVar);
        }
        f28560g.clear();
    }

    public static final void b(rr listener, lr sdkConfig) {
        kotlin.jvm.internal.r.g(listener, "$listener");
        kotlin.jvm.internal.r.g(sdkConfig, "$sdkConfig");
        listener.a(sdkConfig);
    }

    public final void a(nr nrVar) {
        f28562i = nrVar;
        a(false);
        for (rr rrVar : f28560g) {
            a(rrVar, nrVar);
        }
        f28560g.clear();
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        logger.log(ironSourceTag, "Mediation availability false reason: " + nrVar, 1);
    }

    public static final void b(rr listener, nr error) {
        kotlin.jvm.internal.r.g(listener, "$listener");
        kotlin.jvm.internal.r.g(error, "$error");
        listener.a(error);
    }

    private final void a(rr rrVar, lr lrVar) {
        f28558e.e(new v20(rrVar, lrVar));
    }

    public static final void b(tr serverResponse) {
        kotlin.jvm.internal.r.g(serverResponse, "$serverResponse");
        lr lrVar = new lr(serverResponse);
        yr yrVar = f28554a;
        yrVar.b(lrVar);
        yrVar.a(lrVar);
    }

    private final void a(rr rrVar, nr nrVar) {
        f28558e.e(new u20(rrVar, nrVar));
    }

    public final void a(tr serverResponse) {
        kotlin.jvm.internal.r.g(serverResponse, "serverResponse");
        f28558e.c(new t20(serverResponse));
    }

    private final void a(boolean z10) {
        f28563j = z10;
        f28558e.a(b());
    }
}
