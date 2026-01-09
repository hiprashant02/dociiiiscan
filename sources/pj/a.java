package pj;

import com.google.common.base.i;
import com.google.common.base.k;
import io.grpc.ConnectivityState;
import io.grpc.Status;
import io.grpc.a;
import io.grpc.k0;
import io.grpc.o;
import io.grpc.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* compiled from: RoundRobinLoadBalancer.java */
/* loaded from: classes5.dex */
final class a extends k0 {

    /* renamed from: g  reason: collision with root package name */
    static final a.c<d<o>> f50327g = a.c.a("state-info");

    /* renamed from: h  reason: collision with root package name */
    private static final Status f50328h = Status.f45239f.q("no subchannels ready");

    /* renamed from: b  reason: collision with root package name */
    private final k0.d f50329b;

    /* renamed from: e  reason: collision with root package name */
    private ConnectivityState f50332e;

    /* renamed from: c  reason: collision with root package name */
    private final Map<u, k0.h> f50330c = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private e f50333f = new b(f50328h);

    /* renamed from: d  reason: collision with root package name */
    private final Random f50331d = new Random();

    /* compiled from: RoundRobinLoadBalancer.java */
    /* renamed from: pj.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    class C0666a implements k0.j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k0.h f50334a;

        C0666a(k0.h hVar) {
            this.f50334a = hVar;
        }

        @Override // io.grpc.k0.j
        public void a(o oVar) {
            a.this.k(this.f50334a, oVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoundRobinLoadBalancer.java */
    /* loaded from: classes5.dex */
    public static final class b extends e {

        /* renamed from: a  reason: collision with root package name */
        private final Status f50336a;

        b(Status status) {
            super(null);
            this.f50336a = (Status) com.google.common.base.o.o(status, "status");
        }

        @Override // io.grpc.k0.i
        public k0.e a(k0.f fVar) {
            if (this.f50336a.o()) {
                return k0.e.g();
            }
            return k0.e.f(this.f50336a);
        }

        @Override // pj.a.e
        boolean c(e eVar) {
            if (eVar instanceof b) {
                b bVar = (b) eVar;
                if (k.a(this.f50336a, bVar.f50336a) || (this.f50336a.o() && bVar.f50336a.o())) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return i.b(b.class).d("status", this.f50336a).toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoundRobinLoadBalancer.java */
    /* loaded from: classes5.dex */
    public static final class c extends e {

        /* renamed from: c  reason: collision with root package name */
        private static final AtomicIntegerFieldUpdater<c> f50337c = AtomicIntegerFieldUpdater.newUpdater(c.class, "b");

        /* renamed from: a  reason: collision with root package name */
        private final List<k0.h> f50338a;

        /* renamed from: b  reason: collision with root package name */
        private volatile int f50339b;

        c(List<k0.h> list, int i10) {
            super(null);
            com.google.common.base.o.e(!list.isEmpty(), "empty list");
            this.f50338a = list;
            this.f50339b = i10 - 1;
        }

        private k0.h d() {
            int size = this.f50338a.size();
            AtomicIntegerFieldUpdater<c> atomicIntegerFieldUpdater = f50337c;
            int incrementAndGet = atomicIntegerFieldUpdater.incrementAndGet(this);
            if (incrementAndGet >= size) {
                int i10 = incrementAndGet % size;
                atomicIntegerFieldUpdater.compareAndSet(this, incrementAndGet, i10);
                incrementAndGet = i10;
            }
            return this.f50338a.get(incrementAndGet);
        }

        @Override // io.grpc.k0.i
        public k0.e a(k0.f fVar) {
            return k0.e.h(d());
        }

        @Override // pj.a.e
        boolean c(e eVar) {
            if (!(eVar instanceof c)) {
                return false;
            }
            c cVar = (c) eVar;
            if (cVar != this && (this.f50338a.size() != cVar.f50338a.size() || !new HashSet(this.f50338a).containsAll(cVar.f50338a))) {
                return false;
            }
            return true;
        }

        public String toString() {
            return i.b(c.class).d("list", this.f50338a).toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoundRobinLoadBalancer.java */
    /* loaded from: classes5.dex */
    public static final class d<T> {

        /* renamed from: a  reason: collision with root package name */
        T f50340a;

        d(T t10) {
            this.f50340a = t10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RoundRobinLoadBalancer.java */
    /* loaded from: classes5.dex */
    public static abstract class e extends k0.i {
        private e() {
        }

        abstract boolean c(e eVar);

        /* synthetic */ e(C0666a c0666a) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(k0.d dVar) {
        this.f50329b = (k0.d) com.google.common.base.o.o(dVar, "helper");
    }

    private static List<k0.h> g(Collection<k0.h> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (k0.h hVar : collection) {
            if (j(hVar)) {
                arrayList.add(hVar);
            }
        }
        return arrayList;
    }

    private static d<o> h(k0.h hVar) {
        return (d) com.google.common.base.o.o((d) hVar.c().b(f50327g), "STATE_INFO");
    }

    static boolean j(k0.h hVar) {
        if (h(hVar).f50340a.c() == ConnectivityState.READY) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void k(k0.h hVar, o oVar) {
        if (this.f50330c.get(n(hVar.a())) != hVar) {
            return;
        }
        ConnectivityState c10 = oVar.c();
        ConnectivityState connectivityState = ConnectivityState.TRANSIENT_FAILURE;
        if (c10 == connectivityState || oVar.c() == ConnectivityState.IDLE) {
            this.f50329b.d();
        }
        ConnectivityState c11 = oVar.c();
        ConnectivityState connectivityState2 = ConnectivityState.IDLE;
        if (c11 == connectivityState2) {
            hVar.e();
        }
        d<o> h10 = h(hVar);
        if (h10.f50340a.c().equals(connectivityState) && (oVar.c().equals(ConnectivityState.CONNECTING) || oVar.c().equals(connectivityState2))) {
            return;
        }
        h10.f50340a = oVar;
        p();
    }

    private static <T> Set<T> l(Set<T> set, Set<T> set2) {
        HashSet hashSet = new HashSet(set);
        hashSet.removeAll(set2);
        return hashSet;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, io.grpc.o] */
    private void m(k0.h hVar) {
        hVar.f();
        h(hVar).f50340a = o.a(ConnectivityState.SHUTDOWN);
    }

    private static u n(u uVar) {
        return new u(uVar.a());
    }

    private static Map<u, u> o(List<u> list) {
        HashMap hashMap = new HashMap(list.size() * 2);
        for (u uVar : list) {
            hashMap.put(n(uVar), uVar);
        }
        return hashMap;
    }

    private void p() {
        ConnectivityState connectivityState;
        List<k0.h> g10 = g(i());
        if (g10.isEmpty()) {
            Status status = f50328h;
            boolean z10 = false;
            for (k0.h hVar : i()) {
                o oVar = h(hVar).f50340a;
                z10 = (oVar.c() == ConnectivityState.CONNECTING || oVar.c() == ConnectivityState.IDLE) ? true : true;
                if (status == f50328h || !status.o()) {
                    status = oVar.d();
                }
            }
            if (z10) {
                connectivityState = ConnectivityState.CONNECTING;
            } else {
                connectivityState = ConnectivityState.TRANSIENT_FAILURE;
            }
            q(connectivityState, new b(status));
            return;
        }
        q(ConnectivityState.READY, new c(g10, this.f50331d.nextInt(g10.size())));
    }

    private void q(ConnectivityState connectivityState, e eVar) {
        if (connectivityState != this.f50332e || !eVar.c(this.f50333f)) {
            this.f50329b.e(connectivityState, eVar);
            this.f50332e = connectivityState;
            this.f50333f = eVar;
        }
    }

    @Override // io.grpc.k0
    public void b(Status status) {
        if (this.f50332e != ConnectivityState.READY) {
            q(ConnectivityState.TRANSIENT_FAILURE, new b(status));
        }
    }

    @Override // io.grpc.k0
    public void c(k0.g gVar) {
        List<u> a10 = gVar.a();
        Set<u> keySet = this.f50330c.keySet();
        Map<u, u> o10 = o(a10);
        Set<u> l10 = l(keySet, o10.keySet());
        for (Map.Entry<u, u> entry : o10.entrySet()) {
            u key = entry.getKey();
            u value = entry.getValue();
            k0.h hVar = this.f50330c.get(key);
            if (hVar != null) {
                hVar.h(Collections.singletonList(value));
            } else {
                k0.h hVar2 = (k0.h) com.google.common.base.o.o(this.f50329b.a(k0.b.c().d(value).f(io.grpc.a.c().d(f50327g, new d(o.a(ConnectivityState.IDLE))).a()).b()), "subchannel");
                hVar2.g(new C0666a(hVar2));
                this.f50330c.put(key, hVar2);
                hVar2.e();
            }
        }
        ArrayList arrayList = new ArrayList();
        for (u uVar : l10) {
            arrayList.add(this.f50330c.remove(uVar));
        }
        p();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            m((k0.h) it2.next());
        }
    }

    @Override // io.grpc.k0
    public void e() {
        for (k0.h hVar : i()) {
            m(hVar);
        }
        this.f50330c.clear();
    }

    Collection<k0.h> i() {
        return this.f50330c.values();
    }
}
