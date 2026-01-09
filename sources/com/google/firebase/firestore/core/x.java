package com.google.firebase.firestore.core;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.core.j;
import com.google.firebase.firestore.core.n;
import com.google.firebase.firestore.local.e;
import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firebase.firestore.util.Logger;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: FirestoreClient.java */
/* loaded from: classes2.dex */
public final class x {

    /* renamed from: a */
    private final l f18804a;

    /* renamed from: b */
    private final qc.a<qc.j> f18805b;

    /* renamed from: c */
    private final qc.a<String> f18806c;

    /* renamed from: d */
    private final AsyncQueue f18807d;

    /* renamed from: e */
    private final rc.a f18808e;

    /* renamed from: f */
    private final wc.k f18809f;

    /* renamed from: g */
    private com.google.firebase.firestore.local.w f18810g;

    /* renamed from: h */
    private com.google.firebase.firestore.local.i f18811h;

    /* renamed from: i */
    private com.google.firebase.firestore.remote.v f18812i;

    /* renamed from: j */
    private j0 f18813j;

    /* renamed from: k */
    private n f18814k;

    /* renamed from: l */
    private tc.i0 f18815l;

    /* renamed from: m */
    private tc.i0 f18816m;

    public x(Context context, l lVar, com.google.firebase.firestore.h hVar, qc.a<qc.j> aVar, qc.a<String> aVar2, AsyncQueue asyncQueue, wc.k kVar) {
        this.f18804a = lVar;
        this.f18805b = aVar;
        this.f18806c = aVar2;
        this.f18807d = asyncQueue;
        this.f18809f = kVar;
        this.f18808e = new rc.a(new com.google.firebase.firestore.remote.t(lVar.a()));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        asyncQueue.i(new p(this, taskCompletionSource, context, hVar));
        aVar.c(new q(this, atomicBoolean, taskCompletionSource, asyncQueue));
        aVar2.c(new r());
    }

    private void j(Context context, qc.j jVar, com.google.firebase.firestore.h hVar) {
        j e0Var;
        Logger.a("FirestoreClient", "Initializing. user=%s", jVar.a());
        j.a aVar = new j.a(context, this.f18807d, this.f18804a, new com.google.firebase.firestore.remote.k(this.f18804a, this.f18807d, this.f18805b, this.f18806c, context, this.f18809f), jVar, 100, hVar);
        if (hVar.c()) {
            e0Var = new i0();
        } else {
            e0Var = new e0();
        }
        e0Var.q(aVar);
        this.f18810g = e0Var.n();
        this.f18816m = e0Var.k();
        this.f18811h = e0Var.m();
        this.f18812i = e0Var.o();
        this.f18813j = e0Var.p();
        this.f18814k = e0Var.j();
        com.google.firebase.firestore.local.e l10 = e0Var.l();
        tc.i0 i0Var = this.f18816m;
        if (i0Var != null) {
            i0Var.start();
        }
        if (l10 != null) {
            e.a f10 = l10.f();
            this.f18815l = f10;
            f10.start();
        }
    }

    public static /* synthetic */ com.google.firebase.firestore.model.h l(Task task) {
        com.google.firebase.firestore.model.h hVar = (com.google.firebase.firestore.model.h) task.getResult();
        if (hVar.j()) {
            return hVar;
        }
        if (hVar.g()) {
            return null;
        }
        throw new FirebaseFirestoreException("Failed to get document from cache. (However, this document may exist on the server. Run again without setting source to CACHE to attempt to retrieve the document from the server.)", FirebaseFirestoreException.Code.UNAVAILABLE);
    }

    public /* synthetic */ com.google.firebase.firestore.model.h m(com.google.firebase.firestore.model.k kVar) {
        return this.f18811h.L(kVar);
    }

    public /* synthetic */ void n(g0 g0Var) {
        this.f18814k.d(g0Var);
    }

    public /* synthetic */ void o(TaskCompletionSource taskCompletionSource, Context context, com.google.firebase.firestore.h hVar) {
        try {
            j(context, (qc.j) Tasks.await(taskCompletionSource.getTask()), hVar);
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException(e10);
        }
    }

    public /* synthetic */ void p(qc.j jVar) {
        boolean z10;
        if (this.f18813j != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "SyncEngine not yet initialized", new Object[0]);
        Logger.a("FirestoreClient", "Credential changed. Current user: %s", jVar.a());
        this.f18813j.k(jVar);
    }

    public /* synthetic */ void q(AtomicBoolean atomicBoolean, TaskCompletionSource taskCompletionSource, AsyncQueue asyncQueue, qc.j jVar) {
        if (atomicBoolean.compareAndSet(false, true)) {
            xc.b.d(!taskCompletionSource.getTask().isComplete(), "Already fulfilled first user task", new Object[0]);
            taskCompletionSource.setResult(jVar);
            return;
        }
        asyncQueue.i(new s(this, jVar));
    }

    public /* synthetic */ void s(g0 g0Var) {
        this.f18814k.f(g0Var);
    }

    private void v() {
        if (!k()) {
            return;
        }
        throw new IllegalStateException("The client has already been terminated");
    }

    public Task<com.google.firebase.firestore.model.h> i(com.google.firebase.firestore.model.k kVar) {
        v();
        return this.f18807d.g(new t(this, kVar)).continueWith(new u());
    }

    public boolean k() {
        return this.f18807d.k();
    }

    public g0 t(Query query, n.a aVar, com.google.firebase.firestore.g<ViewSnapshot> gVar) {
        v();
        g0 g0Var = new g0(query, aVar, gVar);
        this.f18807d.i(new v(this, g0Var));
        return g0Var;
    }

    public void u(g0 g0Var) {
        if (k()) {
            return;
        }
        this.f18807d.i(new w(this, g0Var));
    }

    public static /* synthetic */ void r(String str) {
    }
}
