package l7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: GlobalCallBackHandler.java */
/* loaded from: classes2.dex */
public abstract class e<E> implements Iterable<E> {

    /* renamed from: a  reason: collision with root package name */
    private final Lock f48349a = new ReentrantLock();

    /* renamed from: c  reason: collision with root package name */
    private final e<E>.b f48351c = new b();

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<E> f48350b = new ArrayList<>();

    /* compiled from: GlobalCallBackHandler.java */
    /* loaded from: classes2.dex */
    private final class b implements Iterator<E> {

        /* renamed from: a  reason: collision with root package name */
        protected int f48352a;

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (e.this.f48350b.size() > this.f48352a) {
                return true;
            }
            e.this.f48349a.unlock();
            return false;
        }

        @Override // java.util.Iterator
        public E next() {
            ArrayList arrayList = e.this.f48350b;
            int i10 = this.f48352a;
            this.f48352a = i10 + 1;
            return (E) arrayList.get(i10);
        }

        private b() {
            this.f48352a = 0;
        }
    }

    public void clear() {
        this.f48349a.lock();
        this.f48350b.clear();
        this.f48349a.unlock();
    }

    public void d(E e10) {
        this.f48349a.lock();
        for (int i10 = 0; i10 < this.f48350b.size(); i10++) {
            if (this.f48350b.get(i10).equals(e10)) {
                this.f48349a.unlock();
                return;
            }
        }
        this.f48350b.add(e10);
        this.f48349a.unlock();
    }

    public E e(int i10) {
        return this.f48350b.get(i10);
    }

    public int f() {
        return this.f48350b.size();
    }

    public void g(E e10) {
        this.f48349a.lock();
        this.f48350b.remove(e10);
        this.f48349a.unlock();
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        this.f48349a.lock();
        e<E>.b bVar = this.f48351c;
        bVar.f48352a = 0;
        return bVar;
    }
}
