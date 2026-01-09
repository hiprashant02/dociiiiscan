package al;

import bk.i;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import jk.l;
import jk.q;
import kotlin.jvm.internal.r;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import sk.k;
import sk.m;
import sk.n2;
import sk.v0;
import xj.e0;
import xk.d0;
import xk.g0;
import yj.z;
/* compiled from: Select.kt */
/* loaded from: classes5.dex */
public class a<R> extends k implements b, n2 {

    /* renamed from: f  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f529f = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "state$volatile");

    /* renamed from: a  reason: collision with root package name */
    private final i f530a;

    /* renamed from: b  reason: collision with root package name */
    private List<a<R>.C0008a> f531b;

    /* renamed from: c  reason: collision with root package name */
    private Object f532c;

    /* renamed from: d  reason: collision with root package name */
    private int f533d;

    /* renamed from: e  reason: collision with root package name */
    private Object f534e;
    private volatile /* synthetic */ Object state$volatile;

    /* compiled from: Select.kt */
    /* renamed from: al.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public final class C0008a {

        /* renamed from: a  reason: collision with root package name */
        public final Object f535a;

        /* renamed from: b  reason: collision with root package name */
        private final Object f536b;

        /* renamed from: c  reason: collision with root package name */
        public final q<b<?>, Object, Object, l<Throwable, e0>> f537c;

        /* renamed from: d  reason: collision with root package name */
        public Object f538d;

        /* renamed from: e  reason: collision with root package name */
        public int f539e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ a<R> f540f;

        public final l<Throwable, e0> a(b<?> bVar, Object obj) {
            q<b<?>, Object, Object, l<Throwable, e0>> qVar = this.f537c;
            if (qVar != null) {
                return qVar.invoke(bVar, this.f536b, obj);
            }
            return null;
        }

        public final void b() {
            Object obj = this.f538d;
            a<R> aVar = this.f540f;
            v0 v0Var = null;
            if (obj instanceof d0) {
                ((d0) obj).r(this.f539e, null, aVar.getContext());
                return;
            }
            if (obj instanceof v0) {
                v0Var = (v0) obj;
            }
            if (v0Var != null) {
                v0Var.g();
            }
        }
    }

    private final a<R>.C0008a e(Object obj) {
        boolean z10;
        List<a<R>.C0008a> list = this.f531b;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((C0008a) next).f535a == obj) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                obj2 = next;
                break;
            }
        }
        a<R>.C0008a c0008a = (C0008a) obj2;
        if (c0008a != null) {
            return c0008a;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    private final int j(Object obj, Object obj2) {
        boolean h10;
        g0 g0Var;
        g0 g0Var2;
        boolean z10;
        g0 g0Var3;
        g0 g0Var4;
        List d10;
        List X;
        while (true) {
            Object obj3 = f529f.get(this);
            if (!(obj3 instanceof m)) {
                g0Var2 = c.f543c;
                if (r.b(obj3, g0Var2)) {
                    z10 = true;
                } else {
                    z10 = obj3 instanceof C0008a;
                }
                if (!z10) {
                    g0Var3 = c.f544d;
                    if (!r.b(obj3, g0Var3)) {
                        g0Var4 = c.f542b;
                        if (r.b(obj3, g0Var4)) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f529f;
                            d10 = yj.q.d(obj);
                            if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj3, d10)) {
                                return 1;
                            }
                        } else if (obj3 instanceof List) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f529f;
                            X = z.X((Collection) obj3, obj);
                            if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, obj3, X)) {
                                return 1;
                            }
                        } else {
                            throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                        }
                    } else {
                        return 2;
                    }
                } else {
                    return 3;
                }
            } else {
                a<R>.C0008a e10 = e(obj);
                if (e10 == null) {
                    continue;
                } else {
                    l<Throwable, e0> a10 = e10.a(this, obj2);
                    if (androidx.concurrent.futures.b.a(f529f, this, obj3, e10)) {
                        this.f534e = obj2;
                        h10 = c.h((m) obj3, a10);
                        if (!h10) {
                            g0Var = c.f545e;
                            this.f534e = g0Var;
                            return 2;
                        }
                        return 0;
                    }
                }
            }
        }
    }

    @Override // sk.n2
    public void a(d0<?> d0Var, int i10) {
        this.f532c = d0Var;
        this.f533d = i10;
    }

    @Override // al.b
    public boolean b(Object obj, Object obj2) {
        if (j(obj, obj2) == 0) {
            return true;
        }
        return false;
    }

    @Override // sk.l
    public void d(Throwable th2) {
        Object obj;
        g0 g0Var;
        g0 g0Var2;
        g0 g0Var3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f529f;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            g0Var = c.f543c;
            if (obj != g0Var) {
                g0Var2 = c.f544d;
            } else {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, g0Var2));
        List<a<R>.C0008a> list = this.f531b;
        if (list == null) {
            return;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            ((C0008a) it2.next()).b();
        }
        g0Var3 = c.f545e;
        this.f534e = g0Var3;
        this.f531b = null;
    }

    @Override // al.b
    public i getContext() {
        return this.f530a;
    }

    public final TrySelectDetailedResult i(Object obj, Object obj2) {
        TrySelectDetailedResult a10;
        a10 = c.a(j(obj, obj2));
        return a10;
    }

    @Override // jk.l
    public /* bridge */ /* synthetic */ e0 invoke(Throwable th2) {
        d(th2);
        return e0.f54843a;
    }
}
