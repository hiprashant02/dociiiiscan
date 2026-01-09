package com.google.firebase.firestore.local;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MemoryTargetCache.java */
/* loaded from: classes2.dex */
public final class t implements g2 {

    /* renamed from: c  reason: collision with root package name */
    private int f19050c;

    /* renamed from: f  reason: collision with root package name */
    private final r f19053f;

    /* renamed from: a  reason: collision with root package name */
    private final Map<com.google.firebase.firestore.core.k0, h2> f19048a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final z f19049b = new z();

    /* renamed from: d  reason: collision with root package name */
    private com.google.firebase.firestore.model.t f19051d = com.google.firebase.firestore.model.t.f19126b;

    /* renamed from: e  reason: collision with root package name */
    private long f19052e = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(r rVar) {
        this.f19053f = rVar;
    }

    @Override // com.google.firebase.firestore.local.g2
    public void a(h2 h2Var) {
        d(h2Var);
    }

    @Override // com.google.firebase.firestore.local.g2
    public void b(com.google.firebase.firestore.model.t tVar) {
        this.f19051d = tVar;
    }

    @Override // com.google.firebase.firestore.local.g2
    public void c(com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar, int i10) {
        this.f19049b.g(dVar, i10);
        y f10 = this.f19053f.f();
        Iterator<com.google.firebase.firestore.model.k> it2 = dVar.iterator();
        while (it2.hasNext()) {
            f10.p(it2.next());
        }
    }

    @Override // com.google.firebase.firestore.local.g2
    public void d(h2 h2Var) {
        this.f19048a.put(h2Var.f(), h2Var);
        int g10 = h2Var.g();
        if (g10 > this.f19050c) {
            this.f19050c = g10;
        }
        if (h2Var.d() > this.f19052e) {
            this.f19052e = h2Var.d();
        }
    }

    @Override // com.google.firebase.firestore.local.g2
    public h2 e(com.google.firebase.firestore.core.k0 k0Var) {
        return this.f19048a.get(k0Var);
    }

    @Override // com.google.firebase.firestore.local.g2
    public int f() {
        return this.f19050c;
    }

    @Override // com.google.firebase.firestore.local.g2
    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> g(int i10) {
        return this.f19049b.d(i10);
    }

    @Override // com.google.firebase.firestore.local.g2
    public com.google.firebase.firestore.model.t h() {
        return this.f19051d;
    }

    @Override // com.google.firebase.firestore.local.g2
    public void i(com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar, int i10) {
        this.f19049b.b(dVar, i10);
        y f10 = this.f19053f.f();
        Iterator<com.google.firebase.firestore.model.k> it2 = dVar.iterator();
        while (it2.hasNext()) {
            f10.o(it2.next());
        }
    }

    public boolean j(com.google.firebase.firestore.model.k kVar) {
        return this.f19049b.c(kVar);
    }

    public void k(h2 h2Var) {
        this.f19048a.remove(h2Var.f());
        this.f19049b.h(h2Var.g());
    }
}
