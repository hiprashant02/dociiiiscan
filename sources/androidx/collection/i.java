package androidx.collection;

import com.ironsource.cc;
/* compiled from: SparseArrayCompat.java */
/* loaded from: classes.dex */
public class i<E> implements Cloneable {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f3659e = new Object();

    /* renamed from: a  reason: collision with root package name */
    private boolean f3660a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f3661b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f3662c;

    /* renamed from: d  reason: collision with root package name */
    private int f3663d;

    public i() {
        this(10);
    }

    private void d() {
        int i10 = this.f3663d;
        int[] iArr = this.f3661b;
        Object[] objArr = this.f3662c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f3659e) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f3660a = false;
        this.f3663d = i11;
    }

    public void a(int i10, E e10) {
        int i11 = this.f3663d;
        if (i11 != 0 && i10 <= this.f3661b[i11 - 1]) {
            j(i10, e10);
            return;
        }
        if (this.f3660a && i11 >= this.f3661b.length) {
            d();
        }
        int i12 = this.f3663d;
        if (i12 >= this.f3661b.length) {
            int e11 = d.e(i12 + 1);
            int[] iArr = new int[e11];
            Object[] objArr = new Object[e11];
            int[] iArr2 = this.f3661b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f3662c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f3661b = iArr;
            this.f3662c = objArr;
        }
        this.f3661b[i12] = i10;
        this.f3662c[i12] = e10;
        this.f3663d = i12 + 1;
    }

    public void b() {
        int i10 = this.f3663d;
        Object[] objArr = this.f3662c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f3663d = 0;
        this.f3660a = false;
    }

    /* renamed from: c */
    public i<E> clone() {
        try {
            i<E> iVar = (i) super.clone();
            iVar.f3661b = (int[]) this.f3661b.clone();
            iVar.f3662c = (Object[]) this.f3662c.clone();
            return iVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public E e(int i10) {
        return g(i10, null);
    }

    public E g(int i10, E e10) {
        E e11;
        int a10 = d.a(this.f3661b, this.f3663d, i10);
        if (a10 >= 0 && (e11 = (E) this.f3662c[a10]) != f3659e) {
            return e11;
        }
        return e10;
    }

    public int h(E e10) {
        if (this.f3660a) {
            d();
        }
        for (int i10 = 0; i10 < this.f3663d; i10++) {
            if (this.f3662c[i10] == e10) {
                return i10;
            }
        }
        return -1;
    }

    public int i(int i10) {
        if (this.f3660a) {
            d();
        }
        return this.f3661b[i10];
    }

    public void j(int i10, E e10) {
        int a10 = d.a(this.f3661b, this.f3663d, i10);
        if (a10 >= 0) {
            this.f3662c[a10] = e10;
            return;
        }
        int i11 = ~a10;
        int i12 = this.f3663d;
        if (i11 < i12) {
            Object[] objArr = this.f3662c;
            if (objArr[i11] == f3659e) {
                this.f3661b[i11] = i10;
                objArr[i11] = e10;
                return;
            }
        }
        if (this.f3660a && i12 >= this.f3661b.length) {
            d();
            i11 = ~d.a(this.f3661b, this.f3663d, i10);
        }
        int i13 = this.f3663d;
        if (i13 >= this.f3661b.length) {
            int e11 = d.e(i13 + 1);
            int[] iArr = new int[e11];
            Object[] objArr2 = new Object[e11];
            int[] iArr2 = this.f3661b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f3662c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3661b = iArr;
            this.f3662c = objArr2;
        }
        int i14 = this.f3663d;
        if (i14 - i11 != 0) {
            int[] iArr3 = this.f3661b;
            int i15 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i15, i14 - i11);
            Object[] objArr4 = this.f3662c;
            System.arraycopy(objArr4, i11, objArr4, i15, this.f3663d - i11);
        }
        this.f3661b[i11] = i10;
        this.f3662c[i11] = e10;
        this.f3663d++;
    }

    public int k() {
        if (this.f3660a) {
            d();
        }
        return this.f3663d;
    }

    public E l(int i10) {
        if (this.f3660a) {
            d();
        }
        return (E) this.f3662c[i10];
    }

    public String toString() {
        if (k() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3663d * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f3663d; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(i(i10));
            sb2.append(cc.T);
            E l10 = l(i10);
            if (l10 != this) {
                sb2.append(l10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public i(int i10) {
        this.f3660a = false;
        if (i10 == 0) {
            this.f3661b = d.f3629a;
            this.f3662c = d.f3631c;
            return;
        }
        int e10 = d.e(i10);
        this.f3661b = new int[e10];
        this.f3662c = new Object[e10];
    }
}
