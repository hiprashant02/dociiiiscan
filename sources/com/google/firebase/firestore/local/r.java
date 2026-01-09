package com.google.firebase.firestore.local;

import java.util.HashMap;
import java.util.Map;
/* compiled from: MemoryPersistence.java */
/* loaded from: classes2.dex */
public final class r extends w {

    /* renamed from: i  reason: collision with root package name */
    private y f19039i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f19040j;

    /* renamed from: c  reason: collision with root package name */
    private final Map<qc.j, q> f19033c = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final p f19035e = new p();

    /* renamed from: f  reason: collision with root package name */
    private final t f19036f = new t(this);

    /* renamed from: g  reason: collision with root package name */
    private final n f19037g = new n();

    /* renamed from: h  reason: collision with root package name */
    private final s f19038h = new s();

    /* renamed from: d  reason: collision with root package name */
    private final Map<qc.j, tc.t> f19034d = new HashMap();

    private r() {
    }

    public static r m() {
        r rVar = new r();
        rVar.r(new o(rVar));
        return rVar;
    }

    private void r(y yVar) {
        this.f19039i = yVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    public tc.a a() {
        return this.f19037g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    public tc.b b(qc.j jVar) {
        tc.t tVar = this.f19034d.get(jVar);
        if (tVar == null) {
            tc.t tVar2 = new tc.t();
            this.f19034d.put(jVar, tVar2);
            return tVar2;
        }
        return tVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    public u d(qc.j jVar, IndexManager indexManager) {
        q qVar = this.f19033c.get(jVar);
        if (qVar == null) {
            q qVar2 = new q(this, jVar);
            this.f19033c.put(jVar, qVar2);
            return qVar2;
        }
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    public tc.v e() {
        return new tc.u();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    public y f() {
        return this.f19039i;
    }

    @Override // com.google.firebase.firestore.local.w
    public boolean i() {
        return this.f19040j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    public <T> T j(String str, xc.o<T> oVar) {
        this.f19039i.j();
        try {
            return oVar.get();
        } finally {
            this.f19039i.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    public void k(String str, Runnable runnable) {
        this.f19039i.j();
        try {
            runnable.run();
        } finally {
            this.f19039i.h();
        }
    }

    @Override // com.google.firebase.firestore.local.w
    public void l() {
        xc.b.d(!this.f19040j, "MemoryPersistence double-started!", new Object[0]);
        this.f19040j = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    /* renamed from: n */
    public p c(qc.j jVar) {
        return this.f19035e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Iterable<q> o() {
        return this.f19033c.values();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    /* renamed from: p */
    public s g() {
        return this.f19038h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    /* renamed from: q */
    public t h() {
        return this.f19036f;
    }
}
