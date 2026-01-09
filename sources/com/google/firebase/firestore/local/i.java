package com.google.firebase.firestore.local;

import android.util.SparseArray;
import com.google.firebase.firestore.core.Query;
import com.google.firebase.firestore.local.l;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.util.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
/* compiled from: LocalStore.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: n */
    private static final long f18939n = TimeUnit.MINUTES.toSeconds(5);

    /* renamed from: a */
    private final w f18940a;

    /* renamed from: b */
    private IndexManager f18941b;

    /* renamed from: c */
    private u f18942c;

    /* renamed from: d */
    private tc.b f18943d;

    /* renamed from: e */
    private final a0 f18944e;

    /* renamed from: f */
    private f f18945f;

    /* renamed from: g */
    private final x f18946g;

    /* renamed from: h */
    private final z f18947h;

    /* renamed from: i */
    private final g2 f18948i;

    /* renamed from: j */
    private final tc.a f18949j;

    /* renamed from: k */
    private final SparseArray<h2> f18950k;

    /* renamed from: l */
    private final Map<com.google.firebase.firestore.core.k0, Integer> f18951l;

    /* renamed from: m */
    private final com.google.firebase.firestore.core.l0 f18952m;

    /* compiled from: LocalStore.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a */
        h2 f18953a;

        /* renamed from: b */
        int f18954b;

        private b() {
        }
    }

    /* compiled from: LocalStore.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a */
        private final Map<com.google.firebase.firestore.model.k, MutableDocument> f18955a;

        /* renamed from: b */
        private final Set<com.google.firebase.firestore.model.k> f18956b;

        private c(Map<com.google.firebase.firestore.model.k, MutableDocument> map, Set<com.google.firebase.firestore.model.k> set) {
            this.f18955a = map;
            this.f18956b = set;
        }
    }

    public i(w wVar, x xVar, qc.j jVar) {
        xc.b.d(wVar.i(), "LocalStore was passed an unstarted persistence implementation", new Object[0]);
        this.f18940a = wVar;
        this.f18946g = xVar;
        g2 h10 = wVar.h();
        this.f18948i = h10;
        this.f18949j = wVar.a();
        this.f18952m = com.google.firebase.firestore.core.l0.b(h10.f());
        this.f18944e = wVar.g();
        z zVar = new z();
        this.f18947h = zVar;
        this.f18950k = new SparseArray<>();
        this.f18951l = new HashMap();
        wVar.f().n(zVar);
        y(jVar);
    }

    public /* synthetic */ void A(b bVar, com.google.firebase.firestore.core.k0 k0Var) {
        int c10 = this.f18952m.c();
        bVar.f18954b = c10;
        h2 h2Var = new h2(k0Var, c10, this.f18940a.f().c(), QueryPurpose.LISTEN);
        bVar.f18953a = h2Var;
        this.f18948i.d(h2Var);
    }

    public /* synthetic */ com.google.firebase.database.collection.b B(wc.l lVar, com.google.firebase.firestore.model.t tVar) {
        boolean z10;
        Map<Integer, wc.p> d10 = lVar.d();
        long c10 = this.f18940a.f().c();
        for (Map.Entry<Integer, wc.p> entry : d10.entrySet()) {
            int intValue = entry.getKey().intValue();
            wc.p value = entry.getValue();
            h2 h2Var = this.f18950k.get(intValue);
            if (h2Var != null) {
                this.f18948i.c(value.d(), intValue);
                this.f18948i.i(value.b(), intValue);
                h2 j10 = h2Var.j(c10);
                if (lVar.e().contains(Integer.valueOf(intValue))) {
                    com.google.protobuf.k kVar = com.google.protobuf.k.EMPTY;
                    com.google.firebase.firestore.model.t tVar2 = com.google.firebase.firestore.model.t.f19126b;
                    j10 = j10.i(kVar, tVar2).h(tVar2);
                } else if (!value.e().isEmpty()) {
                    j10 = j10.i(value.e(), lVar.c());
                }
                this.f18950k.put(intValue, j10);
                if (P(h2Var, j10, value)) {
                    this.f18948i.a(j10);
                }
            }
        }
        Map<com.google.firebase.firestore.model.k, MutableDocument> a10 = lVar.a();
        Set<com.google.firebase.firestore.model.k> b10 = lVar.b();
        for (com.google.firebase.firestore.model.k kVar2 : a10.keySet()) {
            if (b10.contains(kVar2)) {
                this.f18940a.f().g(kVar2);
            }
        }
        c K = K(a10);
        Map<com.google.firebase.firestore.model.k, MutableDocument> map = K.f18955a;
        com.google.firebase.firestore.model.t h10 = this.f18948i.h();
        if (!tVar.equals(com.google.firebase.firestore.model.t.f19126b)) {
            if (tVar.compareTo(h10) >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            xc.b.d(z10, "Watch stream reverted to previous snapshot?? (%s < %s)", tVar, h10);
            this.f18948i.b(tVar);
        }
        return this.f18945f.i(map, K.f18956b);
    }

    public /* synthetic */ l.c C(l lVar) {
        return lVar.f(this.f18950k);
    }

    public /* synthetic */ void D(List list) {
        boolean z10;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            tc.q qVar = (tc.q) it2.next();
            int d10 = qVar.d();
            this.f18947h.b(qVar.b(), d10);
            com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> c10 = qVar.c();
            Iterator<com.google.firebase.firestore.model.k> it3 = c10.iterator();
            while (it3.hasNext()) {
                this.f18940a.f().p(it3.next());
            }
            this.f18947h.g(c10, d10);
            if (!qVar.e()) {
                h2 h2Var = this.f18950k.get(d10);
                if (h2Var != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                xc.b.d(z10, "Can't set limbo-free snapshot version for unknown target: %s", Integer.valueOf(d10));
                this.f18950k.put(d10, h2Var.h(h2Var.e()));
            }
        }
    }

    public /* synthetic */ com.google.firebase.database.collection.b E(int i10) {
        boolean z10;
        uc.g d10 = this.f18942c.d(i10);
        if (d10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Attempt to reject nonexistent batch!", new Object[0]);
        this.f18942c.e(d10);
        this.f18942c.a();
        this.f18943d.b(i10);
        this.f18945f.m(d10.d());
        return this.f18945f.d(d10.d());
    }

    public /* synthetic */ void F(int i10) {
        boolean z10;
        h2 h2Var = this.f18950k.get(i10);
        if (h2Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Tried to release nonexistent target: %s", Integer.valueOf(i10));
        Iterator<com.google.firebase.firestore.model.k> it2 = this.f18947h.h(i10).iterator();
        while (it2.hasNext()) {
            this.f18940a.f().p(it2.next());
        }
        this.f18940a.f().l(h2Var);
        this.f18950k.remove(i10);
        this.f18951l.remove(h2Var.f());
    }

    public /* synthetic */ void G(com.google.protobuf.k kVar) {
        this.f18942c.g(kVar);
    }

    public /* synthetic */ void H() {
        this.f18941b.start();
    }

    public /* synthetic */ void I() {
        this.f18942c.start();
    }

    private c K(Map<com.google.firebase.firestore.model.k, MutableDocument> map) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Map<com.google.firebase.firestore.model.k, MutableDocument> b10 = this.f18944e.b(map.keySet());
        for (Map.Entry<com.google.firebase.firestore.model.k, MutableDocument> entry : map.entrySet()) {
            com.google.firebase.firestore.model.k key = entry.getKey();
            MutableDocument value = entry.getValue();
            MutableDocument mutableDocument = b10.get(key);
            if (value.j() != mutableDocument.j()) {
                hashSet.add(key);
            }
            if (value.g() && value.i().equals(com.google.firebase.firestore.model.t.f19126b)) {
                arrayList.add(value.getKey());
                hashMap.put(key, value);
            } else if (mutableDocument.p() && value.i().compareTo(mutableDocument.i()) <= 0 && (value.i().compareTo(mutableDocument.i()) != 0 || !mutableDocument.e())) {
                Logger.a("LocalStore", "Ignoring outdated watch update for %s.Current version: %s  Watch version: %s", key, mutableDocument.i(), value.i());
            } else {
                xc.b.d(!com.google.firebase.firestore.model.t.f19126b.equals(value.k()), "Cannot add a document when the remote version is zero", new Object[0]);
                this.f18944e.f(value, value.k());
                hashMap.put(key, value);
            }
        }
        this.f18944e.removeAll(arrayList);
        return new c(hashMap, hashSet);
    }

    private static boolean P(h2 h2Var, h2 h2Var2, wc.p pVar) {
        if (h2Var.c().isEmpty() || h2Var2.e().b().f() - h2Var.e().b().f() >= f18939n || pVar.b().size() + pVar.c().size() + pVar.d().size() > 0) {
            return true;
        }
        return false;
    }

    private void R() {
        this.f18940a.k("Start IndexManager", new tc.h(this));
    }

    private void S() {
        this.f18940a.k("Start MutationQueue", new tc.i(this));
    }

    private void n(uc.h hVar) {
        boolean z10;
        uc.g b10 = hVar.b();
        for (com.google.firebase.firestore.model.k kVar : b10.d()) {
            MutableDocument a10 = this.f18944e.a(kVar);
            com.google.firebase.firestore.model.t b11 = hVar.d().b(kVar);
            if (b11 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            xc.b.d(z10, "docVersions should contain every doc in the write.", new Object[0]);
            if (a10.i().compareTo(b11) < 0) {
                b10.b(a10, hVar);
                if (a10.p()) {
                    this.f18944e.f(a10, hVar.c());
                }
            }
        }
        this.f18942c.e(b10);
    }

    private Set<com.google.firebase.firestore.model.k> r(uc.h hVar) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < hVar.e().size(); i10++) {
            if (!hVar.e().get(i10).a().isEmpty()) {
                hashSet.add(hVar.b().e().get(i10).f());
            }
        }
        return hashSet;
    }

    private void y(qc.j jVar) {
        IndexManager c10 = this.f18940a.c(jVar);
        this.f18941b = c10;
        this.f18942c = this.f18940a.d(jVar, c10);
        tc.b b10 = this.f18940a.b(jVar);
        this.f18943d = b10;
        this.f18945f = new f(this.f18944e, this.f18942c, b10, this.f18941b);
        this.f18944e.c(this.f18941b);
        this.f18946g.e(this.f18945f, this.f18941b);
    }

    public /* synthetic */ com.google.firebase.database.collection.b z(uc.h hVar) {
        uc.g b10 = hVar.b();
        this.f18942c.h(b10, hVar.f());
        n(hVar);
        this.f18942c.a();
        this.f18943d.b(hVar.b().c());
        this.f18945f.m(r(hVar));
        return this.f18945f.d(b10.d());
    }

    public void J(List<tc.q> list) {
        this.f18940a.k("notifyLocalViewChanges", new tc.k(this, list));
    }

    public com.google.firebase.firestore.model.h L(com.google.firebase.firestore.model.k kVar) {
        return this.f18945f.c(kVar);
    }

    public com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> M(int i10) {
        return (com.google.firebase.database.collection.b) this.f18940a.j("Reject batch", new tc.j(this, i10));
    }

    public void N(int i10) {
        this.f18940a.k("Release target", new tc.n(this, i10));
    }

    public void O(com.google.protobuf.k kVar) {
        this.f18940a.k("Set stream token", new tc.m(this, kVar));
    }

    public void Q() {
        this.f18940a.e().run();
        R();
        S();
    }

    public com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> k(uc.h hVar) {
        return (com.google.firebase.database.collection.b) this.f18940a.j("Acknowledge batch", new tc.o(this, hVar));
    }

    public h2 l(com.google.firebase.firestore.core.k0 k0Var) {
        int i10;
        h2 e10 = this.f18948i.e(k0Var);
        if (e10 != null) {
            i10 = e10.g();
        } else {
            b bVar = new b();
            this.f18940a.k("Allocate target", new h(this, bVar, k0Var));
            i10 = bVar.f18954b;
            e10 = bVar.f18953a;
        }
        if (this.f18950k.get(i10) == null) {
            this.f18950k.put(i10, e10);
            this.f18951l.put(k0Var, Integer.valueOf(i10));
        }
        return e10;
    }

    public com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> m(wc.l lVar) {
        return (com.google.firebase.database.collection.b) this.f18940a.j("Apply remote event", new tc.p(this, lVar, lVar.c()));
    }

    public l.c o(l lVar) {
        return (l.c) this.f18940a.j("Collect garbage", new tc.l(this, lVar));
    }

    public tc.w p(Query query, boolean z10) {
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> dVar;
        com.google.firebase.firestore.model.t tVar;
        h2 w10 = w(query.y());
        com.google.firebase.firestore.model.t tVar2 = com.google.firebase.firestore.model.t.f19126b;
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> d10 = com.google.firebase.firestore.model.k.d();
        if (w10 != null) {
            tVar = w10.a();
            dVar = this.f18948i.g(w10.g());
        } else {
            dVar = d10;
            tVar = tVar2;
        }
        x xVar = this.f18946g;
        if (z10) {
            tVar2 = tVar;
        }
        return new tc.w(xVar.d(query, tVar2, dVar), dVar);
    }

    public IndexManager q() {
        return this.f18941b;
    }

    public com.google.firebase.firestore.model.t s() {
        return this.f18948i.h();
    }

    public com.google.protobuf.k t() {
        return this.f18942c.f();
    }

    public f u() {
        return this.f18945f;
    }

    public uc.g v(int i10) {
        return this.f18942c.c(i10);
    }

    h2 w(com.google.firebase.firestore.core.k0 k0Var) {
        Integer num = this.f18951l.get(k0Var);
        if (num != null) {
            return this.f18950k.get(num.intValue());
        }
        return this.f18948i.e(k0Var);
    }

    public com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> x(qc.j jVar) {
        List<uc.g> i10 = this.f18942c.i();
        y(jVar);
        R();
        S();
        List<uc.g> i11 = this.f18942c.i();
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> d10 = com.google.firebase.firestore.model.k.d();
        for (List<uc.g> list : Arrays.asList(i10, i11)) {
            for (uc.g gVar : list) {
                for (uc.f fVar : gVar.e()) {
                    d10 = d10.c(fVar.f());
                }
            }
        }
        return this.f18945f.d(d10);
    }
}
