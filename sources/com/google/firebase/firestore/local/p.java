package com.google.firebase.firestore.local;

import com.google.firebase.firestore.local.IndexManager;
import com.google.firebase.firestore.model.FieldIndex;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
/* compiled from: MemoryIndexManager.java */
/* loaded from: classes2.dex */
class p implements IndexManager {

    /* renamed from: a  reason: collision with root package name */
    private final a f19016a = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MemoryIndexManager.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final HashMap<String, HashSet<com.google.firebase.firestore.model.r>> f19017a = new HashMap<>();

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean a(com.google.firebase.firestore.model.r rVar) {
            boolean z10 = true;
            if (rVar.j() % 2 != 1) {
                z10 = false;
            }
            xc.b.d(z10, "Expected a collection path.", new Object[0]);
            String f10 = rVar.f();
            com.google.firebase.firestore.model.r l10 = rVar.l();
            HashSet<com.google.firebase.firestore.model.r> hashSet = this.f19017a.get(f10);
            if (hashSet == null) {
                hashSet = new HashSet<>();
                this.f19017a.put(f10, hashSet);
            }
            return hashSet.add(l10);
        }

        List<com.google.firebase.firestore.model.r> b(String str) {
            HashSet<com.google.firebase.firestore.model.r> hashSet = this.f19017a.get(str);
            if (hashSet != null) {
                return new ArrayList(hashSet);
            }
            return Collections.emptyList();
        }
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public String b() {
        return null;
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public FieldIndex.a c(com.google.firebase.firestore.core.k0 k0Var) {
        return FieldIndex.a.f19090a;
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public FieldIndex.a d(String str) {
        return FieldIndex.a.f19090a;
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public IndexManager.IndexType e(com.google.firebase.firestore.core.k0 k0Var) {
        return IndexManager.IndexType.NONE;
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public void f(com.google.firebase.firestore.model.r rVar) {
        this.f19016a.a(rVar);
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public List<com.google.firebase.firestore.model.k> g(com.google.firebase.firestore.core.k0 k0Var) {
        return null;
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public List<com.google.firebase.firestore.model.r> i(String str) {
        return this.f19016a.b(str);
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public void start() {
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public void a(com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> bVar) {
    }

    @Override // com.google.firebase.firestore.local.IndexManager
    public void h(String str, FieldIndex.a aVar) {
    }
}
