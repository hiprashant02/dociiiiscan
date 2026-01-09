package com.bytedance.adsdk.tU;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class Ry<E> implements Collection<E>, Set<E> {
    private static Object[] ISU;
    private static int KN;
    private static Object[] QlQ;
    private static int jC;
    private kj<E, E> BOt;
    private int[] QM;
    Object[] Ry;
    int tU;
    private static final int[] zJ = new int[0];
    private static final Object[] LbE = new Object[0];

    public Ry() {
        this(0);
    }

    private void LbE(int i10) {
        if (i10 == 8) {
            synchronized (Ry.class) {
                Object[] objArr = ISU;
                if (objArr != null) {
                    this.Ry = objArr;
                    ISU = (Object[]) objArr[0];
                    this.QM = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    jC--;
                    return;
                }
            }
        } else if (i10 == 4) {
            synchronized (Ry.class) {
                Object[] objArr2 = QlQ;
                if (objArr2 != null) {
                    this.Ry = objArr2;
                    QlQ = (Object[]) objArr2[0];
                    this.QM = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    KN--;
                    return;
                }
            }
        }
        this.QM = new int[i10];
        this.Ry = new Object[i10];
    }

    private int Ry(Object obj, int i10) {
        int i11 = this.tU;
        if (i11 == 0) {
            return -1;
        }
        int Ry = tU.Ry(this.QM, i11, i10);
        if (Ry >= 0 && !obj.equals(this.Ry[Ry])) {
            int i12 = Ry + 1;
            while (i12 < i11 && this.QM[i12] == i10) {
                if (obj.equals(this.Ry[i12])) {
                    return i12;
                }
                i12++;
            }
            for (int i13 = Ry - 1; i13 >= 0 && this.QM[i13] == i10; i13--) {
                if (obj.equals(this.Ry[i13])) {
                    return i13;
                }
            }
            return ~i12;
        }
        return Ry;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e10) {
        int i10;
        int Ry;
        if (e10 == null) {
            Ry = Ry();
            i10 = 0;
        } else {
            int hashCode = e10.hashCode();
            i10 = hashCode;
            Ry = Ry(e10, hashCode);
        }
        if (Ry >= 0) {
            return false;
        }
        int i11 = ~Ry;
        int i12 = this.tU;
        int[] iArr = this.QM;
        if (i12 >= iArr.length) {
            int i13 = 8;
            if (i12 >= 8) {
                i13 = (i12 >> 1) + i12;
            } else if (i12 < 4) {
                i13 = 4;
            }
            Object[] objArr = this.Ry;
            LbE(i13);
            int[] iArr2 = this.QM;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.Ry, 0, objArr.length);
            }
            Ry(iArr, objArr, this.tU);
        }
        int i14 = this.tU;
        if (i11 < i14) {
            int[] iArr3 = this.QM;
            int i15 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i15, i14 - i11);
            Object[] objArr2 = this.Ry;
            System.arraycopy(objArr2, i11, objArr2, i15, this.tU - i11);
        }
        this.QM[i11] = i10;
        this.Ry[i11] = e10;
        this.tU++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        Ry(this.tU + collection.size());
        boolean z10 = false;
        for (E e10 : collection) {
            z10 |= add(e10);
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i10 = this.tU;
        if (i10 != 0) {
            Ry(this.QM, this.Ry, i10);
            this.QM = zJ;
            this.Ry = LbE;
            this.tU = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (Ry(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!contains(it2.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i10 = 0; i10 < this.tU; i10++) {
                try {
                    if (!set.contains(tU(i10))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.QM;
        int i10 = this.tU;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (this.tU <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return tU().LbE().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int Ry = Ry(obj);
        if (Ry >= 0) {
            zJ(Ry);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            z10 |= remove(it2.next());
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z10 = false;
        for (int i10 = this.tU - 1; i10 >= 0; i10--) {
            if (!collection.contains(this.Ry[i10])) {
                zJ(i10);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.tU;
    }

    public E tU(int i10) {
        return (E) this.Ry[i10];
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i10 = this.tU;
        Object[] objArr = new Object[i10];
        System.arraycopy(this.Ry, 0, objArr, 0, i10);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.tU * 14);
        sb2.append('{');
        for (int i10 = 0; i10 < this.tU; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            E tU = tU(i10);
            if (tU != this) {
                sb2.append(tU);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public E zJ(int i10) {
        Object[] objArr = this.Ry;
        E e10 = (E) objArr[i10];
        int i11 = this.tU;
        if (i11 <= 1) {
            Ry(this.QM, objArr, i11);
            this.QM = zJ;
            this.Ry = LbE;
            this.tU = 0;
        } else {
            int[] iArr = this.QM;
            int i12 = 8;
            if (iArr.length > 8 && i11 < iArr.length / 3) {
                if (i11 > 8) {
                    i12 = i11 + (i11 >> 1);
                }
                LbE(i12);
                this.tU--;
                if (i10 > 0) {
                    System.arraycopy(iArr, 0, this.QM, 0, i10);
                    System.arraycopy(objArr, 0, this.Ry, 0, i10);
                }
                int i13 = this.tU;
                if (i10 < i13) {
                    int i14 = i10 + 1;
                    System.arraycopy(iArr, i14, this.QM, i10, i13 - i10);
                    System.arraycopy(objArr, i14, this.Ry, i10, this.tU - i10);
                }
            } else {
                int i15 = i11 - 1;
                this.tU = i15;
                if (i10 < i15) {
                    int i16 = i10 + 1;
                    System.arraycopy(iArr, i16, iArr, i10, i15 - i10);
                    Object[] objArr2 = this.Ry;
                    System.arraycopy(objArr2, i16, objArr2, i10, this.tU - i10);
                }
                this.Ry[this.tU] = null;
            }
        }
        return e10;
    }

    public Ry(int i10) {
        if (i10 == 0) {
            this.QM = zJ;
            this.Ry = LbE;
        } else {
            LbE(i10);
        }
        this.tU = 0;
    }

    private kj<E, E> tU() {
        if (this.BOt == null) {
            this.BOt = new kj<E, E>() { // from class: com.bytedance.adsdk.tU.Ry.1
                @Override // com.bytedance.adsdk.tU.kj
                protected int Ry() {
                    return Ry.this.tU;
                }

                @Override // com.bytedance.adsdk.tU.kj
                protected Map<E, E> tU() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // com.bytedance.adsdk.tU.kj
                protected void zJ() {
                    Ry.this.clear();
                }

                @Override // com.bytedance.adsdk.tU.kj
                protected Object Ry(int i10, int i11) {
                    return Ry.this.Ry[i10];
                }

                @Override // com.bytedance.adsdk.tU.kj
                protected int Ry(Object obj) {
                    return Ry.this.Ry(obj);
                }

                @Override // com.bytedance.adsdk.tU.kj
                protected void Ry(int i10) {
                    Ry.this.zJ(i10);
                }
            };
        }
        return this.BOt;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.tU) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.tU));
        }
        System.arraycopy(this.Ry, 0, tArr, 0, this.tU);
        int length = tArr.length;
        int i10 = this.tU;
        if (length > i10) {
            tArr[i10] = null;
        }
        return tArr;
    }

    private int Ry() {
        int i10 = this.tU;
        if (i10 == 0) {
            return -1;
        }
        int Ry = tU.Ry(this.QM, i10, 0);
        if (Ry >= 0 && this.Ry[Ry] != null) {
            int i11 = Ry + 1;
            while (i11 < i10 && this.QM[i11] == 0) {
                if (this.Ry[i11] == null) {
                    return i11;
                }
                i11++;
            }
            for (int i12 = Ry - 1; i12 >= 0 && this.QM[i12] == 0; i12--) {
                if (this.Ry[i12] == null) {
                    return i12;
                }
            }
            return ~i11;
        }
        return Ry;
    }

    private static void Ry(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (Ry.class) {
                if (jC < 10) {
                    objArr[0] = ISU;
                    objArr[1] = iArr;
                    for (int i11 = i10 - 1; i11 >= 2; i11--) {
                        objArr[i11] = null;
                    }
                    ISU = objArr;
                    jC++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (Ry.class) {
                if (KN < 10) {
                    objArr[0] = QlQ;
                    objArr[1] = iArr;
                    for (int i12 = i10 - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    QlQ = objArr;
                    KN++;
                }
            }
        }
    }

    public void Ry(int i10) {
        int[] iArr = this.QM;
        if (iArr.length < i10) {
            Object[] objArr = this.Ry;
            LbE(i10);
            int i11 = this.tU;
            if (i11 > 0) {
                System.arraycopy(iArr, 0, this.QM, 0, i11);
                System.arraycopy(objArr, 0, this.Ry, 0, this.tU);
            }
            Ry(iArr, objArr, this.tU);
        }
    }

    public int Ry(Object obj) {
        return obj == null ? Ry() : Ry(obj, obj.hashCode());
    }
}
