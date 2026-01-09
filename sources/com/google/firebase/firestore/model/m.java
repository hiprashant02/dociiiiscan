package com.google.firebase.firestore.model;

import com.ironsource.b9;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
/* compiled from: DocumentSet.java */
/* loaded from: classes2.dex */
public final class m implements Iterable<h> {

    /* renamed from: a */
    private final com.google.firebase.database.collection.b<k, h> f19119a;

    /* renamed from: b */
    private final com.google.firebase.database.collection.d<h> f19120b;

    private m(com.google.firebase.database.collection.b<k, h> bVar, com.google.firebase.database.collection.d<h> dVar) {
        this.f19119a = bVar;
        this.f19120b = dVar;
    }

    public static m c(Comparator<h> comparator) {
        return new m(i.a(), new com.google.firebase.database.collection.d(Collections.emptyList(), new l(comparator)));
    }

    public static /* synthetic */ int g(Comparator comparator, h hVar, h hVar2) {
        int compare = comparator.compare(hVar, hVar2);
        if (compare == 0) {
            return h.f19113a.compare(hVar, hVar2);
        }
        return compare;
    }

    public m b(h hVar) {
        m h10 = h(hVar.getKey());
        return new m(h10.f19119a.f(hVar.getKey(), hVar), h10.f19120b.c(hVar));
    }

    public h d(k kVar) {
        return this.f19119a.b(kVar);
    }

    public h e() {
        return this.f19120b.b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (size() != mVar.size()) {
            return false;
        }
        Iterator<h> it2 = iterator();
        Iterator<h> it3 = mVar.iterator();
        while (it2.hasNext()) {
            if (!it2.next().equals(it3.next())) {
                return false;
            }
        }
        return true;
    }

    public h f() {
        return this.f19120b.a();
    }

    public m h(k kVar) {
        h b10 = this.f19119a.b(kVar);
        if (b10 == null) {
            return this;
        }
        return new m(this.f19119a.h(kVar), this.f19120b.e(b10));
    }

    public int hashCode() {
        Iterator<h> it2 = iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            h next = it2.next();
            i10 = (((i10 * 31) + next.getKey().hashCode()) * 31) + next.getData().hashCode();
        }
        return i10;
    }

    public boolean isEmpty() {
        return this.f19119a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<h> iterator() {
        return this.f19120b.iterator();
    }

    public int size() {
        return this.f19119a.size();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(b9.i.f23666d);
        Iterator<h> it2 = iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            h next = it2.next();
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(next);
        }
        sb2.append(b9.i.f23668e);
        return sb2.toString();
    }
}
