package l7;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: GlobalWeakRefCallback.java */
/* loaded from: classes2.dex */
public abstract class f<E> implements Iterable<E> {

    /* renamed from: a  reason: collision with root package name */
    private final Lock f48354a = new ReentrantLock();

    /* renamed from: c  reason: collision with root package name */
    private final f<E>.b f48356c = new b();

    /* renamed from: b  reason: collision with root package name */
    protected WeakReference<E>[] f48355b = new WeakReference[1];

    /* compiled from: GlobalWeakRefCallback.java */
    /* loaded from: classes2.dex */
    private final class b implements Iterator<E> {

        /* renamed from: a  reason: collision with root package name */
        protected int f48357a;

        @Override // java.util.Iterator
        public boolean hasNext() {
            E e10;
            while (true) {
                int i10 = this.f48357a;
                f fVar = f.this;
                WeakReference<E>[] weakReferenceArr = fVar.f48355b;
                if (i10 < weakReferenceArr.length) {
                    WeakReference<E> weakReference = weakReferenceArr[i10];
                    if (weakReference == null) {
                        e10 = null;
                    } else {
                        e10 = weakReference.get();
                    }
                    if (e10 != null) {
                        return true;
                    }
                    this.f48357a++;
                } else {
                    fVar.f48354a.unlock();
                    return false;
                }
            }
        }

        @Override // java.util.Iterator
        public E next() {
            E e10 = null;
            do {
                int i10 = this.f48357a;
                WeakReference<E>[] weakReferenceArr = f.this.f48355b;
                if (i10 >= weakReferenceArr.length) {
                    break;
                }
                WeakReference<E> weakReference = weakReferenceArr[i10];
                if (weakReference == null) {
                    e10 = null;
                } else {
                    e10 = weakReference.get();
                }
                this.f48357a++;
            } while (e10 == null);
            if (e10 == null) {
                f.this.f48354a.unlock();
            }
            return e10;
        }

        private b() {
            this.f48357a = 0;
        }
    }

    public void b(E e10) {
        boolean z10;
        E e11;
        WeakReference<E> weakReference = new WeakReference<>(e10);
        this.f48354a.lock();
        int i10 = 0;
        while (true) {
            WeakReference<E>[] weakReferenceArr = this.f48355b;
            if (i10 < weakReferenceArr.length) {
                WeakReference<E> weakReference2 = weakReferenceArr[i10];
                if (weakReference2 == null) {
                    e11 = null;
                } else {
                    e11 = weakReference2.get();
                }
                if (e11 == null) {
                    this.f48355b[i10] = weakReference;
                    z10 = false;
                    break;
                }
                i10++;
            } else {
                z10 = true;
                break;
            }
        }
        if (z10) {
            WeakReference<E>[] weakReferenceArr2 = this.f48355b;
            WeakReference<E>[] weakReferenceArr3 = new WeakReference[weakReferenceArr2.length + 1];
            System.arraycopy(weakReferenceArr2, 0, weakReferenceArr3, 0, weakReferenceArr2.length);
            weakReferenceArr3[this.f48355b.length] = weakReference;
            this.f48355b = weakReferenceArr3;
        }
        this.f48354a.unlock();
    }

    public void clear() {
        this.f48354a.lock();
        int i10 = 0;
        while (true) {
            WeakReference<E>[] weakReferenceArr = this.f48355b;
            if (i10 < weakReferenceArr.length) {
                weakReferenceArr[i10] = null;
                i10++;
            } else {
                this.f48354a.unlock();
                return;
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        this.f48354a.lock();
        f<E>.b bVar = this.f48356c;
        bVar.f48357a = 0;
        return bVar;
    }

    public boolean remove(E e10) {
        E e11;
        this.f48354a.lock();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            WeakReference<E>[] weakReferenceArr = this.f48355b;
            if (i10 >= weakReferenceArr.length) {
                break;
            }
            WeakReference<E> weakReference = weakReferenceArr[i10];
            if (weakReference == null) {
                e11 = null;
            } else {
                e11 = weakReference.get();
            }
            if (e11 == e10) {
                this.f48355b[i10] = null;
                z10 = true;
                break;
            }
            i10++;
        }
        this.f48354a.unlock();
        return z10;
    }
}
