package com.google.firebase.firestore.local;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MemoryEagerReferenceDelegate.java */
/* loaded from: classes2.dex */
public class o implements y {

    /* renamed from: a  reason: collision with root package name */
    private z f19010a;

    /* renamed from: b  reason: collision with root package name */
    private final r f19011b;

    /* renamed from: c  reason: collision with root package name */
    private Set<com.google.firebase.firestore.model.k> f19012c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(r rVar) {
        this.f19011b = rVar;
    }

    private boolean a(com.google.firebase.firestore.model.k kVar) {
        if (this.f19011b.h().j(kVar) || b(kVar)) {
            return true;
        }
        z zVar = this.f19010a;
        if (zVar != null && zVar.c(kVar)) {
            return true;
        }
        return false;
    }

    private boolean b(com.google.firebase.firestore.model.k kVar) {
        for (q qVar : this.f19011b.o()) {
            if (qVar.j(kVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.firestore.local.y
    public long c() {
        return -1L;
    }

    @Override // com.google.firebase.firestore.local.y
    public void g(com.google.firebase.firestore.model.k kVar) {
        if (a(kVar)) {
            this.f19012c.remove(kVar);
        } else {
            this.f19012c.add(kVar);
        }
    }

    @Override // com.google.firebase.firestore.local.y
    public void h() {
        s g10 = this.f19011b.g();
        ArrayList arrayList = new ArrayList();
        for (com.google.firebase.firestore.model.k kVar : this.f19012c) {
            if (!a(kVar)) {
                arrayList.add(kVar);
            }
        }
        g10.removeAll(arrayList);
        this.f19012c = null;
    }

    @Override // com.google.firebase.firestore.local.y
    public void j() {
        this.f19012c = new HashSet();
    }

    @Override // com.google.firebase.firestore.local.y
    public void k(com.google.firebase.firestore.model.k kVar) {
        this.f19012c.add(kVar);
    }

    @Override // com.google.firebase.firestore.local.y
    public void l(h2 h2Var) {
        t h10 = this.f19011b.h();
        Iterator<com.google.firebase.firestore.model.k> it2 = h10.g(h2Var.g()).iterator();
        while (it2.hasNext()) {
            this.f19012c.add(it2.next());
        }
        h10.k(h2Var);
    }

    @Override // com.google.firebase.firestore.local.y
    public void n(z zVar) {
        this.f19010a = zVar;
    }

    @Override // com.google.firebase.firestore.local.y
    public void o(com.google.firebase.firestore.model.k kVar) {
        this.f19012c.remove(kVar);
    }

    @Override // com.google.firebase.firestore.local.y
    public void p(com.google.firebase.firestore.model.k kVar) {
        this.f19012c.add(kVar);
    }
}
