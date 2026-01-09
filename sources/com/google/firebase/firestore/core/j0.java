package com.google.firebase.firestore.core;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.core.LimboDocumentChange;
import com.google.firebase.firestore.core.ViewSnapshot;
import com.google.firebase.firestore.core.n0;
import com.google.firebase.firestore.local.QueryPurpose;
import com.google.firebase.firestore.local.h2;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.remote.v;
import com.google.firebase.firestore.util.Logger;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
/* compiled from: SyncEngine.java */
/* loaded from: classes2.dex */
public class j0 implements v.c {

    /* renamed from: o  reason: collision with root package name */
    private static final String f18729o = "j0";

    /* renamed from: a  reason: collision with root package name */
    private final com.google.firebase.firestore.local.i f18730a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.firebase.firestore.remote.v f18731b;

    /* renamed from: e  reason: collision with root package name */
    private final int f18734e;

    /* renamed from: m  reason: collision with root package name */
    private qc.j f18742m;

    /* renamed from: n  reason: collision with root package name */
    private c f18743n;

    /* renamed from: c  reason: collision with root package name */
    private final Map<Query, h0> f18732c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<Integer, List<Query>> f18733d = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private final LinkedHashSet<com.google.firebase.firestore.model.k> f18735f = new LinkedHashSet<>();

    /* renamed from: g  reason: collision with root package name */
    private final Map<com.google.firebase.firestore.model.k, Integer> f18736g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    private final Map<Integer, b> f18737h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    private final com.google.firebase.firestore.local.z f18738i = new com.google.firebase.firestore.local.z();

    /* renamed from: j  reason: collision with root package name */
    private final Map<qc.j, Map<Integer, TaskCompletionSource<Void>>> f18739j = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    private final l0 f18741l = l0.a();

    /* renamed from: k  reason: collision with root package name */
    private final Map<Integer, List<TaskCompletionSource<Void>>> f18740k = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SyncEngine.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18744a;

        static {
            int[] iArr = new int[LimboDocumentChange.Type.values().length];
            f18744a = iArr;
            try {
                iArr[LimboDocumentChange.Type.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18744a[LimboDocumentChange.Type.REMOVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SyncEngine.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final com.google.firebase.firestore.model.k f18745a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f18746b;

        b(com.google.firebase.firestore.model.k kVar) {
            this.f18745a = kVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SyncEngine.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a(OnlineState onlineState);

        void b(Query query, Status status);

        void c(List<ViewSnapshot> list);
    }

    public j0(com.google.firebase.firestore.local.i iVar, com.google.firebase.firestore.remote.v vVar, qc.j jVar, int i10) {
        this.f18730a = iVar;
        this.f18731b = vVar;
        this.f18734e = i10;
        this.f18742m = jVar;
    }

    private void g(String str) {
        boolean z10;
        if (this.f18743n != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Trying to call %s before setting callback", str);
    }

    private void h(com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> bVar, wc.l lVar) {
        wc.p pVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<Query, h0> entry : this.f18732c.entrySet()) {
            h0 value = entry.getValue();
            n0 c10 = value.c();
            n0.b g10 = c10.g(bVar);
            if (g10.b()) {
                g10 = c10.h(this.f18730a.p(value.a(), false).a(), g10);
            }
            if (lVar == null) {
                pVar = null;
            } else {
                pVar = lVar.d().get(Integer.valueOf(value.b()));
            }
            o0 c11 = value.c().c(g10, pVar);
            w(c11.a(), value.b());
            if (c11.b() != null) {
                arrayList.add(c11.b());
                arrayList2.add(tc.q.a(value.b(), c11.b()));
            }
        }
        this.f18743n.c(arrayList);
        this.f18730a.J(arrayList2);
    }

    private boolean i(Status status) {
        String str;
        Status.Code m10 = status.m();
        if (status.n() != null) {
            str = status.n();
        } else {
            str = "";
        }
        if ((m10 == Status.Code.FAILED_PRECONDITION && str.contains("requires an index")) || m10 == Status.Code.PERMISSION_DENIED) {
            return true;
        }
        return false;
    }

    private void j() {
        for (Map.Entry<Integer, List<TaskCompletionSource<Void>>> entry : this.f18740k.entrySet()) {
            for (TaskCompletionSource<Void> taskCompletionSource : entry.getValue()) {
                taskCompletionSource.setException(new FirebaseFirestoreException("'waitForPendingWrites' task is cancelled due to User change.", FirebaseFirestoreException.Code.CANCELLED));
            }
        }
        this.f18740k.clear();
    }

    private ViewSnapshot l(Query query, int i10) {
        wc.p pVar;
        tc.w p10 = this.f18730a.p(query, true);
        ViewSnapshot.SyncState syncState = ViewSnapshot.SyncState.NONE;
        if (this.f18733d.get(Integer.valueOf(i10)) != null) {
            boolean z10 = false;
            if (this.f18732c.get(this.f18733d.get(Integer.valueOf(i10)).get(0)).c().i() == ViewSnapshot.SyncState.SYNCED) {
                z10 = true;
            }
            pVar = wc.p.a(z10);
        } else {
            pVar = null;
        }
        n0 n0Var = new n0(query, p10.b());
        o0 c10 = n0Var.c(n0Var.g(p10.a()), pVar);
        w(c10.a(), i10);
        this.f18732c.put(query, new h0(query, i10, n0Var));
        if (!this.f18733d.containsKey(Integer.valueOf(i10))) {
            this.f18733d.put(Integer.valueOf(i10), new ArrayList(1));
        }
        this.f18733d.get(Integer.valueOf(i10)).add(query);
        return c10.b();
    }

    private void n(Status status, String str, Object... objArr) {
        if (i(status)) {
            Logger.d("Firestore", "%s: %s", String.format(str, objArr), status);
        }
    }

    private void o(int i10, Status status) {
        Integer valueOf;
        TaskCompletionSource<Void> taskCompletionSource;
        Map<Integer, TaskCompletionSource<Void>> map = this.f18739j.get(this.f18742m);
        if (map != null && (taskCompletionSource = map.get((valueOf = Integer.valueOf(i10)))) != null) {
            if (status != null) {
                taskCompletionSource.setException(xc.w.r(status));
            } else {
                taskCompletionSource.setResult(null);
            }
            map.remove(valueOf);
        }
    }

    private void p() {
        while (!this.f18735f.isEmpty() && this.f18736g.size() < this.f18734e) {
            Iterator<com.google.firebase.firestore.model.k> it2 = this.f18735f.iterator();
            com.google.firebase.firestore.model.k next = it2.next();
            it2.remove();
            int c10 = this.f18741l.c();
            this.f18737h.put(Integer.valueOf(c10), new b(next));
            this.f18736g.put(next, Integer.valueOf(c10));
            this.f18731b.D(new h2(Query.b(next.k()).y(), c10, -1L, QueryPurpose.LIMBO_RESOLUTION));
        }
    }

    private void q(int i10, Status status) {
        for (Query query : this.f18733d.get(Integer.valueOf(i10))) {
            this.f18732c.remove(query);
            if (!status.o()) {
                this.f18743n.b(query, status);
                n(status, "Listen for %s failed", query);
            }
        }
        this.f18733d.remove(Integer.valueOf(i10));
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> d10 = this.f18738i.d(i10);
        this.f18738i.h(i10);
        Iterator<com.google.firebase.firestore.model.k> it2 = d10.iterator();
        while (it2.hasNext()) {
            com.google.firebase.firestore.model.k next = it2.next();
            if (!this.f18738i.c(next)) {
                r(next);
            }
        }
    }

    private void r(com.google.firebase.firestore.model.k kVar) {
        this.f18735f.remove(kVar);
        Integer num = this.f18736g.get(kVar);
        if (num != null) {
            this.f18731b.O(num.intValue());
            this.f18736g.remove(kVar);
            this.f18737h.remove(num);
            p();
        }
    }

    private void s(int i10) {
        if (this.f18740k.containsKey(Integer.valueOf(i10))) {
            for (TaskCompletionSource<Void> taskCompletionSource : this.f18740k.get(Integer.valueOf(i10))) {
                taskCompletionSource.setResult(null);
            }
            this.f18740k.remove(Integer.valueOf(i10));
        }
    }

    private void v(LimboDocumentChange limboDocumentChange) {
        com.google.firebase.firestore.model.k a10 = limboDocumentChange.a();
        if (!this.f18736g.containsKey(a10) && !this.f18735f.contains(a10)) {
            Logger.a(f18729o, "New document in limbo: %s", a10);
            this.f18735f.add(a10);
            p();
        }
    }

    private void w(List<LimboDocumentChange> list, int i10) {
        for (LimboDocumentChange limboDocumentChange : list) {
            int i11 = a.f18744a[limboDocumentChange.b().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    Logger.a(f18729o, "Document no longer in limbo: %s", limboDocumentChange.a());
                    com.google.firebase.firestore.model.k a10 = limboDocumentChange.a();
                    this.f18738i.f(a10, i10);
                    if (!this.f18738i.c(a10)) {
                        r(a10);
                    }
                } else {
                    throw xc.b.a("Unknown limbo change type: %s", limboDocumentChange.b());
                }
            } else {
                this.f18738i.a(limboDocumentChange.a(), i10);
                v(limboDocumentChange);
            }
        }
    }

    @Override // com.google.firebase.firestore.remote.v.c
    public void a(OnlineState onlineState) {
        g("handleOnlineStateChange");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Query, h0> entry : this.f18732c.entrySet()) {
            o0 d10 = entry.getValue().c().d(onlineState);
            xc.b.d(d10.a().isEmpty(), "OnlineState should not affect limbo documents.", new Object[0]);
            if (d10.b() != null) {
                arrayList.add(d10.b());
            }
        }
        this.f18743n.c(arrayList);
        this.f18743n.a(onlineState);
    }

    @Override // com.google.firebase.firestore.remote.v.c
    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> b(int i10) {
        b bVar = this.f18737h.get(Integer.valueOf(i10));
        if (bVar != null && bVar.f18746b) {
            return com.google.firebase.firestore.model.k.d().c(bVar.f18745a);
        }
        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> d10 = com.google.firebase.firestore.model.k.d();
        if (this.f18733d.containsKey(Integer.valueOf(i10))) {
            for (Query query : this.f18733d.get(Integer.valueOf(i10))) {
                if (this.f18732c.containsKey(query)) {
                    d10 = d10.f(this.f18732c.get(query).c().j());
                }
            }
        }
        return d10;
    }

    @Override // com.google.firebase.firestore.remote.v.c
    public void c(int i10, Status status) {
        com.google.firebase.firestore.model.k kVar;
        g("handleRejectedListen");
        b bVar = this.f18737h.get(Integer.valueOf(i10));
        if (bVar != null) {
            kVar = bVar.f18745a;
        } else {
            kVar = null;
        }
        if (kVar != null) {
            this.f18736g.remove(kVar);
            this.f18737h.remove(Integer.valueOf(i10));
            p();
            com.google.firebase.firestore.model.t tVar = com.google.firebase.firestore.model.t.f19126b;
            d(new wc.l(tVar, Collections.emptyMap(), Collections.emptySet(), Collections.singletonMap(kVar, MutableDocument.s(kVar, tVar)), Collections.singleton(kVar)));
            return;
        }
        this.f18730a.N(i10);
        q(i10, status);
    }

    @Override // com.google.firebase.firestore.remote.v.c
    public void d(wc.l lVar) {
        boolean z10;
        g("handleRemoteEvent");
        for (Map.Entry<Integer, wc.p> entry : lVar.d().entrySet()) {
            wc.p value = entry.getValue();
            b bVar = this.f18737h.get(entry.getKey());
            if (bVar != null) {
                if (value.b().size() + value.c().size() + value.d().size() <= 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                xc.b.d(z10, "Limbo resolution for single document contains multiple changes.", new Object[0]);
                if (value.b().size() > 0) {
                    bVar.f18746b = true;
                } else if (value.c().size() > 0) {
                    xc.b.d(bVar.f18746b, "Received change for limbo target document without add.", new Object[0]);
                } else if (value.d().size() > 0) {
                    xc.b.d(bVar.f18746b, "Received remove for limbo target document without add.", new Object[0]);
                    bVar.f18746b = false;
                }
            }
        }
        h(this.f18730a.m(lVar), lVar);
    }

    @Override // com.google.firebase.firestore.remote.v.c
    public void e(int i10, Status status) {
        g("handleRejectedWrite");
        com.google.firebase.database.collection.b<com.google.firebase.firestore.model.k, com.google.firebase.firestore.model.h> M = this.f18730a.M(i10);
        if (!M.isEmpty()) {
            n(status, "Write failed at %s", M.e().k());
        }
        o(i10, status);
        s(i10);
        h(M, null);
    }

    @Override // com.google.firebase.firestore.remote.v.c
    public void f(uc.h hVar) {
        g("handleSuccessfulWrite");
        o(hVar.b().c(), null);
        s(hVar.b().c());
        h(this.f18730a.k(hVar), null);
    }

    public void k(qc.j jVar) {
        boolean z10 = !this.f18742m.equals(jVar);
        this.f18742m = jVar;
        if (z10) {
            j();
            h(this.f18730a.x(jVar), null);
        }
        this.f18731b.s();
    }

    public int m(Query query) {
        g("listen");
        xc.b.d(!this.f18732c.containsKey(query), "We already listen to query: %s", query);
        h2 l10 = this.f18730a.l(query.y());
        this.f18731b.D(l10);
        this.f18743n.c(Collections.singletonList(l(query, l10.g())));
        return l10.g();
    }

    public void t(c cVar) {
        this.f18743n = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(Query query) {
        boolean z10;
        g("stopListening");
        h0 h0Var = this.f18732c.get(query);
        if (h0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Trying to stop listening to a query not found", new Object[0]);
        this.f18732c.remove(query);
        int b10 = h0Var.b();
        List<Query> list = this.f18733d.get(Integer.valueOf(b10));
        list.remove(query);
        if (list.isEmpty()) {
            this.f18730a.N(b10);
            this.f18731b.O(b10);
            q(b10, Status.f45239f);
        }
    }
}
