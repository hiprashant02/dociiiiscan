package uc;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firestore.v1.Value;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
/* compiled from: PatchMutation.java */
/* loaded from: classes2.dex */
public final class l extends f {

    /* renamed from: d  reason: collision with root package name */
    private final com.google.firebase.firestore.model.q f53634d;

    /* renamed from: e  reason: collision with root package name */
    private final d f53635e;

    public l(com.google.firebase.firestore.model.k kVar, com.google.firebase.firestore.model.q qVar, d dVar, m mVar) {
        this(kVar, qVar, dVar, mVar, new ArrayList());
    }

    private List<com.google.firebase.firestore.model.p> n() {
        ArrayList arrayList = new ArrayList();
        for (e eVar : e()) {
            arrayList.add(eVar.a());
        }
        return arrayList;
    }

    private Map<com.google.firebase.firestore.model.p, Value> o() {
        HashMap hashMap = new HashMap();
        for (com.google.firebase.firestore.model.p pVar : this.f53635e.b()) {
            if (!pVar.h()) {
                hashMap.put(pVar, this.f53634d.h(pVar));
            }
        }
        return hashMap;
    }

    @Override // uc.f
    public d a(MutableDocument mutableDocument, d dVar, com.google.firebase.m mVar) {
        m(mutableDocument);
        if (!g().e(mutableDocument)) {
            return dVar;
        }
        Map<com.google.firebase.firestore.model.p, Value> k10 = k(mVar, mutableDocument);
        Map<com.google.firebase.firestore.model.p, Value> o10 = o();
        com.google.firebase.firestore.model.q data = mutableDocument.getData();
        data.k(o10);
        data.k(k10);
        mutableDocument.m(mutableDocument.i(), mutableDocument.getData()).v();
        if (dVar == null) {
            return null;
        }
        HashSet hashSet = new HashSet(dVar.b());
        hashSet.addAll(this.f53635e.b());
        hashSet.addAll(n());
        return d.a(hashSet);
    }

    @Override // uc.f
    public void b(MutableDocument mutableDocument, i iVar) {
        m(mutableDocument);
        if (!g().e(mutableDocument)) {
            mutableDocument.o(iVar.b());
            return;
        }
        Map<com.google.firebase.firestore.model.p, Value> l10 = l(mutableDocument, iVar.a());
        com.google.firebase.firestore.model.q data = mutableDocument.getData();
        data.k(o());
        data.k(l10);
        mutableDocument.m(iVar.b(), mutableDocument.getData()).u();
    }

    @Override // uc.f
    public d d() {
        return this.f53635e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        if (h(lVar) && this.f53634d.equals(lVar.f53634d) && e().equals(lVar.e())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (i() * 31) + this.f53634d.hashCode();
    }

    public com.google.firebase.firestore.model.q p() {
        return this.f53634d;
    }

    public String toString() {
        return "PatchMutation{" + j() + ", mask=" + this.f53635e + ", value=" + this.f53634d + "}";
    }

    public l(com.google.firebase.firestore.model.k kVar, com.google.firebase.firestore.model.q qVar, d dVar, m mVar, List<e> list) {
        super(kVar, mVar, list);
        this.f53634d = qVar;
        this.f53635e = dVar;
    }
}
