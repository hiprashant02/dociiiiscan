package androidx.collection;

import com.ironsource.cc;
/* compiled from: LongSparseArray.java */
/* loaded from: classes.dex */
public class e<E> implements Cloneable {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f3632e = new Object();

    /* renamed from: a  reason: collision with root package name */
    private boolean f3633a;

    /* renamed from: b  reason: collision with root package name */
    private long[] f3634b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f3635c;

    /* renamed from: d  reason: collision with root package name */
    private int f3636d;

    public e() {
        this(10);
    }

    private void d() {
        int i10 = this.f3636d;
        long[] jArr = this.f3634b;
        Object[] objArr = this.f3635c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f3632e) {
                if (i12 != i11) {
                    jArr[i11] = jArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f3633a = false;
        this.f3636d = i11;
    }

    public void a() {
        int i10 = this.f3636d;
        Object[] objArr = this.f3635c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f3636d = 0;
        this.f3633a = false;
    }

    /* renamed from: b */
    public e<E> clone() {
        try {
            e<E> eVar = (e) super.clone();
            eVar.f3634b = (long[]) this.f3634b.clone();
            eVar.f3635c = (Object[]) this.f3635c.clone();
            return eVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean c(long j10) {
        if (h(j10) >= 0) {
            return true;
        }
        return false;
    }

    public E e(long j10) {
        return g(j10, null);
    }

    public E g(long j10, E e10) {
        E e11;
        int b10 = d.b(this.f3634b, this.f3636d, j10);
        if (b10 >= 0 && (e11 = (E) this.f3635c[b10]) != f3632e) {
            return e11;
        }
        return e10;
    }

    public int h(long j10) {
        if (this.f3633a) {
            d();
        }
        return d.b(this.f3634b, this.f3636d, j10);
    }

    public boolean i() {
        if (o() == 0) {
            return true;
        }
        return false;
    }

    public long j(int i10) {
        if (this.f3633a) {
            d();
        }
        return this.f3634b[i10];
    }

    public void k(long j10, E e10) {
        int b10 = d.b(this.f3634b, this.f3636d, j10);
        if (b10 >= 0) {
            this.f3635c[b10] = e10;
            return;
        }
        int i10 = ~b10;
        int i11 = this.f3636d;
        if (i10 < i11) {
            Object[] objArr = this.f3635c;
            if (objArr[i10] == f3632e) {
                this.f3634b[i10] = j10;
                objArr[i10] = e10;
                return;
            }
        }
        if (this.f3633a && i11 >= this.f3634b.length) {
            d();
            i10 = ~d.b(this.f3634b, this.f3636d, j10);
        }
        int i12 = this.f3636d;
        if (i12 >= this.f3634b.length) {
            int f10 = d.f(i12 + 1);
            long[] jArr = new long[f10];
            Object[] objArr2 = new Object[f10];
            long[] jArr2 = this.f3634b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f3635c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3634b = jArr;
            this.f3635c = objArr2;
        }
        int i13 = this.f3636d;
        if (i13 - i10 != 0) {
            long[] jArr3 = this.f3634b;
            int i14 = i10 + 1;
            System.arraycopy(jArr3, i10, jArr3, i14, i13 - i10);
            Object[] objArr4 = this.f3635c;
            System.arraycopy(objArr4, i10, objArr4, i14, this.f3636d - i10);
        }
        this.f3634b[i10] = j10;
        this.f3635c[i10] = e10;
        this.f3636d++;
    }

    public void l(long j10) {
        int b10 = d.b(this.f3634b, this.f3636d, j10);
        if (b10 >= 0) {
            Object[] objArr = this.f3635c;
            Object obj = objArr[b10];
            Object obj2 = f3632e;
            if (obj != obj2) {
                objArr[b10] = obj2;
                this.f3633a = true;
            }
        }
    }

    public void m(int i10) {
        Object[] objArr = this.f3635c;
        Object obj = objArr[i10];
        Object obj2 = f3632e;
        if (obj != obj2) {
            objArr[i10] = obj2;
            this.f3633a = true;
        }
    }

    public int o() {
        if (this.f3633a) {
            d();
        }
        return this.f3636d;
    }

    public E p(int i10) {
        if (this.f3633a) {
            d();
        }
        return (E) this.f3635c[i10];
    }

    public String toString() {
        if (o() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3636d * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f3636d; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(j(i10));
            sb2.append(cc.T);
            E p10 = p(i10);
            if (p10 != this) {
                sb2.append(p10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public e(int i10) {
        this.f3633a = false;
        if (i10 == 0) {
            this.f3634b = d.f3630b;
            this.f3635c = d.f3631c;
            return;
        }
        int f10 = d.f(i10);
        this.f3634b = new long[f10];
        this.f3635c = new Object[f10];
    }
}
