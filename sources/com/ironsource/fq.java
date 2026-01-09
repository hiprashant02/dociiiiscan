package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.OutcomeReceiver;
import com.ironsource.b9;
import com.ironsource.da;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class fq {

    /* renamed from: a  reason: collision with root package name */
    private final sf f24375a;

    /* renamed from: b  reason: collision with root package name */
    private final jk.a<Long> f24376b;

    /* renamed from: c  reason: collision with root package name */
    private final yf f24377c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f24378d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public /* synthetic */ class a extends kotlin.jvm.internal.o implements jk.a<Long> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f24379a = new a();

        a() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements OutcomeReceiver<Object, Exception> {
        b() {
        }

        @Override // android.os.OutcomeReceiver
        /* renamed from: a */
        public void onError(Exception error) {
            kotlin.jvm.internal.r.g(error, "error");
            fq.this.a(error.getMessage());
        }

        @Override // android.os.OutcomeReceiver
        public void onResult(Object obj) {
            fq.this.c();
        }
    }

    public fq() {
        this(null, null, null, null, 15, null);
    }

    private final Uri a(Context context) {
        boolean x10;
        of f10 = this.f24377c.f();
        String connectionType = IronSourceUtils.getConnectionType(context);
        Uri.Builder appendQueryParameter = new Uri.Builder().scheme(AuthenticationConstants.HTTPS_PROTOCOL_STRING).authority("android-att.ironsrc.mobi").path("register_trigger").appendQueryParameter("osVersion", Build.VERSION.RELEASE).appendQueryParameter("apiLevel", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter(b9.i.f23682l, Build.MODEL).appendQueryParameter("sdkVersion", IronSourceUtils.getSDKVersion()).appendQueryParameter("bundleID", context.getPackageName()).appendQueryParameter(ge.S0, f10.p(context)).appendQueryParameter(ge.I0, f10.G(context)).appendQueryParameter(ge.K0, f10.t(context)).appendQueryParameter("isFirstSession", String.valueOf(b(context))).appendQueryParameter("coppa", b()).appendQueryParameter(ge.f24518g0, String.valueOf(k1.a())).appendQueryParameter("origin", "1").appendQueryParameter(da.a.f23979d, String.valueOf(this.f24376b.invoke().longValue())).appendQueryParameter(b9.i.f23701x, f10.b(context)).appendQueryParameter("deviceCarrier", f10.j(context)).appendQueryParameter(b9.i.f23697t, connectionType);
        x10 = kotlin.text.u.x(connectionType, x8.f28357b, true);
        Uri build = appendQueryParameter.appendQueryParameter(x8.f28357b, String.valueOf(x10)).build();
        kotlin.jvm.internal.r.f(build, "Builder()\n        .schem…arameter\n        .build()");
        return build;
    }

    private final String b() {
        Object K;
        ConcurrentHashMap<String, List<String>> c10 = rk.b().c();
        String str = null;
        List<String> list = c10 != null ? c10.get(com.ironsource.mediationsdk.metadata.a.f25787b) : null;
        if (list != null) {
            K = yj.z.K(list);
            str = (String) K;
        }
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        this.f24375a.a(new zb(55, null));
    }

    private final void d() {
        this.f24375a.a(new zb(54, null));
    }

    public fq(sf eventManager, jk.a<Long> getTimeFunction, yf serviceProvider, Executor executor) {
        kotlin.jvm.internal.r.g(eventManager, "eventManager");
        kotlin.jvm.internal.r.g(getTimeFunction, "getTimeFunction");
        kotlin.jvm.internal.r.g(serviceProvider, "serviceProvider");
        kotlin.jvm.internal.r.g(executor, "executor");
        this.f24375a = eventManager;
        this.f24376b = getTimeFunction;
        this.f24377c = serviceProvider;
        this.f24378d = executor;
    }

    private final OutcomeReceiver<Object, Exception> a() {
        return new b();
    }

    private final boolean b(Context context) {
        return IronSourceUtils.getFirstSession(context);
    }

    public final void c(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        d();
        try {
            MeasurementManager a10 = k1.a(context);
            if (a10 == null) {
                a("could not obtain measurement manager");
            } else {
                a10.registerTrigger(a(context), this.f24378d, a());
            }
        } catch (Exception e10) {
            a(e10.getMessage());
            o9.d().a(e10);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ fq(com.ironsource.sf r1, jk.a r2, com.ironsource.yf r3, java.util.concurrent.Executor r4, int r5, kotlin.jvm.internal.j r6) {
        /*
            r0 = this;
            r6 = r5 & 1
            if (r6 == 0) goto Ld
            com.ironsource.br r1 = com.ironsource.br.i()
            java.lang.String r6 = "getInstance()"
            kotlin.jvm.internal.r.f(r1, r6)
        Ld:
            r6 = r5 & 2
            if (r6 == 0) goto L13
            com.ironsource.fq$a r2 = com.ironsource.fq.a.f24379a
        L13:
            r6 = r5 & 4
            if (r6 == 0) goto L1d
            com.ironsource.nm$b r3 = com.ironsource.nm.f26352r
            com.ironsource.yf r3 = r3.d()
        L1d:
            r5 = r5 & 8
            if (r5 == 0) goto L2a
            java.util.concurrent.ExecutorService r4 = java.util.concurrent.Executors.newSingleThreadExecutor()
            java.lang.String r5 = "newSingleThreadExecutor()"
            kotlin.jvm.internal.r.f(r4, r5)
        L2a:
            r0.<init>(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.fq.<init>(com.ironsource.sf, jk.a, com.ironsource.yf, java.util.concurrent.Executor, int, kotlin.jvm.internal.j):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        this.f24375a.a(new zb(56, new JSONObject().put("reason", str)));
    }
}
