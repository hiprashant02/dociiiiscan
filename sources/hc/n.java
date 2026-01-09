package hc;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: ComponentRuntime.java */
/* loaded from: classes2.dex */
public class n implements d, kc.a {

    /* renamed from: h */
    private static final ad.b<Set<Object>> f44435h = new k();

    /* renamed from: a */
    private final Map<c<?>, ad.b<?>> f44436a;

    /* renamed from: b */
    private final Map<a0<?>, ad.b<?>> f44437b;

    /* renamed from: c */
    private final Map<a0<?>, u<?>> f44438c;

    /* renamed from: d */
    private final List<ad.b<ComponentRegistrar>> f44439d;

    /* renamed from: e */
    private final s f44440e;

    /* renamed from: f */
    private final AtomicReference<Boolean> f44441f;

    /* renamed from: g */
    private final i f44442g;

    public static b m(Executor executor) {
        return new b(executor);
    }

    private void n(List<c<?>> list) {
        ArrayList<Runnable> arrayList = new ArrayList();
        synchronized (this) {
            Iterator<ad.b<ComponentRegistrar>> it2 = this.f44439d.iterator();
            while (it2.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = it2.next().get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f44442g.a(componentRegistrar));
                        it2.remove();
                    }
                } catch (InvalidRegistrarException e10) {
                    it2.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e10);
                }
            }
            if (this.f44436a.isEmpty()) {
                p.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f44436a.keySet());
                arrayList2.addAll(list);
                p.a(arrayList2);
            }
            for (c<?> cVar : list) {
                this.f44436a.put(cVar, new t(new j(this, cVar)));
            }
            arrayList.addAll(w(list));
            arrayList.addAll(x());
            v();
        }
        for (Runnable runnable : arrayList) {
            runnable.run();
        }
        u();
    }

    private void o(Map<c<?>, ad.b<?>> map, boolean z10) {
        for (Map.Entry<c<?>, ad.b<?>> entry : map.entrySet()) {
            c<?> key = entry.getKey();
            ad.b<?> value = entry.getValue();
            if (key.n() || (key.o() && z10)) {
                value.get();
            }
        }
        this.f44440e.d();
    }

    private static <T> List<T> q(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        for (T t10 : iterable) {
            arrayList.add(t10);
        }
        return arrayList;
    }

    public /* synthetic */ Object r(c cVar) {
        return cVar.h().a(new b0(cVar, this));
    }

    private void u() {
        Boolean bool = this.f44441f.get();
        if (bool != null) {
            o(this.f44436a, bool.booleanValue());
        }
    }

    private void v() {
        for (c<?> cVar : this.f44436a.keySet()) {
            for (q qVar : cVar.g()) {
                if (qVar.g() && !this.f44438c.containsKey(qVar.c())) {
                    this.f44438c.put(qVar.c(), u.b(Collections.emptySet()));
                } else if (this.f44437b.containsKey(qVar.c())) {
                    continue;
                } else if (!qVar.f()) {
                    if (!qVar.g()) {
                        this.f44437b.put(qVar.c(), y.e());
                    }
                } else {
                    throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", cVar, qVar.c()));
                }
            }
        }
    }

    private List<Runnable> w(List<c<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (c<?> cVar : list) {
            if (cVar.p()) {
                ad.b<?> bVar = this.f44436a.get(cVar);
                for (a0<? super Object> a0Var : cVar.j()) {
                    if (!this.f44437b.containsKey(a0Var)) {
                        this.f44437b.put(a0Var, bVar);
                    } else {
                        arrayList.add(new l((y) this.f44437b.get(a0Var), bVar));
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> x() {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (Map.Entry<c<?>, ad.b<?>> entry : this.f44436a.entrySet()) {
            c<?> key = entry.getKey();
            if (!key.p()) {
                ad.b<?> value = entry.getValue();
                for (a0<? super Object> a0Var : key.j()) {
                    if (!hashMap.containsKey(a0Var)) {
                        hashMap.put(a0Var, new HashSet());
                    }
                    ((Set) hashMap.get(a0Var)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!this.f44438c.containsKey(entry2.getKey())) {
                this.f44438c.put((a0) entry2.getKey(), u.b((Collection) entry2.getValue()));
            } else {
                u<?> uVar = this.f44438c.get(entry2.getKey());
                for (ad.b bVar : (Set) entry2.getValue()) {
                    arrayList.add(new m(uVar, bVar));
                }
            }
        }
        return arrayList;
    }

    @Override // hc.d
    public synchronized <T> ad.b<T> b(a0<T> a0Var) {
        z.c(a0Var, "Null interface requested.");
        return (ad.b<T>) this.f44437b.get(a0Var);
    }

    @Override // hc.d
    public <T> ad.a<T> e(a0<T> a0Var) {
        ad.b<T> b10 = b(a0Var);
        if (b10 == null) {
            return y.e();
        }
        if (b10 instanceof y) {
            return (y) b10;
        }
        return y.i(b10);
    }

    @Override // hc.d
    public synchronized <T> ad.b<Set<T>> g(a0<T> a0Var) {
        u<?> uVar = this.f44438c.get(a0Var);
        if (uVar != null) {
            return uVar;
        }
        return (ad.b<Set<T>>) f44435h;
    }

    public void p(boolean z10) {
        HashMap hashMap;
        if (!androidx.camera.view.i.a(this.f44441f, null, Boolean.valueOf(z10))) {
            return;
        }
        synchronized (this) {
            hashMap = new HashMap(this.f44436a);
        }
        o(hashMap, z10);
    }

    private n(Executor executor, Iterable<ad.b<ComponentRegistrar>> iterable, Collection<c<?>> collection, i iVar) {
        this.f44436a = new HashMap();
        this.f44437b = new HashMap();
        this.f44438c = new HashMap();
        this.f44441f = new AtomicReference<>();
        s sVar = new s(executor);
        this.f44440e = sVar;
        this.f44442g = iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c.s(sVar, s.class, pc.d.class, pc.c.class));
        arrayList.add(c.s(this, kc.a.class, new Class[0]));
        for (c<?> cVar : collection) {
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        this.f44439d = q(iterable);
        n(arrayList);
    }

    /* compiled from: ComponentRuntime.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a */
        private final Executor f44443a;

        /* renamed from: b */
        private final List<ad.b<ComponentRegistrar>> f44444b = new ArrayList();

        /* renamed from: c */
        private final List<c<?>> f44445c = new ArrayList();

        /* renamed from: d */
        private i f44446d = i.f44428a;

        b(Executor executor) {
            this.f44443a = executor;
        }

        public b b(c<?> cVar) {
            this.f44445c.add(cVar);
            return this;
        }

        public b c(ComponentRegistrar componentRegistrar) {
            this.f44444b.add(new o(componentRegistrar));
            return this;
        }

        public b d(Collection<ad.b<ComponentRegistrar>> collection) {
            this.f44444b.addAll(collection);
            return this;
        }

        public n e() {
            return new n(this.f44443a, this.f44444b, this.f44445c, this.f44446d);
        }

        public b g(i iVar) {
            this.f44446d = iVar;
            return this;
        }

        public static /* synthetic */ ComponentRegistrar f(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
