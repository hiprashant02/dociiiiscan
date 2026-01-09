package tc;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
/* compiled from: MemoryDocumentOverlayCache.java */
/* loaded from: classes2.dex */
public class t implements b {

    /* renamed from: a  reason: collision with root package name */
    private final TreeMap<com.google.firebase.firestore.model.k, uc.k> f53037a = new TreeMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, Set<com.google.firebase.firestore.model.k>> f53038b = new HashMap();

    private void g(int i10, uc.f fVar) {
        uc.k kVar = this.f53037a.get(fVar.f());
        if (kVar != null) {
            this.f53038b.get(Integer.valueOf(kVar.c())).remove(fVar.f());
        }
        this.f53037a.put(fVar.f(), uc.k.a(i10, fVar));
        if (this.f53038b.get(Integer.valueOf(i10)) == null) {
            this.f53038b.put(Integer.valueOf(i10), new HashSet());
        }
        this.f53038b.get(Integer.valueOf(i10)).add(fVar.f());
    }

    @Override // tc.b
    public Map<com.google.firebase.firestore.model.k, uc.k> a(com.google.firebase.firestore.model.r rVar, int i10) {
        HashMap hashMap = new HashMap();
        int j10 = rVar.j() + 1;
        for (uc.k kVar : this.f53037a.tailMap(com.google.firebase.firestore.model.k.f(rVar.b(""))).values()) {
            com.google.firebase.firestore.model.k b10 = kVar.b();
            if (!rVar.i(b10.k())) {
                break;
            } else if (b10.k().j() == j10 && kVar.c() > i10) {
                hashMap.put(kVar.b(), kVar);
            }
        }
        return hashMap;
    }

    @Override // tc.b
    public void b(int i10) {
        if (this.f53038b.containsKey(Integer.valueOf(i10))) {
            this.f53038b.remove(Integer.valueOf(i10));
            for (com.google.firebase.firestore.model.k kVar : this.f53038b.get(Integer.valueOf(i10))) {
                this.f53037a.remove(kVar);
            }
        }
    }

    @Override // tc.b
    public void c(int i10, Map<com.google.firebase.firestore.model.k, uc.f> map) {
        for (Map.Entry<com.google.firebase.firestore.model.k, uc.f> entry : map.entrySet()) {
            g(i10, (uc.f) xc.n.d(entry.getValue(), "null value for key: %s", entry.getKey()));
        }
    }

    @Override // tc.b
    public Map<com.google.firebase.firestore.model.k, uc.k> d(SortedSet<com.google.firebase.firestore.model.k> sortedSet) {
        HashMap hashMap = new HashMap();
        for (com.google.firebase.firestore.model.k kVar : sortedSet) {
            uc.k kVar2 = this.f53037a.get(kVar);
            if (kVar2 != null) {
                hashMap.put(kVar, kVar2);
            }
        }
        return hashMap;
    }

    @Override // tc.b
    public uc.k e(com.google.firebase.firestore.model.k kVar) {
        return this.f53037a.get(kVar);
    }

    @Override // tc.b
    public Map<com.google.firebase.firestore.model.k, uc.k> f(String str, int i10, int i11) {
        TreeMap treeMap = new TreeMap();
        for (uc.k kVar : this.f53037a.values()) {
            if (kVar.b().h().equals(str) && kVar.c() > i10) {
                Map map = (Map) treeMap.get(Integer.valueOf(kVar.c()));
                if (map == null) {
                    map = new HashMap();
                    treeMap.put(Integer.valueOf(kVar.c()), map);
                }
                map.put(kVar.b(), kVar);
            }
        }
        HashMap hashMap = new HashMap();
        for (Map map2 : treeMap.values()) {
            hashMap.putAll(map2);
            if (hashMap.size() >= i11) {
                break;
            }
        }
        return hashMap;
    }
}
