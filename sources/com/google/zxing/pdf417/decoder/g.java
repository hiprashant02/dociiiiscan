package com.google.zxing.pdf417.decoder;

import com.google.zxing.j;
/* compiled from: DetectionResultRowIndicatorColumn.java */
/* loaded from: classes2.dex */
final class g extends f {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f20501c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(c cVar, boolean z10) {
        super(cVar);
        this.f20501c = z10;
    }

    private void h(a aVar) {
        j i10;
        j c10;
        c a10 = a();
        if (this.f20501c) {
            i10 = a10.h();
        } else {
            i10 = a10.i();
        }
        if (this.f20501c) {
            c10 = a10.b();
        } else {
            c10 = a10.c();
        }
        int e10 = e((int) c10.d());
        d[] d10 = d();
        int i11 = -1;
        int i12 = 0;
        int i13 = 1;
        for (int e11 = e((int) i10.d()); e11 < e10; e11++) {
            d dVar = d10[e11];
            if (dVar != null) {
                dVar.j();
                int c11 = dVar.c() - i11;
                if (c11 == 0) {
                    i12++;
                } else {
                    if (c11 == 1) {
                        i13 = Math.max(i13, i12);
                        i11 = dVar.c();
                    } else if (dVar.c() >= aVar.c()) {
                        d10[e11] = null;
                    } else {
                        i11 = dVar.c();
                    }
                    i12 = 1;
                }
            }
        }
    }

    private void l(d[] dVarArr, a aVar) {
        for (int i10 = 0; i10 < dVarArr.length; i10++) {
            d dVar = dVarArr[i10];
            if (dVar != null) {
                int e10 = dVar.e() % 30;
                int c10 = dVar.c();
                if (c10 > aVar.c()) {
                    dVarArr[i10] = null;
                } else {
                    if (!this.f20501c) {
                        c10 += 2;
                    }
                    int i11 = c10 % 3;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 == 2 && e10 + 1 != aVar.a()) {
                                dVarArr[i10] = null;
                            }
                        } else if (e10 / 3 != aVar.b() || e10 % 3 != aVar.d()) {
                            dVarArr[i10] = null;
                        }
                    } else if ((e10 * 3) + 1 != aVar.e()) {
                        dVarArr[i10] = null;
                    }
                }
            }
        }
    }

    private void m() {
        d[] d10;
        for (d dVar : d()) {
            if (dVar != null) {
                dVar.j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(a aVar) {
        j i10;
        j c10;
        boolean z10;
        d[] d10 = d();
        m();
        l(d10, aVar);
        c a10 = a();
        if (this.f20501c) {
            i10 = a10.h();
        } else {
            i10 = a10.i();
        }
        if (this.f20501c) {
            c10 = a10.b();
        } else {
            c10 = a10.c();
        }
        int e10 = e((int) c10.d());
        int i11 = -1;
        int i12 = 0;
        int i13 = 1;
        for (int e11 = e((int) i10.d()); e11 < e10; e11++) {
            d dVar = d10[e11];
            if (dVar != null) {
                int c11 = dVar.c() - i11;
                if (c11 == 0) {
                    i12++;
                } else {
                    if (c11 == 1) {
                        i13 = Math.max(i13, i12);
                        i11 = dVar.c();
                    } else if (c11 >= 0 && dVar.c() < aVar.c() && c11 <= e11) {
                        if (i13 > 2) {
                            c11 *= i13 - 2;
                        }
                        if (c11 >= e11) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        for (int i14 = 1; i14 <= c11 && !z10; i14++) {
                            if (d10[e11 - i14] != null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        }
                        if (z10) {
                            d10[e11] = null;
                        } else {
                            i11 = dVar.c();
                        }
                    } else {
                        d10[e11] = null;
                    }
                    i12 = 1;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a i() {
        d[] d10 = d();
        b bVar = new b();
        b bVar2 = new b();
        b bVar3 = new b();
        b bVar4 = new b();
        for (d dVar : d10) {
            if (dVar != null) {
                dVar.j();
                int e10 = dVar.e() % 30;
                int c10 = dVar.c();
                if (!this.f20501c) {
                    c10 += 2;
                }
                int i10 = c10 % 3;
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            bVar.b(e10 + 1);
                        }
                    } else {
                        bVar4.b(e10 / 3);
                        bVar3.b(e10 % 3);
                    }
                } else {
                    bVar2.b((e10 * 3) + 1);
                }
            }
        }
        if (bVar.a().length != 0 && bVar2.a().length != 0 && bVar3.a().length != 0 && bVar4.a().length != 0 && bVar.a()[0] > 0 && bVar2.a()[0] + bVar3.a()[0] >= 3 && bVar2.a()[0] + bVar3.a()[0] <= 90) {
            a aVar = new a(bVar.a()[0], bVar2.a()[0], bVar3.a()[0], bVar4.a()[0]);
            l(d10, aVar);
            return aVar;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] j() {
        d[] d10;
        int c10;
        a i10 = i();
        if (i10 == null) {
            return null;
        }
        h(i10);
        int c11 = i10.c();
        int[] iArr = new int[c11];
        for (d dVar : d()) {
            if (dVar != null && (c10 = dVar.c()) < c11) {
                iArr[c10] = iArr[c10] + 1;
            }
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean k() {
        return this.f20501c;
    }

    @Override // com.google.zxing.pdf417.decoder.f
    public String toString() {
        return "IsLeft: " + this.f20501c + '\n' + super.toString();
    }
}
