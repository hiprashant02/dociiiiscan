package zj;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: SetBuilder.kt */
/* loaded from: classes5.dex */
public final class h<E> extends yj.f<E> implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    private static final a f56803b = new a(null);

    /* renamed from: c  reason: collision with root package name */
    private static final h f56804c = new h(d.f56778n.e());

    /* renamed from: a  reason: collision with root package name */
    private final d<E, ?> f56805a;

    /* compiled from: SetBuilder.kt */
    /* loaded from: classes5.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }
    }

    public h(d<E, ?> backing) {
        r.g(backing, "backing");
        this.f56805a = backing;
    }

    @Override // yj.f
    public int a() {
        return this.f56805a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e10) {
        if (this.f56805a.j(e10) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> elements) {
        r.g(elements, "elements");
        this.f56805a.m();
        return super.addAll(elements);
    }

    public final Set<E> b() {
        this.f56805a.l();
        if (size() > 0) {
            return this;
        }
        return f56804c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f56805a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f56805a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f56805a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return this.f56805a.D();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.f56805a.M(obj);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<? extends Object> elements) {
        r.g(elements, "elements");
        this.f56805a.m();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<? extends Object> elements) {
        r.g(elements, "elements");
        this.f56805a.m();
        return super.retainAll(elements);
    }

    public h() {
        this(new d());
    }
}
