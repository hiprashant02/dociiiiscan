package com.google.firebase.firestore.local;

import com.google.firebase.firestore.core.Query;
import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.model.MutableDocument;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LocalDocumentsView.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final a0 f18900a;

    /* renamed from: b  reason: collision with root package name */
    private final u f18901b;

    /* renamed from: c  reason: collision with root package name */
    private final tc.b f18902c;

    /* renamed from: d  reason: collision with root package name */
    private final IndexManager f18903d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(a0 a0Var, u uVar, tc.b bVar, IndexManager indexManager) {
        this.f18900a = a0Var;
        this.f18901b = uVar;
        this.f18902c = bVar;
        this.f18903d = indexManager;
    }

    private Map<com.google.firebase.firestore.model.k, v> a(Map<com.google.firebase.firestore.model.k, MutableDocument> map, Map<com.google.firebase.firestore.model.k, uc.k> map2, Set<com.google.firebase.firestore.model.k> set) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        for (MutableDocument mutableDocument : map.values()) {
            uc.k kVar = map2.get(mutableDocument.getKey());
            if (set.contains(mutableDocument.getKey()) && (kVar == null || (kVar.d() instanceof uc.l))) {
                hashMap.put(mutableDocument.getKey(), mutableDocument);
            } else if (kVar != null) {
                hashMap2.put(mutableDocument.getKey(), kVar.d().d());
                kVar.d().a(mutableDocument, kVar.d().d(), com.google.firebase.m.g());
            }
        }
        hashMap2.putAll(l(hashMap));
        HashMap hashMap3 = new HashMap();
        for (Map.Entry<com.google.firebase.firestore.model.k, MutableDocument> entry : map.entrySet()) {
            hashMap3.put(entry.getKey(), new v(entry.getValue(), (uc.d) hashMap2.get(entry.getKey())));
        }
        return hashMap3;
    }

    private MutableDocument b(com.google.firebase.firestore.model.k kVar, uc.k kVar2) {
        if (kVar2 != null && !(kVar2.d() instanceof uc.l)) {
            return MutableDocument.r(kVar);
        }
        return this.f18900a.a(kVar);
    }

    private com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> e(Query query, FieldIndex.a aVar) {
        xc.b.d(query.l().h(), "Currently we only support collection group queries at the root.", new Object[0]);
        String d10 = query.d();
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> a10 = com.google.firebase.firestore.model.i.a();
        for (com.google.firebase.firestore.model.r rVar : this.f18903d.i(d10)) {
            Iterator<Map.Entry<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h>> it2 = f(query.a(rVar.b(d10)), aVar).iterator();
            while (it2.hasNext()) {
                Map.Entry<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> next = it2.next();
                a10 = a10.f(next.getKey(), next.getValue());
            }
        }
        return a10;
    }

    private com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> f(Query query, FieldIndex.a aVar) {
        Map<com.google.firebase.firestore.model.k, MutableDocument> e10 = this.f18900a.e(query.l(), aVar);
        Map<com.google.firebase.firestore.model.k, uc.k> a10 = this.f18902c.a(query.l(), aVar.g());
        for (Map.Entry<com.google.firebase.firestore.model.k, uc.k> entry : a10.entrySet()) {
            if (!e10.containsKey(entry.getKey())) {
                e10.put(entry.getKey(), MutableDocument.r(entry.getKey()));
            }
        }
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> a11 = com.google.firebase.firestore.model.i.a();
        for (Map.Entry<com.google.firebase.firestore.model.k, MutableDocument> entry2 : e10.entrySet()) {
            uc.k kVar = a10.get(entry2.getKey());
            if (kVar != null) {
                kVar.d().a(entry2.getValue(), uc.d.f53615b, com.google.firebase.m.g());
            }
            if (query.s(entry2.getValue())) {
                a11 = a11.f(entry2.getKey(), entry2.getValue());
            }
        }
        return a11;
    }

    private com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> g(com.google.firebase.firestore.model.r rVar) {
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> a10 = com.google.firebase.firestore.model.i.a();
        com.google.firebase.firestore.model.h c10 = c(com.google.firebase.firestore.model.k.f(rVar));
        if (c10.j()) {
            return a10.f(c10.getKey(), c10);
        }
        return a10;
    }

    private void k(Map<com.google.firebase.firestore.model.k, uc.k> map, Set<com.google.firebase.firestore.model.k> set) {
        TreeSet treeSet = new TreeSet();
        for (com.google.firebase.firestore.model.k kVar : set) {
            if (!map.containsKey(kVar)) {
                treeSet.add(kVar);
            }
        }
        map.putAll(this.f18902c.d(treeSet));
    }

    private Map<com.google.firebase.firestore.model.k, uc.d> l(Map<com.google.firebase.firestore.model.k, MutableDocument> map) {
        uc.d dVar;
        List<uc.g> b10 = this.f18901b.b(map.keySet());
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        for (uc.g gVar : b10) {
            for (com.google.firebase.firestore.model.k kVar : gVar.d()) {
                MutableDocument mutableDocument = map.get(kVar);
                if (mutableDocument != null) {
                    if (hashMap.containsKey(kVar)) {
                        dVar = (uc.d) hashMap.get(kVar);
                    } else {
                        dVar = uc.d.f53615b;
                    }
                    hashMap.put(kVar, gVar.a(mutableDocument, dVar));
                    int c10 = gVar.c();
                    if (!treeMap.containsKey(Integer.valueOf(c10))) {
                        treeMap.put(Integer.valueOf(c10), new HashSet());
                    }
                    ((Set) treeMap.get(Integer.valueOf(c10))).add(kVar);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : treeMap.descendingMap().entrySet()) {
            HashMap hashMap2 = new HashMap();
            for (com.google.firebase.firestore.model.k kVar2 : (Set) entry.getValue()) {
                if (!hashSet.contains(kVar2)) {
                    uc.f c11 = uc.f.c(map.get(kVar2), (uc.d) hashMap.get(kVar2));
                    if (c11 != null) {
                        hashMap2.put(kVar2, c11);
                    }
                    hashSet.add(kVar2);
                }
            }
            this.f18902c.c(((Integer) entry.getKey()).intValue(), hashMap2);
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.firebase.firestore.model.h c(com.google.firebase.firestore.model.k kVar) {
        uc.k e10 = this.f18902c.e(kVar);
        MutableDocument b10 = b(kVar, e10);
        if (e10 != null) {
            e10.d().a(b10, uc.d.f53615b, com.google.firebase.m.g());
        }
        return b10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> d(Iterable<com.google.firebase.firestore.model.k> iterable) {
        return i(this.f18900a.b(iterable), new HashSet());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> h(Query query, FieldIndex.a aVar) {
        com.google.firebase.firestore.model.r l10 = query.l();
        if (query.q()) {
            return g(l10);
        }
        if (query.p()) {
            return e(query, aVar);
        }
        return f(query, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> i(Map<com.google.firebase.firestore.model.k, MutableDocument> map, Set<com.google.firebase.firestore.model.k> set) {
        HashMap hashMap = new HashMap();
        k(hashMap, map.keySet());
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> a10 = com.google.firebase.firestore.model.i.a();
        for (Map.Entry<com.google.firebase.firestore.model.k, v> entry : a(map, hashMap, set).entrySet()) {
            a10 = a10.f(entry.getKey(), entry.getValue().a());
        }
        return a10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public tc.g j(String str, FieldIndex.a aVar, int i10) {
        Map<com.google.firebase.firestore.model.k, uc.k> emptyMap;
        Map<com.google.firebase.firestore.model.k, MutableDocument> d10 = this.f18900a.d(str, aVar, i10);
        if (i10 - d10.size() > 0) {
            emptyMap = this.f18902c.f(str, aVar.g(), i10 - d10.size());
        } else {
            emptyMap = Collections.emptyMap();
        }
        int i11 = -1;
        for (uc.k kVar : emptyMap.values()) {
            if (!d10.containsKey(kVar.b())) {
                d10.put(kVar.b(), b(kVar.b(), kVar));
            }
            i11 = Math.max(i11, kVar.c());
        }
        k(emptyMap, d10.keySet());
        return tc.g.a(i11, a(d10, emptyMap, Collections.emptySet()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(Set<com.google.firebase.firestore.model.k> set) {
        l(this.f18900a.b(set));
    }
}
