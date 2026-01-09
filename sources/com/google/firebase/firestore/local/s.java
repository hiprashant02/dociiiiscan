package com.google.firebase.firestore.local;

import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.model.MutableDocument;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MemoryRemoteDocumentCache.java */
/* loaded from: classes2.dex */
public final class s implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> f19044a = com.google.firebase.firestore.model.i.a();

    /* renamed from: b  reason: collision with root package name */
    private IndexManager f19045b;

    @Override // com.google.firebase.firestore.local.a0
    public MutableDocument a(com.google.firebase.firestore.model.k kVar) {
        com.google.firebase.firestore.model.h b10 = this.f19044a.b(kVar);
        if (b10 != null) {
            return b10.a();
        }
        return MutableDocument.r(kVar);
    }

    @Override // com.google.firebase.firestore.local.a0
    public Map<com.google.firebase.firestore.model.k, MutableDocument> b(Iterable<com.google.firebase.firestore.model.k> iterable) {
        HashMap hashMap = new HashMap();
        for (com.google.firebase.firestore.model.k kVar : iterable) {
            hashMap.put(kVar, a(kVar));
        }
        return hashMap;
    }

    @Override // com.google.firebase.firestore.local.a0
    public void c(IndexManager indexManager) {
        this.f19045b = indexManager;
    }

    @Override // com.google.firebase.firestore.local.a0
    public Map<com.google.firebase.firestore.model.k, MutableDocument> d(String str, FieldIndex.a aVar, int i10) {
        throw new UnsupportedOperationException("getAll(String, IndexOffset, int) is not supported.");
    }

    @Override // com.google.firebase.firestore.local.a0
    public Map<com.google.firebase.firestore.model.k, MutableDocument> e(com.google.firebase.firestore.model.r rVar, FieldIndex.a aVar) {
        HashMap hashMap = new HashMap();
        Iterator<Map.Entry<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h>> g10 = this.f19044a.g(com.google.firebase.firestore.model.k.f(rVar.b("")));
        while (g10.hasNext()) {
            Map.Entry<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> next = g10.next();
            com.google.firebase.firestore.model.h value = next.getValue();
            com.google.firebase.firestore.model.k key = next.getKey();
            if (!rVar.i(key.k())) {
                break;
            } else if (key.k().j() <= rVar.j() + 1 && FieldIndex.a.e(value).compareTo(aVar) > 0) {
                hashMap.put(value.getKey(), value.a());
            }
        }
        return hashMap;
    }

    @Override // com.google.firebase.firestore.local.a0
    public void f(MutableDocument mutableDocument, com.google.firebase.firestore.model.t tVar) {
        boolean z10;
        if (this.f19045b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "setIndexManager() not called", new Object[0]);
        xc.b.d(!tVar.equals(com.google.firebase.firestore.model.t.f19126b), "Cannot add document to the RemoteDocumentCache with a read time of zero", new Object[0]);
        this.f19044a = this.f19044a.f(mutableDocument.getKey(), mutableDocument.a().w(tVar));
        this.f19045b.f(mutableDocument.getKey().i());
    }

    @Override // com.google.firebase.firestore.local.a0
    public void removeAll(Collection<com.google.firebase.firestore.model.k> collection) {
        boolean z10;
        if (this.f19045b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "setIndexManager() not called", new Object[0]);
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> a10 = com.google.firebase.firestore.model.i.a();
        for (com.google.firebase.firestore.model.k kVar : collection) {
            this.f19044a = this.f19044a.h(kVar);
            a10 = a10.f(kVar, MutableDocument.s(kVar, com.google.firebase.firestore.model.t.f19126b));
        }
        this.f19045b.a(a10);
    }
}
