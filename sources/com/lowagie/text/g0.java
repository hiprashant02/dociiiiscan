package com.lowagie.text;

import java.util.ArrayList;
/* compiled from: Row.java */
/* loaded from: classes4.dex */
public class g0 implements j {

    /* renamed from: a  reason: collision with root package name */
    protected int f28886a;

    /* renamed from: b  reason: collision with root package name */
    protected int f28887b = 0;

    /* renamed from: c  reason: collision with root package name */
    protected boolean[] f28888c;

    /* renamed from: d  reason: collision with root package name */
    protected m0[] f28889d;

    /* JADX INFO: Access modifiers changed from: protected */
    public g0(int i10) {
        this.f28886a = i10;
        this.f28888c = new boolean[i10];
        this.f28889d = new m0[i10];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(m0 m0Var, int i10) {
        int i11;
        if (m0Var != null) {
            if (i10 >= 0 && i10 <= this.f28886a) {
                if (j(m0Var) != 1 && j(m0Var) != 2) {
                    throw new IllegalArgumentException(p003if.a.a("addcell.only.cells.or.tables.allowed"));
                }
                if (m0Var instanceof c) {
                    i11 = ((c) m0Var).a0();
                } else {
                    i11 = 1;
                }
                if (!m(i10, i11)) {
                    return -1;
                }
                this.f28889d[i10] = m0Var;
                this.f28887b += i11 - 1;
                return i10;
            }
            throw new IndexOutOfBoundsException(p003if.a.a("addcell.illegal.column.argument"));
        }
        throw new NullPointerException(p003if.a.a("addcell.null.argument"));
    }

    @Override // com.lowagie.text.j
    public boolean d() {
        return true;
    }

    @Override // com.lowagie.text.j
    public boolean e(k kVar) {
        try {
            return kVar.f(this);
        } catch (DocumentException unused) {
            return false;
        }
    }

    public m0 f(int i10) {
        if (i10 >= 0 && i10 <= this.f28886a) {
            return this.f28889d[i10];
        }
        throw new IndexOutOfBoundsException(p003if.a.d("getcell.at.illegal.index.1.max.is.2", String.valueOf(i10), String.valueOf(this.f28886a)));
    }

    @Override // com.lowagie.text.j
    public boolean g() {
        return false;
    }

    @Override // com.lowagie.text.j
    public ArrayList<j> h() {
        return new ArrayList<>();
    }

    public int i() {
        return this.f28886a;
    }

    int j(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof c) {
            return 1;
        }
        if (obj instanceof l0) {
            return 2;
        }
        return -1;
    }

    public boolean k() {
        for (int i10 = 0; i10 < this.f28886a; i10++) {
            if (this.f28889d[i10] != null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l(int i10) {
        return this.f28888c[i10];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean m(int i10, int i11) {
        int i12;
        if (i10 >= 0 && (i12 = i11 + i10) <= this.f28886a) {
            int i13 = i10;
            while (i13 < i12) {
                boolean[] zArr = this.f28888c;
                if (zArr[i13]) {
                    while (i13 >= i10) {
                        this.f28888c[i13] = false;
                        i13--;
                    }
                    return false;
                }
                zArr[i13] = true;
                i13++;
            }
            return true;
        }
        throw new IndexOutOfBoundsException(p003if.a.a("reserve.incorrect.column.size"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(m0 m0Var, int i10) {
        boolean[] zArr = this.f28888c;
        if (!zArr[i10]) {
            this.f28889d[i10] = m0Var;
            if (m0Var != null) {
                zArr[i10] = true;
                return;
            }
            return;
        }
        throw new IllegalArgumentException(p003if.a.a("setelement.position.already.taken"));
    }

    @Override // com.lowagie.text.j
    public int type() {
        return 21;
    }
}
