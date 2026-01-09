package ie;

import com.google.zxing.NotFoundException;
import com.google.zxing.j;
/* compiled from: WhiteRectangleDetector.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final he.b f45163a;

    /* renamed from: b  reason: collision with root package name */
    private final int f45164b;

    /* renamed from: c  reason: collision with root package name */
    private final int f45165c;

    /* renamed from: d  reason: collision with root package name */
    private final int f45166d;

    /* renamed from: e  reason: collision with root package name */
    private final int f45167e;

    /* renamed from: f  reason: collision with root package name */
    private final int f45168f;

    /* renamed from: g  reason: collision with root package name */
    private final int f45169g;

    public b(he.b bVar) {
        this(bVar, 10, bVar.l() / 2, bVar.i() / 2);
    }

    private j[] a(j jVar, j jVar2, j jVar3, j jVar4) {
        float c10 = jVar.c();
        float d10 = jVar.d();
        float c11 = jVar2.c();
        float d11 = jVar2.d();
        float c12 = jVar3.c();
        float d12 = jVar3.d();
        float c13 = jVar4.c();
        float d13 = jVar4.d();
        return c10 < ((float) this.f45165c) / 2.0f ? new j[]{new j(c13 - 1.0f, d13 + 1.0f), new j(c11 + 1.0f, d11 + 1.0f), new j(c12 - 1.0f, d12 - 1.0f), new j(c10 + 1.0f, d10 - 1.0f)} : new j[]{new j(c13 + 1.0f, d13 + 1.0f), new j(c11 + 1.0f, d11 - 1.0f), new j(c12 - 1.0f, d12 + 1.0f), new j(c10 - 1.0f, d10 - 1.0f)};
    }

    private boolean b(int i10, int i11, int i12, boolean z10) {
        if (z10) {
            while (i10 <= i11) {
                if (this.f45163a.e(i10, i12)) {
                    return true;
                }
                i10++;
            }
            return false;
        }
        while (i10 <= i11) {
            if (this.f45163a.e(i12, i10)) {
                return true;
            }
            i10++;
        }
        return false;
    }

    private j d(float f10, float f11, float f12, float f13) {
        int c10 = a.c(a.a(f10, f11, f12, f13));
        float f14 = c10;
        float f15 = (f12 - f10) / f14;
        float f16 = (f13 - f11) / f14;
        for (int i10 = 0; i10 < c10; i10++) {
            float f17 = i10;
            int c11 = a.c((f17 * f15) + f10);
            int c12 = a.c((f17 * f16) + f11);
            if (this.f45163a.e(c11, c12)) {
                return new j(c11, c12);
            }
        }
        return null;
    }

    public j[] c() {
        int i10 = this.f45166d;
        int i11 = this.f45167e;
        int i12 = this.f45169g;
        int i13 = this.f45168f;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = true;
        while (z16) {
            boolean z17 = false;
            boolean z18 = true;
            while (true) {
                if ((z18 || !z11) && i11 < this.f45165c) {
                    z18 = b(i12, i13, i11, false);
                    if (z18) {
                        i11++;
                        z11 = true;
                        z17 = true;
                    } else if (!z11) {
                        i11++;
                    }
                }
            }
            if (i11 < this.f45165c) {
                boolean z19 = true;
                while (true) {
                    if ((z19 || !z12) && i13 < this.f45164b) {
                        z19 = b(i10, i11, i13, true);
                        if (z19) {
                            i13++;
                            z12 = true;
                            z17 = true;
                        } else if (!z12) {
                            i13++;
                        }
                    }
                }
                if (i13 < this.f45164b) {
                    boolean z20 = true;
                    while (true) {
                        if ((z20 || !z13) && i10 >= 0) {
                            z20 = b(i12, i13, i10, false);
                            if (z20) {
                                i10--;
                                z13 = true;
                                z17 = true;
                            } else if (!z13) {
                                i10--;
                            }
                        }
                    }
                    if (i10 >= 0) {
                        z16 = z17;
                        boolean z21 = true;
                        while (true) {
                            if ((z21 || !z15) && i12 >= 0) {
                                z21 = b(i10, i11, i12, true);
                                if (z21) {
                                    i12--;
                                    z16 = true;
                                    z15 = true;
                                } else if (!z15) {
                                    i12--;
                                }
                            }
                        }
                        if (i12 >= 0) {
                            if (z16) {
                                z14 = true;
                            }
                        }
                    }
                }
            }
            z10 = true;
            break;
        }
        if (!z10 && z14) {
            int i14 = i11 - i10;
            j jVar = null;
            j jVar2 = null;
            for (int i15 = 1; jVar2 == null && i15 < i14; i15++) {
                jVar2 = d(i10, i13 - i15, i10 + i15, i13);
            }
            if (jVar2 != null) {
                j jVar3 = null;
                for (int i16 = 1; jVar3 == null && i16 < i14; i16++) {
                    jVar3 = d(i10, i12 + i16, i10 + i16, i12);
                }
                if (jVar3 != null) {
                    j jVar4 = null;
                    for (int i17 = 1; jVar4 == null && i17 < i14; i17++) {
                        jVar4 = d(i11, i12 + i17, i11 - i17, i12);
                    }
                    if (jVar4 != null) {
                        for (int i18 = 1; jVar == null && i18 < i14; i18++) {
                            jVar = d(i11, i13 - i18, i11 - i18, i13);
                        }
                        if (jVar != null) {
                            return a(jVar, jVar2, jVar4, jVar3);
                        }
                        throw NotFoundException.a();
                    }
                    throw NotFoundException.a();
                }
                throw NotFoundException.a();
            }
            throw NotFoundException.a();
        }
        throw NotFoundException.a();
    }

    public b(he.b bVar, int i10, int i11, int i12) {
        this.f45163a = bVar;
        int i13 = bVar.i();
        this.f45164b = i13;
        int l10 = bVar.l();
        this.f45165c = l10;
        int i14 = i10 / 2;
        int i15 = i11 - i14;
        this.f45166d = i15;
        int i16 = i11 + i14;
        this.f45167e = i16;
        int i17 = i12 - i14;
        this.f45169g = i17;
        int i18 = i12 + i14;
        this.f45168f = i18;
        if (i17 < 0 || i15 < 0 || i18 >= i13 || i16 >= l10) {
            throw NotFoundException.a();
        }
    }
}
