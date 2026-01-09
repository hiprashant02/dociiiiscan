package e0;

import java.util.ArrayDeque;
/* compiled from: ArrayRingBuffer.java */
/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int f41740a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayDeque<T> f41741b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f41742c = new Object();

    /* renamed from: d  reason: collision with root package name */
    final b<T> f41743d;

    public a(int i10, b<T> bVar) {
        this.f41740a = i10;
        this.f41741b = new ArrayDeque<>(i10);
        this.f41743d = bVar;
    }

    public T a() {
        T removeLast;
        synchronized (this.f41742c) {
            removeLast = this.f41741b.removeLast();
        }
        return removeLast;
    }

    public void b(T t10) {
        T t11;
        synchronized (this.f41742c) {
            if (this.f41741b.size() >= this.f41740a) {
                t11 = a();
            } else {
                t11 = null;
            }
            this.f41741b.addFirst(t10);
        }
        b<T> bVar = this.f41743d;
        if (bVar != null && t11 != null) {
            bVar.a(t11);
        }
    }

    public boolean c() {
        boolean isEmpty;
        synchronized (this.f41742c) {
            isEmpty = this.f41741b.isEmpty();
        }
        return isEmpty;
    }
}
