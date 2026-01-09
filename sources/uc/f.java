package uc;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firestore.v1.Value;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
/* compiled from: Mutation.java */
/* loaded from: classes2.dex */
public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.firebase.firestore.model.k f53619a;

    /* renamed from: b  reason: collision with root package name */
    private final m f53620b;

    /* renamed from: c  reason: collision with root package name */
    private final List<e> f53621c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(com.google.firebase.firestore.model.k kVar, m mVar) {
        this(kVar, mVar, new ArrayList());
    }

    public static f c(MutableDocument mutableDocument, d dVar) {
        if (mutableDocument.c()) {
            if (dVar == null || !dVar.b().isEmpty()) {
                if (dVar == null) {
                    if (mutableDocument.g()) {
                        return new c(mutableDocument.getKey(), m.f53636c);
                    }
                    return new o(mutableDocument.getKey(), mutableDocument.getData(), m.f53636c);
                }
                com.google.firebase.firestore.model.q data = mutableDocument.getData();
                com.google.firebase.firestore.model.q qVar = new com.google.firebase.firestore.model.q();
                HashSet hashSet = new HashSet();
                for (com.google.firebase.firestore.model.p pVar : dVar.b()) {
                    if (!hashSet.contains(pVar)) {
                        if (data.h(pVar) == null && pVar.j() > 1) {
                            pVar = pVar.l();
                        }
                        qVar.j(pVar, data.h(pVar));
                        hashSet.add(pVar);
                    }
                }
                return new l(mutableDocument.getKey(), qVar, d.a(hashSet), m.f53636c);
            }
            return null;
        }
        return null;
    }

    public abstract d a(MutableDocument mutableDocument, d dVar, com.google.firebase.m mVar);

    public abstract void b(MutableDocument mutableDocument, i iVar);

    public abstract d d();

    public List<e> e() {
        return this.f53621c;
    }

    public com.google.firebase.firestore.model.k f() {
        return this.f53619a;
    }

    public m g() {
        return this.f53620b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(f fVar) {
        if (this.f53619a.equals(fVar.f53619a) && this.f53620b.equals(fVar.f53620b)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i() {
        return (f().hashCode() * 31) + this.f53620b.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String j() {
        return "key=" + this.f53619a + ", precondition=" + this.f53620b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<com.google.firebase.firestore.model.p, Value> k(com.google.firebase.m mVar, MutableDocument mutableDocument) {
        HashMap hashMap = new HashMap(this.f53621c.size());
        for (e eVar : this.f53621c) {
            hashMap.put(eVar.a(), eVar.b().a(mutableDocument.l(eVar.a()), mVar));
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<com.google.firebase.firestore.model.p, Value> l(MutableDocument mutableDocument, List<Value> list) {
        boolean z10;
        HashMap hashMap = new HashMap(this.f53621c.size());
        if (this.f53621c.size() == list.size()) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "server transform count (%d) should match field transform count (%d)", Integer.valueOf(list.size()), Integer.valueOf(this.f53621c.size()));
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = this.f53621c.get(i10);
            hashMap.put(eVar.a(), eVar.b().b(mutableDocument.l(eVar.a()), list.get(i10)));
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(MutableDocument mutableDocument) {
        xc.b.d(mutableDocument.getKey().equals(f()), "Can only apply a mutation to a document with the same key", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(com.google.firebase.firestore.model.k kVar, m mVar, List<e> list) {
        this.f53619a = kVar;
        this.f53620b = mVar;
        this.f53621c = list;
    }
}
