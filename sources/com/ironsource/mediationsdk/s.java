package com.ironsource.mediationsdk;

import android.content.Context;
import android.content.IntentFilter;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.a4;
import com.ironsource.as;
import com.ironsource.bk;
import com.ironsource.br;
import com.ironsource.bs;
import com.ironsource.cf;
import com.ironsource.de;
import com.ironsource.dq;
import com.ironsource.e4;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.eo;
import com.ironsource.fq;
import com.ironsource.jp;
import com.ironsource.k4;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.integration.IntegrationHelper;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.ms;
import com.ironsource.nm;
import com.ironsource.no;
import com.ironsource.ns;
import com.ironsource.o9;
import com.ironsource.om;
import com.ironsource.ps;
import com.ironsource.xa;
import com.ironsource.zb;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class s implements eo {
    private static s A;

    /* renamed from: a  reason: collision with root package name */
    private ps f25951a;

    /* renamed from: p  reason: collision with root package name */
    private NetworkStateReceiver f25966p;

    /* renamed from: q  reason: collision with root package name */
    private CountDownTimer f25967q;

    /* renamed from: t  reason: collision with root package name */
    private String f25970t;

    /* renamed from: u  reason: collision with root package name */
    private ms f25971u;

    /* renamed from: v  reason: collision with root package name */
    private SegmentListener f25972v;

    /* renamed from: x  reason: collision with root package name */
    private long f25974x;

    /* renamed from: b  reason: collision with root package name */
    private int f25952b = e.f25991f;

    /* renamed from: c  reason: collision with root package name */
    private cf f25953c = nm.S().v();

    /* renamed from: d  reason: collision with root package name */
    private final String f25954d = "appKey";

    /* renamed from: e  reason: collision with root package name */
    private final String f25955e = getClass().getSimpleName();

    /* renamed from: l  reason: collision with root package name */
    private boolean f25962l = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f25964n = false;

    /* renamed from: r  reason: collision with root package name */
    private List<no> f25968r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private String f25969s = "";

    /* renamed from: z  reason: collision with root package name */
    private f f25976z = new a();

    /* renamed from: m  reason: collision with root package name */
    private Handler f25963m = IronSourceThreadManager.INSTANCE.getInitHandler();

    /* renamed from: f  reason: collision with root package name */
    private int f25956f = 1;

    /* renamed from: g  reason: collision with root package name */
    private int f25957g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f25958h = 62;

    /* renamed from: i  reason: collision with root package name */
    private int f25959i = 12;

    /* renamed from: j  reason: collision with root package name */
    private int f25960j = 5;

    /* renamed from: o  reason: collision with root package name */
    private AtomicBoolean f25965o = new AtomicBoolean(true);

    /* renamed from: k  reason: collision with root package name */
    private boolean f25961k = false;

    /* renamed from: w  reason: collision with root package name */
    private boolean f25973w = false;

    /* renamed from: y  reason: collision with root package name */
    private bk f25975y = new bk();

    /* loaded from: classes4.dex */
    class a extends f {
        a() {
            super();
        }

        @Override // java.lang.Runnable
        public void run() {
            ns i10;
            try {
                p m10 = p.m();
                if (!TextUtils.isEmpty(s.this.f25969s)) {
                    de.a().a("userId", s.this.f25969s);
                }
                if (!TextUtils.isEmpty(s.this.f25970t)) {
                    de.a().a("appKey", s.this.f25970t);
                }
                s.this.f25975y.h(s.this.f25969s);
                s.this.f25974x = new Date().getTime();
                dq.c().a();
                s.this.f25971u = m10.b(ContextProvider.getInstance().getApplicationContext(), s.this.f25969s, this.f25994c);
                if (s.this.f25971u != null) {
                    s.this.f25963m.removeCallbacks(this);
                    if (s.this.f25971u.p()) {
                        s.this.b(d.INITIATED);
                        new om().a(s.this.f25971u.c().b().d().b(), m10.B());
                        k4 e10 = s.this.f25971u.c().b().e();
                        if (e10 != null) {
                            xa xaVar = xa.f28366a;
                            xaVar.c(e10.g());
                            xaVar.a(e10.f());
                            xaVar.a(e10.j());
                            IronSourceThreadManager.INSTANCE.setUseSharedExecutorService(e10.h());
                            s.this.f25953c.a(e10);
                        }
                        s.this.a(ContextProvider.getInstance().getApplicationContext(), s.this.f25971u);
                        m10.a(new Date().getTime() - s.this.f25974x, s.this.f25971u.h());
                        if (e10 != null && e10.e()) {
                            new fq(br.i(), new b0(), nm.S(), IronSourceThreadManager.INSTANCE.getThreadPoolExecutor()).c(ContextProvider.getInstance().getApplicationContext());
                        }
                        s.this.f25951a = new ps();
                        s.this.f25951a.a(s.this.f25953c);
                        if (s.this.f25971u.c().b().f() && ContextProvider.getInstance().getApplicationContext() != null) {
                            IntegrationHelper.validateIntegration(ContextProvider.getInstance().getApplicationContext());
                        }
                        List<IronSource.AD_UNIT> g10 = s.this.f25971u.g();
                        for (no noVar : s.this.f25968r) {
                            noVar.a(g10, s.this.h(), s.this.f25971u.c());
                        }
                        new jp.a().a();
                        if (s.this.f25972v != null && (i10 = s.this.f25971u.c().b().i()) != null && !TextUtils.isEmpty(i10.c())) {
                            s.this.f25972v.onSegmentReceived(i10.c());
                        }
                        e4 c10 = s.this.f25971u.c().b().c();
                        if (c10.f()) {
                            o9.d().a(c10.b(), c10.d(), c10.c(), c10.e(), IronSourceUtils.getSessionId(), c10.a(), c10.g());
                        }
                    } else if (!s.this.f25962l) {
                        s.this.b(d.INIT_FAILED);
                        s.this.f25962l = true;
                        for (no noVar2 : s.this.f25968r) {
                            noVar2.d("serverResponseIsNotValid");
                        }
                    }
                } else {
                    if (s.this.f25957g == 3) {
                        s.this.f25973w = true;
                        for (no noVar3 : s.this.f25968r) {
                            noVar3.a();
                        }
                    }
                    if (this.f25992a && s.this.f25957g < s.this.f25958h) {
                        s.this.f25961k = true;
                        s.this.f25963m.postDelayed(this, s.this.f25956f * 1000);
                        if (s.this.f25957g < s.this.f25959i) {
                            s.a(s.this, 2);
                        }
                    }
                    if ((!this.f25992a || s.this.f25957g == s.this.f25960j) && !s.this.f25962l) {
                        s.this.f25962l = true;
                        if (TextUtils.isEmpty(this.f25993b)) {
                            this.f25993b = "noServerResponse";
                        }
                        for (no noVar4 : s.this.f25968r) {
                            noVar4.d(this.f25993b);
                        }
                        s.this.b(d.INIT_FAILED);
                        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: No server response", 1);
                    }
                    s.f(s.this);
                }
                s.this.e();
            } catch (Exception e11) {
                o9.d().a(e11);
                IronLog.INTERNAL.error(e11.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* loaded from: classes4.dex */
        class a extends CountDownTimer {
            a(long j10, long j11) {
                super(j10, j11);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (!s.this.f25962l) {
                    s.this.f25962l = true;
                    for (no noVar : s.this.f25968r) {
                        noVar.d("noInternetConnection");
                    }
                    IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: No internet connection", 1);
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j10) {
                if (j10 <= 45000) {
                    s.this.f25973w = true;
                    for (no noVar : s.this.f25968r) {
                        noVar.a();
                    }
                }
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s.this.f25967q = new a(60000L, 15000L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f25980a;

        static {
            int[] iArr = new int[d.values().length];
            f25980a = iArr;
            try {
                iArr[d.INIT_IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25980a[d.INIT_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25980a[d.INITIATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public enum d {
        NOT_INIT,
        INIT_IN_PROGRESS,
        INIT_FAILED,
        INITIATED
    }

    /* loaded from: classes4.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public static int f25986a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static int f25987b = 1;

        /* renamed from: c  reason: collision with root package name */
        public static int f25988c = 2;

        /* renamed from: d  reason: collision with root package name */
        public static int f25989d = 3;

        /* renamed from: e  reason: collision with root package name */
        public static int f25990e = 4;

        /* renamed from: f  reason: collision with root package name */
        public static int f25991f = 5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public abstract class f implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        String f25993b;

        /* renamed from: a  reason: collision with root package name */
        boolean f25992a = true;

        /* renamed from: c  reason: collision with root package name */
        protected p.c f25994c = new a();

        /* loaded from: classes4.dex */
        class a implements p.c {
            a() {
            }

            @Override // com.ironsource.mediationsdk.p.c
            public void a(String str) {
                f fVar = f.this;
                fVar.f25992a = false;
                fVar.f25993b = str;
            }
        }

        f() {
        }
    }

    private s() {
    }

    private static int a(d dVar) {
        int i10 = c.f25980a[dVar.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? e.f25986a : e.f25987b : e.f25990e : e.f25989d;
    }

    public static synchronized s c() {
        s sVar;
        synchronized (s.class) {
            if (A == null) {
                A = new s();
            }
            sVar = A;
        }
        return sVar;
    }

    static /* synthetic */ int f(s sVar) {
        int i10 = sVar.f25957g;
        sVar.f25957g = i10 + 1;
        return i10;
    }

    public int b() {
        return this.f25952b;
    }

    public synchronized boolean d() {
        return this.f25973w;
    }

    static /* synthetic */ int a(s sVar, int i10) {
        int i11 = sVar.f25956f * i10;
        sVar.f25956f = i11;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (nm.S().d().g()) {
            br.i().a(new zb(IronSourceConstants.EP_CONFIG_RECEIVED, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h() {
        return this.f25961k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        b(d.INIT_FAILED);
    }

    public synchronized void g() {
        int a10 = a(a());
        this.f25952b = a10;
        this.f25975y.c(a10);
    }

    public synchronized void b(d dVar) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("old status: " + a() + ", new status: " + dVar + ")");
        bs.f23761a.a(as.values()[dVar.ordinal()]);
    }

    public void b(no noVar) {
        if (noVar == null || this.f25968r.size() == 0) {
            return;
        }
        this.f25968r.remove(noVar);
    }

    public synchronized d a() {
        return d.values()[bs.f23761a.a().ordinal()];
    }

    public void a(Context context, ms msVar) {
        this.f25975y.h(msVar.f().h());
        this.f25975y.b(msVar.f().d());
        a4 b10 = msVar.c().b();
        this.f25975y.a(b10.a());
        this.f25975y.c(b10.b().b());
        this.f25975y.b(b10.j().b());
        this.f25975y.a(Boolean.valueOf(IronSourceUtils.getFirstSession(context)));
        k4 e10 = msVar.c().b().e();
        this.f25975y.b(e10.b());
        nm.M().x().a(e10.c());
    }

    public synchronized void a(Context context, String str, String str2, IronSource.AD_UNIT... ad_unitArr) {
        try {
            AtomicBoolean atomicBoolean = this.f25965o;
            if (atomicBoolean == null || !atomicBoolean.compareAndSet(true, false)) {
                IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                logger.log(ironSourceTag, this.f25955e + ": Multiple calls to init are not allowed", 2);
            } else {
                b(d.INIT_IN_PROGRESS);
                this.f25969s = str2;
                this.f25970t = str;
                if (IronSourceUtils.isNetworkConnected(context)) {
                    this.f25963m.post(this.f25976z);
                } else {
                    this.f25964n = true;
                    if (this.f25966p == null) {
                        this.f25966p = new NetworkStateReceiver(context, this);
                    }
                    context.registerReceiver(this.f25966p, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b());
                }
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public void a(SegmentListener segmentListener) {
        this.f25972v = segmentListener;
    }

    public void a(no noVar) {
        if (noVar == null) {
            return;
        }
        this.f25968r.add(noVar);
    }

    @Override // com.ironsource.eo
    public void a(boolean z10) {
        if (this.f25964n && z10) {
            CountDownTimer countDownTimer = this.f25967q;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f25964n = false;
            this.f25961k = true;
            br.i().a(new zb(IronSourceConstants.INIT_AFTER_REACHABILITY_CHANGE, IronSourceUtils.getMediationAdditionalData(false)));
            this.f25963m.post(this.f25976z);
        }
    }
}
