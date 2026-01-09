package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.core.DocumentViewChange;
import com.google.firebase.firestore.core.k0;
import com.google.firebase.firestore.local.QueryPurpose;
import com.google.firebase.firestore.local.h2;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.remote.WatchChange;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: WatchChangeAggregator.java */
/* loaded from: classes2.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    private final b f19285a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, w> f19286b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private Map<com.google.firebase.firestore.model.k, MutableDocument> f19287c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private Map<com.google.firebase.firestore.model.k, Set<Integer>> f19288d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private Set<Integer> f19289e = new HashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WatchChangeAggregator.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19290a;

        static {
            int[] iArr = new int[WatchChange.WatchTargetChangeType.values().length];
            f19290a = iArr;
            try {
                iArr[WatchChange.WatchTargetChangeType.NoChange.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19290a[WatchChange.WatchTargetChangeType.Added.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19290a[WatchChange.WatchTargetChangeType.Removed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19290a[WatchChange.WatchTargetChangeType.Current.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19290a[WatchChange.WatchTargetChangeType.Reset.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: WatchChangeAggregator.java */
    /* loaded from: classes2.dex */
    public interface b {
        h2 a(int i10);

        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> b(int i10);
    }

    public x(b bVar) {
        this.f19285a = bVar;
    }

    private void a(int i10, MutableDocument mutableDocument) {
        DocumentViewChange.Type type;
        if (!j(i10)) {
            return;
        }
        if (p(i10, mutableDocument.getKey())) {
            type = DocumentViewChange.Type.MODIFIED;
        } else {
            type = DocumentViewChange.Type.ADDED;
        }
        d(i10).a(mutableDocument.getKey(), type);
        this.f19287c.put(mutableDocument.getKey(), mutableDocument);
        c(mutableDocument.getKey()).add(Integer.valueOf(i10));
    }

    private Set<Integer> c(com.google.firebase.firestore.model.k kVar) {
        Set<Integer> set = this.f19288d.get(kVar);
        if (set == null) {
            HashSet hashSet = new HashSet();
            this.f19288d.put(kVar, hashSet);
            return hashSet;
        }
        return set;
    }

    private w d(int i10) {
        w wVar = this.f19286b.get(Integer.valueOf(i10));
        if (wVar == null) {
            w wVar2 = new w();
            this.f19286b.put(Integer.valueOf(i10), wVar2);
            return wVar2;
        }
        return wVar;
    }

    private int e(int i10) {
        wc.p j10 = d(i10).j();
        return (this.f19285a.b(i10).size() + j10.b().size()) - j10.d().size();
    }

    private Collection<Integer> f(WatchChange.d dVar) {
        List<Integer> d10 = dVar.d();
        if (!d10.isEmpty()) {
            return d10;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : this.f19286b.keySet()) {
            if (j(num.intValue())) {
                arrayList.add(num);
            }
        }
        return arrayList;
    }

    private boolean j(int i10) {
        if (k(i10) != null) {
            return true;
        }
        return false;
    }

    private h2 k(int i10) {
        w wVar = this.f19286b.get(Integer.valueOf(i10));
        if (wVar != null && wVar.e()) {
            return null;
        }
        return this.f19285a.a(i10);
    }

    private void m(int i10, com.google.firebase.firestore.model.k kVar, MutableDocument mutableDocument) {
        if (!j(i10)) {
            return;
        }
        w d10 = d(i10);
        if (p(i10, kVar)) {
            d10.a(kVar, DocumentViewChange.Type.REMOVED);
        } else {
            d10.i(kVar);
        }
        c(kVar).add(Integer.valueOf(i10));
        if (mutableDocument != null) {
            this.f19287c.put(kVar, mutableDocument);
        }
    }

    private void o(int i10) {
        boolean z10;
        if (this.f19286b.get(Integer.valueOf(i10)) != null && !this.f19286b.get(Integer.valueOf(i10)).e()) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Should only reset active targets", new Object[0]);
        this.f19286b.put(Integer.valueOf(i10), new w());
        Iterator<com.google.firebase.firestore.model.k> it2 = this.f19285a.b(i10).iterator();
        while (it2.hasNext()) {
            m(i10, it2.next(), null);
        }
    }

    private boolean p(int i10, com.google.firebase.firestore.model.k kVar) {
        return this.f19285a.b(i10).contains(kVar);
    }

    public wc.l b(com.google.firebase.firestore.model.t tVar) {
        boolean z10;
        HashMap hashMap = new HashMap();
        for (Map.Entry<Integer, w> entry : this.f19286b.entrySet()) {
            int intValue = entry.getKey().intValue();
            w value = entry.getValue();
            h2 k10 = k(intValue);
            if (k10 != null) {
                if (value.d() && k10.f().s()) {
                    com.google.firebase.firestore.model.k f10 = com.google.firebase.firestore.model.k.f(k10.f().n());
                    if (this.f19287c.get(f10) == null && !p(intValue, f10)) {
                        m(intValue, f10, MutableDocument.s(f10, tVar));
                    }
                }
                if (value.c()) {
                    hashMap.put(Integer.valueOf(intValue), value.j());
                    value.b();
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry<com.google.firebase.firestore.model.k, Set<Integer>> entry2 : this.f19288d.entrySet()) {
            com.google.firebase.firestore.model.k key = entry2.getKey();
            Iterator<Integer> it2 = entry2.getValue().iterator();
            while (true) {
                if (it2.hasNext()) {
                    h2 k11 = k(it2.next().intValue());
                    if (k11 != null && !k11.b().equals(QueryPurpose.LIMBO_RESOLUTION)) {
                        z10 = false;
                        break;
                    }
                } else {
                    z10 = true;
                    break;
                }
            }
            if (z10) {
                hashSet.add(key);
            }
        }
        for (MutableDocument mutableDocument : this.f19287c.values()) {
            mutableDocument.w(tVar);
        }
        wc.l lVar = new wc.l(tVar, Collections.unmodifiableMap(hashMap), Collections.unmodifiableSet(this.f19289e), Collections.unmodifiableMap(this.f19287c), Collections.unmodifiableSet(hashSet));
        this.f19287c = new HashMap();
        this.f19288d = new HashMap();
        this.f19289e = new HashSet();
        return lVar;
    }

    public void g(WatchChange.b bVar) {
        MutableDocument b10 = bVar.b();
        com.google.firebase.firestore.model.k a10 = bVar.a();
        for (Integer num : bVar.d()) {
            int intValue = num.intValue();
            if (b10 != null && b10.j()) {
                a(intValue, b10);
            } else {
                m(intValue, a10, b10);
            }
        }
        for (Integer num2 : bVar.c()) {
            m(num2.intValue(), a10, bVar.b());
        }
    }

    public void h(WatchChange.c cVar) {
        boolean z10;
        int b10 = cVar.b();
        int a10 = cVar.a().a();
        h2 k10 = k(b10);
        if (k10 != null) {
            k0 f10 = k10.f();
            if (f10.s()) {
                if (a10 == 0) {
                    com.google.firebase.firestore.model.k f11 = com.google.firebase.firestore.model.k.f(f10.n());
                    m(b10, f11, MutableDocument.s(f11, com.google.firebase.firestore.model.t.f19126b));
                    return;
                }
                if (a10 == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                xc.b.d(z10, "Single document existence filter with count: %d", Integer.valueOf(a10));
            } else if (e(b10) != a10) {
                o(b10);
                this.f19289e.add(Integer.valueOf(b10));
            }
        }
    }

    public void i(WatchChange.d dVar) {
        for (Integer num : f(dVar)) {
            int intValue = num.intValue();
            w d10 = d(intValue);
            int i10 = a.f19290a[dVar.b().ordinal()];
            boolean z10 = true;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 == 5) {
                                if (j(intValue)) {
                                    o(intValue);
                                    d10.k(dVar.c());
                                }
                            } else {
                                throw xc.b.a("Unknown target watch change state: %s", dVar.b());
                            }
                        } else if (j(intValue)) {
                            d10.f();
                            d10.k(dVar.c());
                        }
                    } else {
                        d10.h();
                        if (!d10.e()) {
                            n(intValue);
                        }
                        if (dVar.a() != null) {
                            z10 = false;
                        }
                        xc.b.d(z10, "WatchChangeAggregator does not handle errored targets", new Object[0]);
                    }
                } else {
                    d10.h();
                    if (!d10.e()) {
                        d10.b();
                    }
                    d10.k(dVar.c());
                }
            } else if (j(intValue)) {
                d10.k(dVar.c());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(int i10) {
        d(i10).g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(int i10) {
        this.f19286b.remove(Integer.valueOf(i10));
    }
}
