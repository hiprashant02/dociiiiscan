package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.core.OnlineState;
import com.google.firebase.firestore.local.QueryPurpose;
import com.google.firebase.firestore.local.h2;
import com.google.firebase.firestore.remote.ConnectivityMonitor;
import com.google.firebase.firestore.remote.WatchChange;
import com.google.firebase.firestore.remote.x;
import com.google.firebase.firestore.remote.y;
import com.google.firebase.firestore.remote.z;
import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firebase.firestore.util.Logger;
import io.grpc.Status;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
/* compiled from: RemoteStore.java */
/* loaded from: classes2.dex */
public final class v implements x.b {

    /* renamed from: a */
    private final c f19266a;

    /* renamed from: b */
    private final com.google.firebase.firestore.local.i f19267b;

    /* renamed from: c */
    private final k f19268c;

    /* renamed from: d */
    private final ConnectivityMonitor f19269d;

    /* renamed from: f */
    private final s f19271f;

    /* renamed from: h */
    private final y f19273h;

    /* renamed from: i */
    private final z f19274i;

    /* renamed from: j */
    private x f19275j;

    /* renamed from: g */
    private boolean f19272g = false;

    /* renamed from: e */
    private final Map<Integer, h2> f19270e = new HashMap();

    /* renamed from: k */
    private final Deque<uc.g> f19276k = new ArrayDeque();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RemoteStore.java */
    /* loaded from: classes2.dex */
    public class a implements y.a {
        a() {
            v.this = r1;
        }

        @Override // wc.o
        public void a(Status status) {
            v.this.u(status);
        }

        @Override // wc.o
        public void b() {
            v.this.v();
        }

        @Override // com.google.firebase.firestore.remote.y.a
        public void d(com.google.firebase.firestore.model.t tVar, WatchChange watchChange) {
            v.this.t(tVar, watchChange);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RemoteStore.java */
    /* loaded from: classes2.dex */
    public class b implements z.a {
        b() {
            v.this = r1;
        }

        @Override // wc.o
        public void a(Status status) {
            v.this.y(status);
        }

        @Override // wc.o
        public void b() {
            v.this.f19274i.C();
        }

        @Override // com.google.firebase.firestore.remote.z.a
        public void c(com.google.firebase.firestore.model.t tVar, List<uc.i> list) {
            v.this.A(tVar, list);
        }

        @Override // com.google.firebase.firestore.remote.z.a
        public void e() {
            v.this.z();
        }
    }

    /* compiled from: RemoteStore.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a(OnlineState onlineState);

        com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> b(int i10);

        void c(int i10, Status status);

        void d(wc.l lVar);

        void e(int i10, Status status);

        void f(uc.h hVar);
    }

    public v(c cVar, com.google.firebase.firestore.local.i iVar, k kVar, AsyncQueue asyncQueue, ConnectivityMonitor connectivityMonitor) {
        this.f19266a = cVar;
        this.f19267b = iVar;
        this.f19268c = kVar;
        this.f19269d = connectivityMonitor;
        Objects.requireNonNull(cVar);
        this.f19271f = new s(asyncQueue, new u(cVar));
        this.f19273h = kVar.a(new a());
        this.f19274i = kVar.b(new b());
        connectivityMonitor.a(new wc.m(this, asyncQueue));
    }

    public void A(com.google.firebase.firestore.model.t tVar, List<uc.i> list) {
        this.f19266a.f(uc.h.a(this.f19276k.poll(), tVar, list, this.f19274i.y()));
        r();
    }

    public /* synthetic */ void B(ConnectivityMonitor.NetworkStatus networkStatus) {
        if (networkStatus.equals(ConnectivityMonitor.NetworkStatus.REACHABLE) && this.f19271f.c().equals(OnlineState.ONLINE)) {
            return;
        }
        if ((networkStatus.equals(ConnectivityMonitor.NetworkStatus.UNREACHABLE) && this.f19271f.c().equals(OnlineState.OFFLINE)) || !n()) {
            return;
        }
        Logger.a("RemoteStore", "Restarting streams for network reachability change.", new Object[0]);
        G();
    }

    public /* synthetic */ void C(AsyncQueue asyncQueue, ConnectivityMonitor.NetworkStatus networkStatus) {
        asyncQueue.i(new wc.n(this, networkStatus));
    }

    private void E(WatchChange.d dVar) {
        boolean z10;
        if (dVar.a() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Processing target error without a cause", new Object[0]);
        for (Integer num : dVar.d()) {
            if (this.f19270e.containsKey(num)) {
                this.f19270e.remove(num);
                this.f19275j.n(num.intValue());
                this.f19266a.c(num.intValue(), dVar.a());
            }
        }
    }

    private void F(com.google.firebase.firestore.model.t tVar) {
        xc.b.d(!tVar.equals(com.google.firebase.firestore.model.t.f19126b), "Can't raise event for unknown SnapshotVersion", new Object[0]);
        wc.l b10 = this.f19275j.b(tVar);
        for (Map.Entry<Integer, wc.p> entry : b10.d().entrySet()) {
            wc.p value = entry.getValue();
            if (!value.e().isEmpty()) {
                int intValue = entry.getKey().intValue();
                h2 h2Var = this.f19270e.get(Integer.valueOf(intValue));
                if (h2Var != null) {
                    this.f19270e.put(Integer.valueOf(intValue), h2Var.i(value.e(), tVar));
                }
            }
        }
        for (Integer num : b10.e()) {
            int intValue2 = num.intValue();
            h2 h2Var2 = this.f19270e.get(Integer.valueOf(intValue2));
            if (h2Var2 != null) {
                this.f19270e.put(Integer.valueOf(intValue2), h2Var2.i(com.google.protobuf.k.EMPTY, h2Var2.e()));
                H(intValue2);
                I(new h2(h2Var2.f(), intValue2, h2Var2.d(), QueryPurpose.EXISTENCE_FILTER_MISMATCH));
            }
        }
        this.f19266a.d(b10);
    }

    private void G() {
        this.f19272g = false;
        p();
        this.f19271f.i(OnlineState.UNKNOWN);
        this.f19274i.l();
        this.f19273h.l();
        q();
    }

    private void H(int i10) {
        this.f19275j.l(i10);
        this.f19273h.z(i10);
    }

    private void I(h2 h2Var) {
        this.f19275j.l(h2Var.g());
        this.f19273h.A(h2Var);
    }

    private boolean J() {
        if (n() && !this.f19273h.n() && !this.f19270e.isEmpty()) {
            return true;
        }
        return false;
    }

    private boolean K() {
        if (n() && !this.f19274i.n() && !this.f19276k.isEmpty()) {
            return true;
        }
        return false;
    }

    private void M() {
        xc.b.d(J(), "startWatchStream() called when shouldStartWatchStream() is false.", new Object[0]);
        this.f19275j = new x(this);
        this.f19273h.u();
        this.f19271f.e();
    }

    private void N() {
        xc.b.d(K(), "startWriteStream() called when shouldStartWriteStream() is false.", new Object[0]);
        this.f19274i.u();
    }

    private void l(uc.g gVar) {
        xc.b.d(m(), "addToWritePipeline called when pipeline is full", new Object[0]);
        this.f19276k.add(gVar);
        if (this.f19274i.m() && this.f19274i.z()) {
            this.f19274i.D(gVar.e());
        }
    }

    private boolean m() {
        if (n() && this.f19276k.size() < 10) {
            return true;
        }
        return false;
    }

    private void o() {
        this.f19275j = null;
    }

    private void p() {
        this.f19273h.v();
        this.f19274i.v();
        if (!this.f19276k.isEmpty()) {
            Logger.a("RemoteStore", "Stopping write stream with %d pending writes", Integer.valueOf(this.f19276k.size()));
            this.f19276k.clear();
        }
        o();
    }

    public void t(com.google.firebase.firestore.model.t tVar, WatchChange watchChange) {
        boolean z10;
        WatchChange.d dVar;
        this.f19271f.i(OnlineState.ONLINE);
        if (this.f19273h != null && this.f19275j != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "WatchStream and WatchStreamAggregator should both be non-null", new Object[0]);
        boolean z11 = watchChange instanceof WatchChange.d;
        if (z11) {
            dVar = (WatchChange.d) watchChange;
        } else {
            dVar = null;
        }
        if (dVar != null && dVar.b().equals(WatchChange.WatchTargetChangeType.Removed) && dVar.a() != null) {
            E(dVar);
            return;
        }
        if (watchChange instanceof WatchChange.b) {
            this.f19275j.g((WatchChange.b) watchChange);
        } else if (watchChange instanceof WatchChange.c) {
            this.f19275j.h((WatchChange.c) watchChange);
        } else {
            xc.b.d(z11, "Expected watchChange to be an instance of WatchTargetChange", new Object[0]);
            this.f19275j.i((WatchChange.d) watchChange);
        }
        if (!tVar.equals(com.google.firebase.firestore.model.t.f19126b) && tVar.compareTo(this.f19267b.s()) >= 0) {
            F(tVar);
        }
    }

    public void u(Status status) {
        if (status.o()) {
            xc.b.d(!J(), "Watch stream was stopped gracefully while still needed.", new Object[0]);
        }
        o();
        if (J()) {
            this.f19271f.d(status);
            M();
            return;
        }
        this.f19271f.i(OnlineState.UNKNOWN);
    }

    public void v() {
        for (h2 h2Var : this.f19270e.values()) {
            I(h2Var);
        }
    }

    private void w(Status status) {
        xc.b.d(!status.o(), "Handling write error with status OK.", new Object[0]);
        if (k.g(status)) {
            this.f19274i.l();
            this.f19266a.e(this.f19276k.poll().c(), status);
            r();
        }
    }

    private void x(Status status) {
        xc.b.d(!status.o(), "Handling write error with status OK.", new Object[0]);
        if (k.f(status)) {
            Logger.a("RemoteStore", "RemoteStore error before completed handshake; resetting stream token %s: %s", xc.w.y(this.f19274i.y()), status);
            z zVar = this.f19274i;
            com.google.protobuf.k kVar = z.f19293v;
            zVar.B(kVar);
            this.f19267b.O(kVar);
        }
    }

    public void y(Status status) {
        if (status.o()) {
            xc.b.d(!K(), "Write stream was stopped gracefully while still needed.", new Object[0]);
        }
        if (!status.o() && !this.f19276k.isEmpty()) {
            if (this.f19274i.z()) {
                w(status);
            } else {
                x(status);
            }
        }
        if (K()) {
            N();
        }
    }

    public void z() {
        this.f19267b.O(this.f19274i.y());
        for (uc.g gVar : this.f19276k) {
            this.f19274i.D(gVar.e());
        }
    }

    public void D(h2 h2Var) {
        Integer valueOf = Integer.valueOf(h2Var.g());
        if (this.f19270e.containsKey(valueOf)) {
            return;
        }
        this.f19270e.put(valueOf, h2Var);
        if (J()) {
            M();
        } else if (this.f19273h.m()) {
            I(h2Var);
        }
    }

    public void L() {
        q();
    }

    public void O(int i10) {
        boolean z10;
        if (this.f19270e.remove(Integer.valueOf(i10)) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "stopListening called on target no currently watched: %d", Integer.valueOf(i10));
        if (this.f19273h.m()) {
            H(i10);
        }
        if (this.f19270e.isEmpty()) {
            if (this.f19273h.m()) {
                this.f19273h.q();
            } else if (n()) {
                this.f19271f.i(OnlineState.UNKNOWN);
            }
        }
    }

    @Override // com.google.firebase.firestore.remote.x.b
    public h2 a(int i10) {
        return this.f19270e.get(Integer.valueOf(i10));
    }

    @Override // com.google.firebase.firestore.remote.x.b
    public com.google.firebase.database.collection.d<com.google.firebase.firestore.model.k> b(int i10) {
        return this.f19266a.b(i10);
    }

    public boolean n() {
        return this.f19272g;
    }

    public void q() {
        this.f19272g = true;
        if (n()) {
            this.f19274i.B(this.f19267b.t());
            if (J()) {
                M();
            } else {
                this.f19271f.i(OnlineState.UNKNOWN);
            }
            r();
        }
    }

    public void r() {
        int c10;
        if (this.f19276k.isEmpty()) {
            c10 = -1;
        } else {
            c10 = this.f19276k.getLast().c();
        }
        while (true) {
            if (!m()) {
                break;
            }
            uc.g v10 = this.f19267b.v(c10);
            if (v10 == null) {
                if (this.f19276k.size() == 0) {
                    this.f19274i.q();
                }
            } else {
                l(v10);
                c10 = v10.c();
            }
        }
        if (K()) {
            N();
        }
    }

    public void s() {
        if (n()) {
            Logger.a("RemoteStore", "Restarting streams for new credential.", new Object[0]);
            G();
        }
    }
}
