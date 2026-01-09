package com.google.firebase.remoteconfig;

import android.app.Application;
import android.content.Context;
import androidx.camera.view.i;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.e;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import com.google.firebase.remoteconfig.internal.f;
import com.google.firebase.remoteconfig.internal.n;
import com.google.firebase.remoteconfig.internal.o;
import com.google.firebase.remoteconfig.internal.p;
import com.google.firebase.remoteconfig.internal.s;
import com.google.firebase.remoteconfig.internal.t;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import jd.j;
import jd.k;
/* compiled from: RemoteConfigComponent.java */
@KeepForSdk
/* loaded from: classes2.dex */
public class c {

    /* renamed from: j */
    private static final Clock f19688j = DefaultClock.getInstance();

    /* renamed from: k */
    private static final Random f19689k = new Random();

    /* renamed from: l */
    private static final Map<String, com.google.firebase.remoteconfig.a> f19690l = new HashMap();

    /* renamed from: a */
    private final Map<String, com.google.firebase.remoteconfig.a> f19691a;

    /* renamed from: b */
    private final Context f19692b;

    /* renamed from: c */
    private final ScheduledExecutorService f19693c;

    /* renamed from: d */
    private final e f19694d;

    /* renamed from: e */
    private final bd.e f19695e;

    /* renamed from: f */
    private final zb.b f19696f;

    /* renamed from: g */
    private final ad.b<bc.a> f19697g;

    /* renamed from: h */
    private final String f19698h;

    /* renamed from: i */
    private Map<String, String> f19699i;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RemoteConfigComponent.java */
    /* loaded from: classes2.dex */
    public static class a implements BackgroundDetector.BackgroundStateChangeListener {

        /* renamed from: a */
        private static final AtomicReference<a> f19700a = new AtomicReference<>();

        private a() {
        }

        public static void b(Context context) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference<a> atomicReference = f19700a;
            if (atomicReference.get() == null) {
                a aVar = new a();
                if (i.a(atomicReference, null, aVar)) {
                    BackgroundDetector.initialize(application);
                    BackgroundDetector.getInstance().addListener(aVar);
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public void onBackgroundStateChanged(boolean z10) {
            c.p(z10);
        }
    }

    public c(Context context, @cc.b ScheduledExecutorService scheduledExecutorService, e eVar, bd.e eVar2, zb.b bVar, ad.b<bc.a> bVar2) {
        this(context, scheduledExecutorService, eVar, eVar2, bVar, bVar2, true);
    }

    private f e(String str, String str2) {
        return f.h(this.f19693c, s.c(this.f19692b, String.format("%s_%s_%s_%s.json", "frc", this.f19698h, str, str2)));
    }

    private n i(f fVar, f fVar2) {
        return new n(this.f19693c, fVar, fVar2);
    }

    static o j(Context context, String str, String str2) {
        return new o(context.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", str, str2, "settings"), 0));
    }

    private static t k(e eVar, String str, ad.b<bc.a> bVar) {
        if (n(eVar) && str.equals("firebase")) {
            return new t(bVar);
        }
        return null;
    }

    private static boolean m(e eVar, String str) {
        if (str.equals("firebase") && n(eVar)) {
            return true;
        }
        return false;
    }

    private static boolean n(e eVar) {
        return eVar.m().equals("[DEFAULT]");
    }

    public static /* synthetic */ bc.a o() {
        return null;
    }

    public static synchronized void p(boolean z10) {
        synchronized (c.class) {
            for (com.google.firebase.remoteconfig.a aVar : f19690l.values()) {
                aVar.t(z10);
            }
        }
    }

    synchronized com.google.firebase.remoteconfig.a c(e eVar, String str, bd.e eVar2, zb.b bVar, Executor executor, f fVar, f fVar2, f fVar3, ConfigFetchHandler configFetchHandler, n nVar, o oVar) {
        zb.b bVar2;
        if (!this.f19691a.containsKey(str)) {
            Context context = this.f19692b;
            if (m(eVar, str)) {
                bVar2 = bVar;
            } else {
                bVar2 = null;
            }
            com.google.firebase.remoteconfig.a aVar = new com.google.firebase.remoteconfig.a(context, eVar, eVar2, bVar2, executor, fVar, fVar2, fVar3, configFetchHandler, nVar, oVar, l(eVar, eVar2, configFetchHandler, fVar2, this.f19692b, str, oVar));
            aVar.u();
            this.f19691a.put(str, aVar);
            f19690l.put(str, aVar);
        }
        return this.f19691a.get(str);
    }

    @KeepForSdk
    public synchronized com.google.firebase.remoteconfig.a d(String str) {
        f e10;
        f e11;
        f e12;
        o j10;
        n i10;
        e10 = e(str, "fetch");
        e11 = e(str, "activate");
        e12 = e(str, "defaults");
        j10 = j(this.f19692b, this.f19698h, str);
        i10 = i(e11, e12);
        t k10 = k(this.f19694d, str, this.f19697g);
        if (k10 != null) {
            i10.b(new j(k10));
        }
        return c(this.f19694d, str, this.f19695e, this.f19696f, this.f19693c, e10, e11, e12, g(str, e10, j10), i10, j10);
    }

    public com.google.firebase.remoteconfig.a f() {
        return d("firebase");
    }

    synchronized ConfigFetchHandler g(String str, f fVar, o oVar) {
        bd.e eVar;
        ad.b kVar;
        eVar = this.f19695e;
        if (n(this.f19694d)) {
            kVar = this.f19697g;
        } else {
            kVar = new k();
        }
        return new ConfigFetchHandler(eVar, kVar, this.f19693c, f19688j, f19689k, fVar, h(this.f19694d.n().b(), str, oVar), oVar, this.f19699i);
    }

    ConfigFetchHttpClient h(String str, String str2, o oVar) {
        return new ConfigFetchHttpClient(this.f19692b, this.f19694d.n().c(), str, str2, oVar.b(), oVar.b());
    }

    synchronized p l(e eVar, bd.e eVar2, ConfigFetchHandler configFetchHandler, f fVar, Context context, String str, o oVar) {
        return new p(eVar, eVar2, configFetchHandler, fVar, context, str, oVar, this.f19693c);
    }

    protected c(Context context, ScheduledExecutorService scheduledExecutorService, e eVar, bd.e eVar2, zb.b bVar, ad.b<bc.a> bVar2, boolean z10) {
        this.f19691a = new HashMap();
        this.f19699i = new HashMap();
        this.f19692b = context;
        this.f19693c = scheduledExecutorService;
        this.f19694d = eVar;
        this.f19695e = eVar2;
        this.f19696f = bVar;
        this.f19697g = bVar2;
        this.f19698h = eVar.n().c();
        a.b(context);
        if (z10) {
            Tasks.call(scheduledExecutorService, new b(this));
        }
    }
}
