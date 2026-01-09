package com.google.firebase.firestore.local;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MemoryMutationQueue.java */
/* loaded from: classes2.dex */
public final class q implements u {

    /* renamed from: a  reason: collision with root package name */
    private final List<uc.g> f19025a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private com.google.firebase.database.collection.d<c> f19026b = new com.google.firebase.database.collection.d<>(Collections.emptyList(), c.f18869c);

    /* renamed from: c  reason: collision with root package name */
    private int f19027c = 1;

    /* renamed from: d  reason: collision with root package name */
    private com.google.protobuf.k f19028d = com.google.firebase.firestore.remote.z.f19293v;

    /* renamed from: e  reason: collision with root package name */
    private final r f19029e;

    /* renamed from: f  reason: collision with root package name */
    private final p f19030f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(r rVar, qc.j jVar) {
        this.f19029e = rVar;
        this.f19030f = rVar.c(jVar);
    }

    private int k(int i10) {
        if (this.f19025a.isEmpty()) {
            return 0;
        }
        return i10 - this.f19025a.get(0).c();
    }

    private int l(int i10, String str) {
        boolean z10;
        int k10 = k(i10);
        if (k10 >= 0 && k10 < this.f19025a.size()) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Batches must exist to be %s", str);
        return k10;
    }

    private List<uc.g> n(com.google.firebase.database.collection.d<Integer> dVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it2 = dVar.iterator();
        while (it2.hasNext()) {
            uc.g d10 = d(it2.next().intValue());
            if (d10 != null) {
                arrayList.add(d10);
            }
        }
        return arrayList;
    }

    @Override // com.google.firebase.firestore.local.u
    public void a() {
        if (this.f19025a.isEmpty()) {
            xc.b.d(this.f19026b.isEmpty(), "Document leak -- detected dangling mutation references when queue is empty.", new Object[0]);
        }
    }

    @Override // com.google.firebase.firestore.local.u
    public List<uc.g> b(Iterable<com.google.firebase.firestore.model.k> iterable) {
        com.google.firebase.database.collection.d<Integer> dVar = new com.google.firebase.database.collection.d<>(Collections.emptyList(), xc.w.f());
        for (com.google.firebase.firestore.model.k kVar : iterable) {
            Iterator<c> d10 = this.f19026b.d(new c(kVar, 0));
            while (d10.hasNext()) {
                c next = d10.next();
                if (!kVar.equals(next.d())) {
                    break;
                }
                dVar = dVar.c(Integer.valueOf(next.c()));
            }
        }
        return n(dVar);
    }

    @Override // com.google.firebase.firestore.local.u
    public uc.g c(int i10) {
        int k10 = k(i10 + 1);
        if (k10 < 0) {
            k10 = 0;
        }
        if (this.f19025a.size() > k10) {
            return this.f19025a.get(k10);
        }
        return null;
    }

    @Override // com.google.firebase.firestore.local.u
    public uc.g d(int i10) {
        boolean z10;
        int k10 = k(i10);
        if (k10 >= 0 && k10 < this.f19025a.size()) {
            uc.g gVar = this.f19025a.get(k10);
            if (gVar.c() == i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            xc.b.d(z10, "If found batch must match", new Object[0]);
            return gVar;
        }
        return null;
    }

    @Override // com.google.firebase.firestore.local.u
    public void e(uc.g gVar) {
        boolean z10;
        if (l(gVar.c(), "removed") == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Can only remove the first entry of the mutation queue", new Object[0]);
        this.f19025a.remove(0);
        com.google.firebase.database.collection.d<c> dVar = this.f19026b;
        for (uc.f fVar : gVar.e()) {
            com.google.firebase.firestore.model.k f10 = fVar.f();
            this.f19029e.f().k(f10);
            dVar = dVar.e(new c(f10, gVar.c()));
        }
        this.f19026b = dVar;
    }

    @Override // com.google.firebase.firestore.local.u
    public com.google.protobuf.k f() {
        return this.f19028d;
    }

    @Override // com.google.firebase.firestore.local.u
    public void g(com.google.protobuf.k kVar) {
        this.f19028d = (com.google.protobuf.k) xc.n.b(kVar);
    }

    @Override // com.google.firebase.firestore.local.u
    public void h(uc.g gVar, com.google.protobuf.k kVar) {
        boolean z10;
        boolean z11;
        int c10 = gVar.c();
        int l10 = l(c10, "acknowledged");
        if (l10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Can only acknowledge the first batch in the mutation queue", new Object[0]);
        uc.g gVar2 = this.f19025a.get(l10);
        if (c10 == gVar2.c()) {
            z11 = true;
        } else {
            z11 = false;
        }
        xc.b.d(z11, "Queue ordering failure: expected batch %d, got batch %d", Integer.valueOf(c10), Integer.valueOf(gVar2.c()));
        this.f19028d = (com.google.protobuf.k) xc.n.b(kVar);
    }

    @Override // com.google.firebase.firestore.local.u
    public List<uc.g> i() {
        return Collections.unmodifiableList(this.f19025a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j(com.google.firebase.firestore.model.k kVar) {
        Iterator<c> d10 = this.f19026b.d(new c(kVar, 0));
        if (!d10.hasNext()) {
            return false;
        }
        return d10.next().d().equals(kVar);
    }

    public boolean m() {
        return this.f19025a.isEmpty();
    }

    @Override // com.google.firebase.firestore.local.u
    public void start() {
        if (m()) {
            this.f19027c = 1;
        }
    }
}
