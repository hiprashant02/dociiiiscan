package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
/* compiled from: LifecycleRegistry.kt */
/* loaded from: classes.dex */
public class n extends Lifecycle {

    /* renamed from: j  reason: collision with root package name */
    public static final a f5759j = new a(null);

    /* renamed from: b  reason: collision with root package name */
    private final boolean f5760b;

    /* renamed from: c  reason: collision with root package name */
    private l.a<k, b> f5761c;

    /* renamed from: d  reason: collision with root package name */
    private Lifecycle.State f5762d;

    /* renamed from: e  reason: collision with root package name */
    private final WeakReference<l> f5763e;

    /* renamed from: f  reason: collision with root package name */
    private int f5764f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f5765g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f5766h;

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<Lifecycle.State> f5767i;

    /* compiled from: LifecycleRegistry.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final Lifecycle.State a(Lifecycle.State state1, Lifecycle.State state) {
            kotlin.jvm.internal.r.g(state1, "state1");
            if (state != null && state.compareTo(state1) < 0) {
                return state;
            }
            return state1;
        }
    }

    /* compiled from: LifecycleRegistry.kt */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private Lifecycle.State f5768a;

        /* renamed from: b  reason: collision with root package name */
        private i f5769b;

        public b(k kVar, Lifecycle.State initialState) {
            kotlin.jvm.internal.r.g(initialState, "initialState");
            kotlin.jvm.internal.r.d(kVar);
            this.f5769b = q.f(kVar);
            this.f5768a = initialState;
        }

        public final void a(l lVar, Lifecycle.Event event) {
            kotlin.jvm.internal.r.g(event, "event");
            Lifecycle.State targetState = event.getTargetState();
            this.f5768a = n.f5759j.a(this.f5768a, targetState);
            i iVar = this.f5769b;
            kotlin.jvm.internal.r.d(lVar);
            iVar.onStateChanged(lVar, event);
            this.f5768a = targetState;
        }

        public final Lifecycle.State b() {
            return this.f5768a;
        }
    }

    private n(l lVar, boolean z10) {
        this.f5760b = z10;
        this.f5761c = new l.a<>();
        this.f5762d = Lifecycle.State.INITIALIZED;
        this.f5767i = new ArrayList<>();
        this.f5763e = new WeakReference<>(lVar);
    }

    private final void e(l lVar) {
        Iterator<Map.Entry<k, b>> descendingIterator = this.f5761c.descendingIterator();
        kotlin.jvm.internal.r.f(descendingIterator, "observerMap.descendingIterator()");
        while (descendingIterator.hasNext() && !this.f5766h) {
            Map.Entry<k, b> next = descendingIterator.next();
            kotlin.jvm.internal.r.f(next, "next()");
            k key = next.getKey();
            b value = next.getValue();
            while (value.b().compareTo(this.f5762d) > 0 && !this.f5766h && this.f5761c.contains(key)) {
                Lifecycle.Event a10 = Lifecycle.Event.Companion.a(value.b());
                if (a10 != null) {
                    n(a10.getTargetState());
                    value.a(lVar, a10);
                    m();
                } else {
                    throw new IllegalStateException("no event down from " + value.b());
                }
            }
        }
    }

    private final Lifecycle.State f(k kVar) {
        Lifecycle.State state;
        ArrayList<Lifecycle.State> arrayList;
        b value;
        Map.Entry<k, b> h10 = this.f5761c.h(kVar);
        Lifecycle.State state2 = null;
        if (h10 != null && (value = h10.getValue()) != null) {
            state = value.b();
        } else {
            state = null;
        }
        if (!this.f5767i.isEmpty()) {
            state2 = this.f5767i.get(arrayList.size() - 1);
        }
        a aVar = f5759j;
        return aVar.a(aVar.a(this.f5762d, state), state2);
    }

    private final void g(String str) {
        if (this.f5760b && !k.c.h().c()) {
            throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
        }
    }

    private final void h(l lVar) {
        l.b<k, b>.d c10 = this.f5761c.c();
        kotlin.jvm.internal.r.f(c10, "observerMap.iteratorWithAdditions()");
        while (c10.hasNext() && !this.f5766h) {
            Map.Entry next = c10.next();
            k kVar = (k) next.getKey();
            b bVar = (b) next.getValue();
            while (bVar.b().compareTo(this.f5762d) < 0 && !this.f5766h && this.f5761c.contains(kVar)) {
                n(bVar.b());
                Lifecycle.Event c11 = Lifecycle.Event.Companion.c(bVar.b());
                if (c11 != null) {
                    bVar.a(lVar, c11);
                    m();
                } else {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
            }
        }
    }

    private final boolean j() {
        if (this.f5761c.size() == 0) {
            return true;
        }
        Map.Entry<k, b> a10 = this.f5761c.a();
        kotlin.jvm.internal.r.d(a10);
        Lifecycle.State b10 = a10.getValue().b();
        Map.Entry<k, b> d10 = this.f5761c.d();
        kotlin.jvm.internal.r.d(d10);
        Lifecycle.State b11 = d10.getValue().b();
        if (b10 == b11 && this.f5762d == b11) {
            return true;
        }
        return false;
    }

    private final void l(Lifecycle.State state) {
        boolean z10;
        Lifecycle.State state2 = this.f5762d;
        if (state2 == state) {
            return;
        }
        if (state2 == Lifecycle.State.INITIALIZED && state == Lifecycle.State.DESTROYED) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            this.f5762d = state;
            if (!this.f5765g && this.f5764f == 0) {
                this.f5765g = true;
                p();
                this.f5765g = false;
                if (this.f5762d == Lifecycle.State.DESTROYED) {
                    this.f5761c = new l.a<>();
                    return;
                }
                return;
            }
            this.f5766h = true;
            return;
        }
        throw new IllegalStateException(("no event down from " + this.f5762d + " in component " + this.f5763e.get()).toString());
    }

    private final void m() {
        ArrayList<Lifecycle.State> arrayList = this.f5767i;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void n(Lifecycle.State state) {
        this.f5767i.add(state);
    }

    private final void p() {
        l lVar = this.f5763e.get();
        if (lVar != null) {
            while (!j()) {
                this.f5766h = false;
                Lifecycle.State state = this.f5762d;
                Map.Entry<k, b> a10 = this.f5761c.a();
                kotlin.jvm.internal.r.d(a10);
                if (state.compareTo(a10.getValue().b()) < 0) {
                    e(lVar);
                }
                Map.Entry<k, b> d10 = this.f5761c.d();
                if (!this.f5766h && d10 != null && this.f5762d.compareTo(d10.getValue().b()) > 0) {
                    h(lVar);
                }
            }
            this.f5766h = false;
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
    }

    @Override // androidx.lifecycle.Lifecycle
    public void a(k observer) {
        l lVar;
        boolean z10;
        kotlin.jvm.internal.r.g(observer, "observer");
        g("addObserver");
        Lifecycle.State state = this.f5762d;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        b bVar = new b(observer, state2);
        if (this.f5761c.f(observer, bVar) != null || (lVar = this.f5763e.get()) == null) {
            return;
        }
        if (this.f5764f == 0 && !this.f5765g) {
            z10 = false;
        } else {
            z10 = true;
        }
        Lifecycle.State f10 = f(observer);
        this.f5764f++;
        while (bVar.b().compareTo(f10) < 0 && this.f5761c.contains(observer)) {
            n(bVar.b());
            Lifecycle.Event c10 = Lifecycle.Event.Companion.c(bVar.b());
            if (c10 != null) {
                bVar.a(lVar, c10);
                m();
                f10 = f(observer);
            } else {
                throw new IllegalStateException("no event up from " + bVar.b());
            }
        }
        if (!z10) {
            p();
        }
        this.f5764f--;
    }

    @Override // androidx.lifecycle.Lifecycle
    public Lifecycle.State b() {
        return this.f5762d;
    }

    @Override // androidx.lifecycle.Lifecycle
    public void d(k observer) {
        kotlin.jvm.internal.r.g(observer, "observer");
        g("removeObserver");
        this.f5761c.g(observer);
    }

    public void i(Lifecycle.Event event) {
        kotlin.jvm.internal.r.g(event, "event");
        g("handleLifecycleEvent");
        l(event.getTargetState());
    }

    public void k(Lifecycle.State state) {
        kotlin.jvm.internal.r.g(state, "state");
        g("markState");
        o(state);
    }

    public void o(Lifecycle.State state) {
        kotlin.jvm.internal.r.g(state, "state");
        g("setCurrentState");
        l(state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(l provider) {
        this(provider, true);
        kotlin.jvm.internal.r.g(provider, "provider");
    }
}
