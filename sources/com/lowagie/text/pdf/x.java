package com.lowagie.text.pdf;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: IntHashtable.java */
/* loaded from: classes4.dex */
public class x implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private transient a[] f30067a;

    /* renamed from: b  reason: collision with root package name */
    private transient int f30068b;

    /* renamed from: c  reason: collision with root package name */
    private int f30069c;

    /* renamed from: d  reason: collision with root package name */
    private float f30070d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IntHashtable.java */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f30071a;

        /* renamed from: b  reason: collision with root package name */
        int f30072b;

        /* renamed from: c  reason: collision with root package name */
        int f30073c;

        /* renamed from: d  reason: collision with root package name */
        a f30074d;

        protected a(int i10, int i11, int i12, a aVar) {
            this.f30071a = i10;
            this.f30072b = i11;
            this.f30073c = i12;
            this.f30074d = aVar;
        }

        public int a() {
            return this.f30072b;
        }

        public int b() {
            return this.f30073c;
        }

        protected Object clone() {
            a aVar;
            int i10 = this.f30071a;
            int i11 = this.f30072b;
            int i12 = this.f30073c;
            a aVar2 = this.f30074d;
            if (aVar2 != null) {
                aVar = (a) aVar2.clone();
            } else {
                aVar = null;
            }
            return new a(i10, i11, i12, aVar);
        }
    }

    /* compiled from: IntHashtable.java */
    /* loaded from: classes4.dex */
    static class b implements Iterator {

        /* renamed from: a  reason: collision with root package name */
        int f30075a;

        /* renamed from: b  reason: collision with root package name */
        a[] f30076b;

        /* renamed from: c  reason: collision with root package name */
        a f30077c;

        b(a[] aVarArr) {
            this.f30076b = aVarArr;
            this.f30075a = aVarArr.length;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a aVar;
            if (this.f30077c != null) {
                return true;
            }
            do {
                int i10 = this.f30075a;
                int i11 = i10 - 1;
                this.f30075a = i11;
                if (i10 > 0) {
                    aVar = this.f30076b[i11];
                    this.f30077c = aVar;
                } else {
                    return false;
                }
            } while (aVar == null);
            return true;
        }

        @Override // java.util.Iterator
        public Object next() {
            a aVar;
            if (this.f30077c == null) {
                do {
                    int i10 = this.f30075a;
                    int i11 = i10 - 1;
                    this.f30075a = i11;
                    if (i10 <= 0) {
                        break;
                    }
                    aVar = this.f30076b[i11];
                    this.f30077c = aVar;
                } while (aVar == null);
            }
            a aVar2 = this.f30077c;
            if (aVar2 != null) {
                this.f30077c = aVar2.f30074d;
                return aVar2;
            }
            throw new NoSuchElementException(p003if.a.a("inthashtableiterator"));
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException(p003if.a.a("remove.not.supported"));
        }
    }

    public x() {
        this(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0.75f);
    }

    public void a() {
        a[] aVarArr = this.f30067a;
        int length = aVarArr.length;
        while (true) {
            length--;
            if (length >= 0) {
                aVarArr[length] = null;
            } else {
                this.f30068b = 0;
                return;
            }
        }
    }

    public boolean b(int i10) {
        a[] aVarArr = this.f30067a;
        for (a aVar = aVarArr[(Integer.MAX_VALUE & i10) % aVarArr.length]; aVar != null; aVar = aVar.f30074d) {
            if (aVar.f30071a == i10 && aVar.f30072b == i10) {
                return true;
            }
        }
        return false;
    }

    public int c(int i10) {
        a[] aVarArr = this.f30067a;
        for (a aVar = aVarArr[(Integer.MAX_VALUE & i10) % aVarArr.length]; aVar != null; aVar = aVar.f30074d) {
            if (aVar.f30071a == i10 && aVar.f30072b == i10) {
                return aVar.f30073c;
            }
        }
        return 0;
    }

    public Object clone() {
        a aVar;
        try {
            x xVar = (x) super.clone();
            xVar.f30067a = new a[this.f30067a.length];
            int length = this.f30067a.length;
            while (true) {
                int i10 = length - 1;
                if (length > 0) {
                    a[] aVarArr = xVar.f30067a;
                    a aVar2 = this.f30067a[i10];
                    if (aVar2 != null) {
                        aVar = (a) aVar2.clone();
                    } else {
                        aVar = null;
                    }
                    aVarArr[i10] = aVar;
                    length = i10;
                } else {
                    return xVar;
                }
            }
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public Iterator d() {
        return new b(this.f30067a);
    }

    public int[] e() {
        int i10;
        int[] iArr = new int[this.f30068b];
        int length = this.f30067a.length;
        int i11 = 0;
        a aVar = null;
        while (true) {
            if (aVar == null) {
                while (true) {
                    i10 = length - 1;
                    if (length <= 0 || (aVar = this.f30067a[i10]) != null) {
                        break;
                    }
                    length = i10;
                }
                length = i10;
            }
            if (aVar == null) {
                return iArr;
            }
            a aVar2 = aVar.f30074d;
            iArr[i11] = aVar.f30072b;
            aVar = aVar2;
            i11++;
        }
    }

    public int g(int i10, int i11) {
        a[] aVarArr = this.f30067a;
        int i12 = Integer.MAX_VALUE & i10;
        int length = i12 % aVarArr.length;
        for (a aVar = aVarArr[length]; aVar != null; aVar = aVar.f30074d) {
            if (aVar.f30071a == i10 && aVar.f30072b == i10) {
                int i13 = aVar.f30073c;
                aVar.f30073c = i11;
                return i13;
            }
        }
        if (this.f30068b >= this.f30069c) {
            h();
            aVarArr = this.f30067a;
            length = i12 % aVarArr.length;
        }
        aVarArr[length] = new a(i10, i10, i11, aVarArr[length]);
        this.f30068b++;
        return 0;
    }

    protected void h() {
        a[] aVarArr = this.f30067a;
        int length = aVarArr.length;
        int i10 = (length * 2) + 1;
        a[] aVarArr2 = new a[i10];
        this.f30069c = (int) (i10 * this.f30070d);
        this.f30067a = aVarArr2;
        while (true) {
            int i11 = length - 1;
            if (length > 0) {
                a aVar = aVarArr[i11];
                while (aVar != null) {
                    a aVar2 = aVar.f30074d;
                    int i12 = (aVar.f30071a & Integer.MAX_VALUE) % i10;
                    aVar.f30074d = aVarArr2[i12];
                    aVarArr2[i12] = aVar;
                    aVar = aVar2;
                }
                length = i11;
            } else {
                return;
            }
        }
    }

    public int i(int i10) {
        a[] aVarArr = this.f30067a;
        int length = (Integer.MAX_VALUE & i10) % aVarArr.length;
        a aVar = null;
        for (a aVar2 = aVarArr[length]; aVar2 != null; aVar2 = aVar2.f30074d) {
            if (aVar2.f30071a == i10 && aVar2.f30072b == i10) {
                if (aVar != null) {
                    aVar.f30074d = aVar2.f30074d;
                } else {
                    aVarArr[length] = aVar2.f30074d;
                }
                this.f30068b--;
                int i11 = aVar2.f30073c;
                aVar2.f30073c = 0;
                return i11;
            }
            aVar = aVar2;
        }
        return 0;
    }

    public int j() {
        return this.f30068b;
    }

    public int[] k() {
        int[] e10 = e();
        Arrays.sort(e10);
        return e10;
    }

    public x(int i10) {
        this(i10, 0.75f);
    }

    public x(int i10, float f10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(p003if.a.b("illegal.capacity.1", i10));
        }
        if (f10 > 0.0f) {
            i10 = i10 == 0 ? 1 : i10;
            this.f30070d = f10;
            this.f30067a = new a[i10];
            this.f30069c = (int) (i10 * f10);
            return;
        }
        throw new IllegalArgumentException(p003if.a.c("illegal.load.1", String.valueOf(f10)));
    }
}
