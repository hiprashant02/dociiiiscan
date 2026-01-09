package com.google.firebase.firestore.core;

import android.content.Context;
import com.google.firebase.firestore.remote.ConnectivityMonitor;
import com.google.firebase.firestore.util.AsyncQueue;
/* compiled from: ComponentProvider.java */
/* loaded from: classes2.dex */
public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    private com.google.firebase.firestore.local.w f18714a;

    /* renamed from: b  reason: collision with root package name */
    private com.google.firebase.firestore.local.i f18715b;

    /* renamed from: c  reason: collision with root package name */
    private j0 f18716c;

    /* renamed from: d  reason: collision with root package name */
    private com.google.firebase.firestore.remote.v f18717d;

    /* renamed from: e  reason: collision with root package name */
    private n f18718e;

    /* renamed from: f  reason: collision with root package name */
    private ConnectivityMonitor f18719f;

    /* renamed from: g  reason: collision with root package name */
    private com.google.firebase.firestore.local.e f18720g;

    /* renamed from: h  reason: collision with root package name */
    private tc.i0 f18721h;

    /* compiled from: ComponentProvider.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Context f18722a;

        /* renamed from: b  reason: collision with root package name */
        private final AsyncQueue f18723b;

        /* renamed from: c  reason: collision with root package name */
        private final l f18724c;

        /* renamed from: d  reason: collision with root package name */
        private final com.google.firebase.firestore.remote.k f18725d;

        /* renamed from: e  reason: collision with root package name */
        private final qc.j f18726e;

        /* renamed from: f  reason: collision with root package name */
        private final int f18727f;

        /* renamed from: g  reason: collision with root package name */
        private final com.google.firebase.firestore.h f18728g;

        public a(Context context, AsyncQueue asyncQueue, l lVar, com.google.firebase.firestore.remote.k kVar, qc.j jVar, int i10, com.google.firebase.firestore.h hVar) {
            this.f18722a = context;
            this.f18723b = asyncQueue;
            this.f18724c = lVar;
            this.f18725d = kVar;
            this.f18726e = jVar;
            this.f18727f = i10;
            this.f18728g = hVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public AsyncQueue a() {
            return this.f18723b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Context b() {
            return this.f18722a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public l c() {
            return this.f18724c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public com.google.firebase.firestore.remote.k d() {
            return this.f18725d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public qc.j e() {
            return this.f18726e;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int f() {
            return this.f18727f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public com.google.firebase.firestore.h g() {
            return this.f18728g;
        }
    }

    protected abstract ConnectivityMonitor a(a aVar);

    protected abstract n b(a aVar);

    protected abstract tc.i0 c(a aVar);

    protected abstract com.google.firebase.firestore.local.e d(a aVar);

    protected abstract com.google.firebase.firestore.local.i e(a aVar);

    protected abstract com.google.firebase.firestore.local.w f(a aVar);

    protected abstract com.google.firebase.firestore.remote.v g(a aVar);

    protected abstract j0 h(a aVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public ConnectivityMonitor i() {
        return (ConnectivityMonitor) xc.b.e(this.f18719f, "connectivityMonitor not initialized yet", new Object[0]);
    }

    public n j() {
        return (n) xc.b.e(this.f18718e, "eventManager not initialized yet", new Object[0]);
    }

    public tc.i0 k() {
        return this.f18721h;
    }

    public com.google.firebase.firestore.local.e l() {
        return this.f18720g;
    }

    public com.google.firebase.firestore.local.i m() {
        return (com.google.firebase.firestore.local.i) xc.b.e(this.f18715b, "localStore not initialized yet", new Object[0]);
    }

    public com.google.firebase.firestore.local.w n() {
        return (com.google.firebase.firestore.local.w) xc.b.e(this.f18714a, "persistence not initialized yet", new Object[0]);
    }

    public com.google.firebase.firestore.remote.v o() {
        return (com.google.firebase.firestore.remote.v) xc.b.e(this.f18717d, "remoteStore not initialized yet", new Object[0]);
    }

    public j0 p() {
        return (j0) xc.b.e(this.f18716c, "syncEngine not initialized yet", new Object[0]);
    }

    public void q(a aVar) {
        com.google.firebase.firestore.local.w f10 = f(aVar);
        this.f18714a = f10;
        f10.l();
        this.f18715b = e(aVar);
        this.f18719f = a(aVar);
        this.f18717d = g(aVar);
        this.f18716c = h(aVar);
        this.f18718e = b(aVar);
        this.f18715b.Q();
        this.f18717d.L();
        this.f18721h = c(aVar);
        this.f18720g = d(aVar);
    }
}
