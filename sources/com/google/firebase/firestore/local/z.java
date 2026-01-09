package com.google.firebase.firestore.local;

import java.util.Collections;
import java.util.Iterator;
/* compiled from: ReferenceSet.java */
/* loaded from: classes2.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    private com.google.firebase.database.collection.d<c> f19074a = new com.google.firebase.database.collection.d<>(Collections.emptyList(), c.f18869c);

    /* renamed from: b  reason: collision with root package name */
    private com.google.firebase.database.collection.d<c> f19075b = new com.google.firebase.database.collection.d<>(Collections.emptyList(), c.f18870d);

    private void e(c cVar) {
        this.f19074a = this.f19074a.e(cVar);
        this.f19075b = this.f19075b.e(cVar);
    }

    public void a(com.google.firebase.firestore.model.k kVar, int i10) {
        c cVar = new c(kVar, i10);
        this.f19074a = this.f19074a.c(cVar);
        this.f19075b = this.f19075b.c(cVar);
    }

    public void b(com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar, int i10) {
        Iterator<com.google.firebase.firestore.model.k> it2 = dVar.iterator();
        while (it2.hasNext()) {
            a(it2.next(), i10);
        }
    }

    public boolean c(com.google.firebase.firestore.model.k kVar) {
        Iterator<c> d10 = this.f19074a.d(new c(kVar, 0));
        if (!d10.hasNext()) {
            return false;
        }
        return d10.next().d().equals(kVar);
    }

    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> d(int i10) {
        Iterator<c> d10 = this.f19075b.d(new c(com.google.firebase.firestore.model.k.c(), i10));
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> d11 = com.google.firebase.firestore.model.k.d();
        while (d10.hasNext()) {
            c next = d10.next();
            if (next.c() != i10) {
                break;
            }
            d11 = d11.c(next.d());
        }
        return d11;
    }

    public void f(com.google.firebase.firestore.model.k kVar, int i10) {
        e(new c(kVar, i10));
    }

    public void g(com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar, int i10) {
        Iterator<com.google.firebase.firestore.model.k> it2 = dVar.iterator();
        while (it2.hasNext()) {
            f(it2.next(), i10);
        }
    }

    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> h(int i10) {
        Iterator<c> d10 = this.f19075b.d(new c(com.google.firebase.firestore.model.k.c(), i10));
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> d11 = com.google.firebase.firestore.model.k.d();
        while (d10.hasNext()) {
            c next = d10.next();
            if (next.c() != i10) {
                break;
            }
            d11 = d11.c(next.d());
            e(next);
        }
        return d11;
    }
}
