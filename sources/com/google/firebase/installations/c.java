package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import hc.t;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: FirebaseInstallations.java */
/* loaded from: classes2.dex */
public class c implements bd.e {

    /* renamed from: m  reason: collision with root package name */
    private static final Object f19343m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private static final ThreadFactory f19344n = new a();

    /* renamed from: a  reason: collision with root package name */
    private final com.google.firebase.e f19345a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.firebase.installations.remote.c f19346b;

    /* renamed from: c  reason: collision with root package name */
    private final PersistedInstallation f19347c;

    /* renamed from: d  reason: collision with root package name */
    private final h f19348d;

    /* renamed from: e  reason: collision with root package name */
    private final t<dd.a> f19349e;

    /* renamed from: f  reason: collision with root package name */
    private final bd.g f19350f;

    /* renamed from: g  reason: collision with root package name */
    private final Object f19351g;

    /* renamed from: h  reason: collision with root package name */
    private final ExecutorService f19352h;

    /* renamed from: i  reason: collision with root package name */
    private final Executor f19353i;

    /* renamed from: j  reason: collision with root package name */
    private String f19354j;

    /* renamed from: k  reason: collision with root package name */
    private Set<cd.a> f19355k;

    /* renamed from: l  reason: collision with root package name */
    private final List<g> f19356l;

    /* compiled from: FirebaseInstallations.java */
    /* loaded from: classes2.dex */
    class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f19357a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f19357a.getAndIncrement())));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FirebaseInstallations.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19358a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f19359b;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            f19359b = iArr;
            try {
                iArr[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19359b[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19359b[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            f19358a = iArr2;
            try {
                iArr2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19358a[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(final com.google.firebase.e eVar, ad.b<yc.h> bVar, ExecutorService executorService, Executor executor) {
        this(executorService, executor, eVar, new com.google.firebase.installations.remote.c(eVar.k(), bVar), new PersistedInstallation(eVar), h.c(), new t(new ad.b() { // from class: bd.b
            @Override // ad.b
            public final Object get() {
                dd.a y10;
                y10 = com.google.firebase.installations.c.y(com.google.firebase.e.this);
                return y10;
            }
        }), new bd.g());
    }

    private String A(com.google.firebase.installations.local.b bVar) {
        if ((!this.f19345a.m().equals("CHIME_ANDROID_SDK") && !this.f19345a.u()) || !bVar.m()) {
            return this.f19350f.a();
        }
        String f10 = o().f();
        if (TextUtils.isEmpty(f10)) {
            return this.f19350f.a();
        }
        return f10;
    }

    private com.google.firebase.installations.local.b B(com.google.firebase.installations.local.b bVar) {
        String str;
        if (bVar.d() != null && bVar.d().length() == 11) {
            str = o().i();
        } else {
            str = null;
        }
        InstallationResponse d10 = this.f19346b.d(l(), bVar.d(), t(), m(), str);
        int i10 = b.f19358a[d10.e().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return bVar.q("BAD CONFIG");
            }
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        return bVar.s(d10.c(), d10.d(), this.f19348d.b(), d10.b().c(), d10.b().d());
    }

    private void C(Exception exc) {
        synchronized (this.f19351g) {
            Iterator<g> it2 = this.f19356l.iterator();
            while (it2.hasNext()) {
                if (it2.next().onException(exc)) {
                    it2.remove();
                }
            }
        }
    }

    private void D(com.google.firebase.installations.local.b bVar) {
        synchronized (this.f19351g) {
            Iterator<g> it2 = this.f19356l.iterator();
            while (it2.hasNext()) {
                if (it2.next().a(bVar)) {
                    it2.remove();
                }
            }
        }
    }

    private synchronized void E(String str) {
        this.f19354j = str;
    }

    private synchronized void F(com.google.firebase.installations.local.b bVar, com.google.firebase.installations.local.b bVar2) {
        if (this.f19355k.size() != 0 && !TextUtils.equals(bVar.d(), bVar2.d())) {
            for (cd.a aVar : this.f19355k) {
                aVar.a(bVar2.d());
            }
        }
    }

    private Task<f> f() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        h(new d(this.f19348d, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    private Task<String> g() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        h(new e(taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    private void h(g gVar) {
        synchronized (this.f19351g) {
            this.f19356l.add(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void v(boolean r3) {
        /*
            r2 = this;
            com.google.firebase.installations.local.b r0 = r2.r()
            boolean r1 = r0.i()     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L5f
            if (r1 != 0) goto L22
            boolean r1 = r0.l()     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L5f
            if (r1 == 0) goto L11
            goto L22
        L11:
            if (r3 != 0) goto L1d
            com.google.firebase.installations.h r3 = r2.f19348d     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L5f
            boolean r3 = r3.f(r0)     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L5f
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            return
        L1d:
            com.google.firebase.installations.local.b r3 = r2.k(r0)     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L5f
            goto L26
        L22:
            com.google.firebase.installations.local.b r3 = r2.B(r0)     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L5f
        L26:
            r2.u(r3)
            r2.F(r0, r3)
            boolean r0 = r3.k()
            if (r0 == 0) goto L39
            java.lang.String r0 = r3.d()
            r2.E(r0)
        L39:
            boolean r0 = r3.i()
            if (r0 == 0) goto L4a
            com.google.firebase.installations.FirebaseInstallationsException r3 = new com.google.firebase.installations.FirebaseInstallationsException
            com.google.firebase.installations.FirebaseInstallationsException$Status r0 = com.google.firebase.installations.FirebaseInstallationsException.Status.BAD_CONFIG
            r3.<init>(r0)
            r2.C(r3)
            goto L5e
        L4a:
            boolean r0 = r3.j()
            if (r0 == 0) goto L5b
            java.io.IOException r3 = new java.io.IOException
            java.lang.String r0 = "Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."
            r3.<init>(r0)
            r2.C(r3)
            goto L5e
        L5b:
            r2.D(r3)
        L5e:
            return
        L5f:
            r3 = move-exception
            r2.C(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.c.v(boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final void x(final boolean z10) {
        com.google.firebase.installations.local.b s10 = s();
        if (z10) {
            s10 = s10.p();
        }
        D(s10);
        this.f19353i.execute(new Runnable() { // from class: bd.c
            @Override // java.lang.Runnable
            public final void run() {
                com.google.firebase.installations.c.this.v(z10);
            }
        });
    }

    private com.google.firebase.installations.local.b k(com.google.firebase.installations.local.b bVar) {
        TokenResult e10 = this.f19346b.e(l(), bVar.d(), t(), bVar.f());
        int i10 = b.f19359b[e10.b().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    E(null);
                    return bVar.r();
                }
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            return bVar.q("BAD CONFIG");
        }
        return bVar.o(e10.c(), e10.d(), this.f19348d.b());
    }

    private synchronized String n() {
        return this.f19354j;
    }

    private dd.a o() {
        return this.f19349e.get();
    }

    public static c p() {
        return q(com.google.firebase.e.l());
    }

    public static c q(com.google.firebase.e eVar) {
        boolean z10;
        if (eVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10, "Null is not a valid value of FirebaseApp.");
        return (c) eVar.j(bd.e.class);
    }

    private com.google.firebase.installations.local.b r() {
        com.google.firebase.installations.local.b d10;
        synchronized (f19343m) {
            com.google.firebase.installations.b a10 = com.google.firebase.installations.b.a(this.f19345a.k(), "generatefid.lock");
            d10 = this.f19347c.d();
            if (a10 != null) {
                a10.b();
            }
        }
        return d10;
    }

    private com.google.firebase.installations.local.b s() {
        com.google.firebase.installations.local.b d10;
        synchronized (f19343m) {
            com.google.firebase.installations.b a10 = com.google.firebase.installations.b.a(this.f19345a.k(), "generatefid.lock");
            d10 = this.f19347c.d();
            if (d10.j()) {
                d10 = this.f19347c.b(d10.t(A(d10)));
            }
            if (a10 != null) {
                a10.b();
            }
        }
        return d10;
    }

    private void u(com.google.firebase.installations.local.b bVar) {
        synchronized (f19343m) {
            com.google.firebase.installations.b a10 = com.google.firebase.installations.b.a(this.f19345a.k(), "generatefid.lock");
            this.f19347c.b(bVar);
            if (a10 != null) {
                a10.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        x(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ dd.a y(com.google.firebase.e eVar) {
        return new dd.a(eVar);
    }

    private void z() {
        Preconditions.checkNotEmpty(m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(t(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(h.h(m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(h.g(l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    @Override // bd.e
    public Task<f> a(final boolean z10) {
        z();
        Task<f> f10 = f();
        this.f19352h.execute(new Runnable() { // from class: bd.d
            @Override // java.lang.Runnable
            public final void run() {
                com.google.firebase.installations.c.this.x(z10);
            }
        });
        return f10;
    }

    @Override // bd.e
    public Task<String> getId() {
        z();
        String n10 = n();
        if (n10 != null) {
            return Tasks.forResult(n10);
        }
        Task<String> g10 = g();
        this.f19352h.execute(new Runnable() { // from class: bd.a
            @Override // java.lang.Runnable
            public final void run() {
                com.google.firebase.installations.c.this.w();
            }
        });
        return g10;
    }

    String l() {
        return this.f19345a.n().b();
    }

    String m() {
        return this.f19345a.n().c();
    }

    String t() {
        return this.f19345a.n().e();
    }

    c(ExecutorService executorService, Executor executor, com.google.firebase.e eVar, com.google.firebase.installations.remote.c cVar, PersistedInstallation persistedInstallation, h hVar, t<dd.a> tVar, bd.g gVar) {
        this.f19351g = new Object();
        this.f19355k = new HashSet();
        this.f19356l = new ArrayList();
        this.f19345a = eVar;
        this.f19346b = cVar;
        this.f19347c = persistedInstallation;
        this.f19348d = hVar;
        this.f19349e = tVar;
        this.f19350f = gVar;
        this.f19352h = executorService;
        this.f19353i = executor;
    }
}
