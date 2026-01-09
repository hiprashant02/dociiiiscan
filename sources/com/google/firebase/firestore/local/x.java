package com.google.firebase.firestore.local;

import com.google.firebase.firestore.core.Query;
import com.google.firebase.firestore.local.IndexManager;
import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.util.Logger;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: QueryEngine.java */
/* loaded from: classes2.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    private f f19067a;

    /* renamed from: b  reason: collision with root package name */
    private IndexManager f19068b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f19069c;

    private com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> a(Iterable<com.google.firebase.firestore.model.h> iterable, Query query, FieldIndex.a aVar) {
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> h10 = this.f19067a.h(query, aVar);
        for (com.google.firebase.firestore.model.h hVar : iterable) {
            h10 = h10.f(hVar.getKey(), hVar);
        }
        return h10;
    }

    private com.google.firebase.database.collection.d<com.google.firebase.firestore.model.h> b(Query query, com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> bVar) {
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.h> dVar = new com.google.firebase.database.collection.d<>(Collections.emptyList(), query.c());
        Iterator<Map.Entry<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h>> it2 = bVar.iterator();
        while (it2.hasNext()) {
            com.google.firebase.firestore.model.h value = it2.next().getValue();
            if (query.s(value)) {
                dVar = dVar.c(value);
            }
        }
        return dVar;
    }

    private com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> c(Query query) {
        if (Logger.c()) {
            Logger.a("QueryEngine", "Using full collection scan to execute query: %s", query.toString());
        }
        return this.f19067a.h(query, FieldIndex.a.f19090a);
    }

    private boolean f(Query query, int i10, com.google.firebase.database.collection.d<com.google.firebase.firestore.model.h> dVar, com.google.firebase.firestore.model.t tVar) {
        com.google.firebase.firestore.model.h b10;
        if (!query.n()) {
            return false;
        }
        if (i10 != dVar.size()) {
            return true;
        }
        if (query.j() == Query.LimitType.LIMIT_TO_FIRST) {
            b10 = dVar.a();
        } else {
            b10 = dVar.b();
        }
        if (b10 == null) {
            return false;
        }
        if (!b10.e() && b10.i().compareTo(tVar) <= 0) {
            return false;
        }
        return true;
    }

    private com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> g(Query query) {
        boolean z10;
        if (query.t()) {
            return null;
        }
        com.google.firebase.firestore.core.k0 y10 = query.y();
        IndexManager.IndexType e10 = this.f19068b.e(y10);
        if (e10.equals(IndexManager.IndexType.NONE)) {
            return null;
        }
        if (query.n() && e10.equals(IndexManager.IndexType.PARTIAL)) {
            return g(query.r(-1L));
        }
        List<com.google.firebase.firestore.model.k> g10 = this.f19068b.g(y10);
        if (g10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "index manager must return results for partial and full indexes.", new Object[0]);
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> d10 = this.f19067a.d(g10);
        FieldIndex.a c10 = this.f19068b.c(y10);
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.h> b10 = b(query, d10);
        if (f(query, g10.size(), b10, c10.h())) {
            return g(query.r(-1L));
        }
        return a(b10, query, c10);
    }

    private com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> h(Query query, com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar, com.google.firebase.firestore.model.t tVar) {
        if (query.t() || tVar.equals(com.google.firebase.firestore.model.t.f19126b)) {
            return null;
        }
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.h> b10 = b(query, this.f19067a.d(dVar));
        if (f(query, dVar.size(), b10, tVar)) {
            return null;
        }
        if (Logger.c()) {
            Logger.a("QueryEngine", "Re-using previous result from %s to execute query: %s", tVar.toString(), query.toString());
        }
        return a(b10, query, FieldIndex.a.d(tVar, -1));
    }

    public com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> d(Query query, com.google.firebase.firestore.model.t tVar, com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar) {
        xc.b.d(this.f19069c, "initialize() not called", new Object[0]);
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> g10 = g(query);
        if (g10 != null) {
            return g10;
        }
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> h10 = h(query, dVar, tVar);
        if (h10 != null) {
            return h10;
        }
        return c(query);
    }

    public void e(f fVar, IndexManager indexManager) {
        this.f19067a = fVar;
        this.f19068b = indexManager;
        this.f19069c = true;
    }
}
