package xk;

import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import xk.n0;
/* compiled from: ThreadSafeHeap.kt */
/* loaded from: classes5.dex */
public class m0<T extends n0 & Comparable<? super T>> {

    /* renamed from: b  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f54915b = AtomicIntegerFieldUpdater.newUpdater(m0.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a  reason: collision with root package name */
    private T[] f54916a;

    private final T[] g() {
        T[] tArr = this.f54916a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new n0[4];
            this.f54916a = tArr2;
            return tArr2;
        } else if (c() >= tArr.length) {
            Object[] copyOf = Arrays.copyOf(tArr, c() * 2);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(...)");
            T[] tArr3 = (T[]) ((n0[]) copyOf);
            this.f54916a = tArr3;
            return tArr3;
        } else {
            return tArr;
        }
    }

    private final void k(int i10) {
        f54915b.set(this, i10);
    }

    private final void l(int i10) {
        while (true) {
            int i11 = (i10 * 2) + 1;
            if (i11 >= c()) {
                return;
            }
            T[] tArr = this.f54916a;
            kotlin.jvm.internal.r.d(tArr);
            int i12 = i11 + 1;
            if (i12 < c()) {
                T t10 = tArr[i12];
                kotlin.jvm.internal.r.d(t10);
                T t11 = tArr[i11];
                kotlin.jvm.internal.r.d(t11);
                if (((Comparable) t10).compareTo(t11) < 0) {
                    i11 = i12;
                }
            }
            T t12 = tArr[i10];
            kotlin.jvm.internal.r.d(t12);
            T t13 = tArr[i11];
            kotlin.jvm.internal.r.d(t13);
            if (((Comparable) t12).compareTo(t13) <= 0) {
                return;
            }
            n(i10, i11);
            i10 = i11;
        }
    }

    private final void m(int i10) {
        while (i10 > 0) {
            T[] tArr = this.f54916a;
            kotlin.jvm.internal.r.d(tArr);
            int i11 = (i10 - 1) / 2;
            T t10 = tArr[i11];
            kotlin.jvm.internal.r.d(t10);
            T t11 = tArr[i10];
            kotlin.jvm.internal.r.d(t11);
            if (((Comparable) t10).compareTo(t11) <= 0) {
                return;
            }
            n(i10, i11);
            i10 = i11;
        }
    }

    private final void n(int i10, int i11) {
        T[] tArr = this.f54916a;
        kotlin.jvm.internal.r.d(tArr);
        T t10 = tArr[i11];
        kotlin.jvm.internal.r.d(t10);
        T t11 = tArr[i10];
        kotlin.jvm.internal.r.d(t11);
        tArr[i10] = t10;
        tArr[i11] = t11;
        t10.d(i10);
        t11.d(i11);
    }

    public final void a(T t10) {
        t10.c(this);
        T[] g10 = g();
        int c10 = c();
        k(c10 + 1);
        g10[c10] = t10;
        t10.d(c10);
        m(c10);
    }

    public final T b() {
        T[] tArr = this.f54916a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final int c() {
        return f54915b.get(this);
    }

    public final boolean e() {
        if (c() == 0) {
            return true;
        }
        return false;
    }

    public final T f() {
        T b10;
        synchronized (this) {
            b10 = b();
        }
        return b10;
    }

    public final boolean h(T t10) {
        boolean z10;
        synchronized (this) {
            if (t10.b() == null) {
                z10 = false;
            } else {
                i(t10.e());
                z10 = true;
            }
        }
        return z10;
    }

    public final T i(int i10) {
        T[] tArr = this.f54916a;
        kotlin.jvm.internal.r.d(tArr);
        k(c() - 1);
        if (i10 < c()) {
            n(i10, c());
            int i11 = (i10 - 1) / 2;
            if (i10 > 0) {
                T t10 = tArr[i10];
                kotlin.jvm.internal.r.d(t10);
                T t11 = tArr[i11];
                kotlin.jvm.internal.r.d(t11);
                if (((Comparable) t10).compareTo(t11) < 0) {
                    n(i10, i11);
                    m(i11);
                }
            }
            l(i10);
        }
        T t12 = tArr[c()];
        kotlin.jvm.internal.r.d(t12);
        t12.c(null);
        t12.d(-1);
        tArr[c()] = null;
        return t12;
    }

    public final T j() {
        T t10;
        synchronized (this) {
            if (c() > 0) {
                t10 = i(0);
            } else {
                t10 = null;
            }
        }
        return t10;
    }
}
