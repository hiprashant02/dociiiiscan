package hc;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RestrictedComponentContainer.java */
/* loaded from: classes2.dex */
public final class b0 implements d {

    /* renamed from: a  reason: collision with root package name */
    private final Set<a0<?>> f44401a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<a0<?>> f44402b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<a0<?>> f44403c;

    /* renamed from: d  reason: collision with root package name */
    private final Set<a0<?>> f44404d;

    /* renamed from: e  reason: collision with root package name */
    private final Set<a0<?>> f44405e;

    /* renamed from: f  reason: collision with root package name */
    private final Set<Class<?>> f44406f;

    /* renamed from: g  reason: collision with root package name */
    private final d f44407g;

    /* compiled from: RestrictedComponentContainer.java */
    /* loaded from: classes2.dex */
    private static class a implements pc.c {

        /* renamed from: a  reason: collision with root package name */
        private final Set<Class<?>> f44408a;

        /* renamed from: b  reason: collision with root package name */
        private final pc.c f44409b;

        public a(Set<Class<?>> set, pc.c cVar) {
            this.f44408a = set;
            this.f44409b = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(c<?> cVar, d dVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (q qVar : cVar.g()) {
            if (qVar.e()) {
                if (qVar.g()) {
                    hashSet4.add(qVar.c());
                } else {
                    hashSet.add(qVar.c());
                }
            } else if (qVar.d()) {
                hashSet3.add(qVar.c());
            } else if (qVar.g()) {
                hashSet5.add(qVar.c());
            } else {
                hashSet2.add(qVar.c());
            }
        }
        if (!cVar.k().isEmpty()) {
            hashSet.add(a0.b(pc.c.class));
        }
        this.f44401a = Collections.unmodifiableSet(hashSet);
        this.f44402b = Collections.unmodifiableSet(hashSet2);
        this.f44403c = Collections.unmodifiableSet(hashSet3);
        this.f44404d = Collections.unmodifiableSet(hashSet4);
        this.f44405e = Collections.unmodifiableSet(hashSet5);
        this.f44406f = cVar.k();
        this.f44407g = dVar;
    }

    @Override // hc.d
    public <T> T a(Class<T> cls) {
        if (this.f44401a.contains(a0.b(cls))) {
            T t10 = (T) this.f44407g.a(cls);
            if (!cls.equals(pc.c.class)) {
                return t10;
            }
            return (T) new a(this.f44406f, (pc.c) t10);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
    }

    @Override // hc.d
    public <T> ad.b<T> b(a0<T> a0Var) {
        if (this.f44402b.contains(a0Var)) {
            return this.f44407g.b(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", a0Var));
    }

    @Override // hc.d
    public <T> Set<T> c(a0<T> a0Var) {
        if (this.f44404d.contains(a0Var)) {
            return this.f44407g.c(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", a0Var));
    }

    @Override // hc.d
    public <T> ad.a<T> e(a0<T> a0Var) {
        if (this.f44403c.contains(a0Var)) {
            return this.f44407g.e(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", a0Var));
    }

    @Override // hc.d
    public <T> ad.b<T> f(Class<T> cls) {
        return b(a0.b(cls));
    }

    @Override // hc.d
    public <T> ad.b<Set<T>> g(a0<T> a0Var) {
        if (this.f44405e.contains(a0Var)) {
            return this.f44407g.g(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", a0Var));
    }

    @Override // hc.d
    public <T> T h(a0<T> a0Var) {
        if (this.f44401a.contains(a0Var)) {
            return (T) this.f44407g.h(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", a0Var));
    }

    @Override // hc.d
    public <T> ad.a<T> i(Class<T> cls) {
        return e(a0.b(cls));
    }
}
