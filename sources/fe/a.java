package fe;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.j;
import he.b;
import he.h;
import je.c;
/* compiled from: Detector.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f42550g = {3808, 476, 2107, 1799};

    /* renamed from: a  reason: collision with root package name */
    private final b f42551a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f42552b;

    /* renamed from: c  reason: collision with root package name */
    private int f42553c;

    /* renamed from: d  reason: collision with root package name */
    private int f42554d;

    /* renamed from: e  reason: collision with root package name */
    private int f42555e;

    /* renamed from: f  reason: collision with root package name */
    private int f42556f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Detector.java */
    /* renamed from: fe.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0535a {

        /* renamed from: a  reason: collision with root package name */
        private final int f42557a;

        /* renamed from: b  reason: collision with root package name */
        private final int f42558b;

        C0535a(int i10, int i11) {
            this.f42557a = i10;
            this.f42558b = i11;
        }

        int a() {
            return this.f42557a;
        }

        int b() {
            return this.f42558b;
        }

        j c() {
            return new j(a(), b());
        }

        public String toString() {
            return "<" + this.f42557a + ' ' + this.f42558b + '>';
        }
    }

    public a(b bVar) {
        this.f42551a = bVar;
    }

    private static float b(j jVar, j jVar2) {
        return ie.a.a(jVar.c(), jVar.d(), jVar2.c(), jVar2.d());
    }

    private static float c(C0535a c0535a, C0535a c0535a2) {
        return ie.a.b(c0535a.a(), c0535a.b(), c0535a2.a(), c0535a2.b());
    }

    private static j[] d(j[] jVarArr, int i10, int i11) {
        float f10 = i11 / (i10 * 2.0f);
        float c10 = jVarArr[0].c() - jVarArr[2].c();
        float d10 = jVarArr[0].d() - jVarArr[2].d();
        float c11 = (jVarArr[0].c() + jVarArr[2].c()) / 2.0f;
        float d11 = (jVarArr[0].d() + jVarArr[2].d()) / 2.0f;
        float f11 = c10 * f10;
        float f12 = d10 * f10;
        j jVar = new j(c11 + f11, d11 + f12);
        j jVar2 = new j(c11 - f11, d11 - f12);
        float c12 = jVarArr[1].c() - jVarArr[3].c();
        float d12 = jVarArr[1].d() - jVarArr[3].d();
        float c13 = (jVarArr[1].c() + jVarArr[3].c()) / 2.0f;
        float d13 = (jVarArr[1].d() + jVarArr[3].d()) / 2.0f;
        float f13 = c12 * f10;
        float f14 = f10 * d12;
        return new j[]{jVar, new j(c13 + f13, d13 + f14), jVar2, new j(c13 - f13, d13 - f14)};
    }

    private void e(j[] jVarArr) {
        long j10;
        long j11;
        if (o(jVarArr[0]) && o(jVarArr[1]) && o(jVarArr[2]) && o(jVarArr[3])) {
            int i10 = this.f42555e * 2;
            int[] iArr = {r(jVarArr[0], jVarArr[1], i10), r(jVarArr[1], jVarArr[2], i10), r(jVarArr[2], jVarArr[3], i10), r(jVarArr[3], jVarArr[0], i10)};
            this.f42556f = m(iArr, i10);
            long j12 = 0;
            for (int i11 = 0; i11 < 4; i11++) {
                int i12 = iArr[(this.f42556f + i11) % 4];
                if (this.f42552b) {
                    j10 = j12 << 7;
                    j11 = (i12 >> 1) & 127;
                } else {
                    j10 = j12 << 10;
                    j11 = ((i12 >> 2) & 992) + ((i12 >> 1) & 31);
                }
                j12 = j10 + j11;
            }
            int h10 = h(j12, this.f42552b);
            if (this.f42552b) {
                this.f42553c = (h10 >> 6) + 1;
                this.f42554d = (h10 & 63) + 1;
                return;
            }
            this.f42553c = (h10 >> 11) + 1;
            this.f42554d = (h10 & 2047) + 1;
            return;
        }
        throw NotFoundException.a();
    }

    private j[] f(C0535a c0535a) {
        boolean z10;
        this.f42555e = 1;
        C0535a c0535a2 = c0535a;
        C0535a c0535a3 = c0535a2;
        C0535a c0535a4 = c0535a3;
        boolean z11 = true;
        while (this.f42555e < 9) {
            C0535a j10 = j(c0535a, z11, 1, -1);
            C0535a j11 = j(c0535a2, z11, 1, 1);
            C0535a j12 = j(c0535a3, z11, -1, 1);
            C0535a j13 = j(c0535a4, z11, -1, -1);
            if (this.f42555e > 2) {
                double c10 = (c(j13, j10) * this.f42555e) / (c(c0535a4, c0535a) * (this.f42555e + 2));
                if (c10 < 0.75d || c10 > 1.25d || !p(j10, j11, j12, j13)) {
                    break;
                }
            }
            z11 = !z11;
            this.f42555e++;
            c0535a4 = j13;
            c0535a = j10;
            c0535a2 = j11;
            c0535a3 = j12;
        }
        int i10 = this.f42555e;
        if (i10 != 5 && i10 != 7) {
            throw NotFoundException.a();
        }
        if (i10 == 5) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f42552b = z10;
        j[] jVarArr = {new j(c0535a.a() + 0.5f, c0535a.b() - 0.5f), new j(c0535a2.a() + 0.5f, c0535a2.b() + 0.5f), new j(c0535a3.a() - 0.5f, c0535a3.b() + 0.5f), new j(c0535a4.a() - 0.5f, c0535a4.b() - 0.5f)};
        int i11 = this.f42555e;
        return d(jVarArr, (i11 * 2) - 3, i11 * 2);
    }

    private int g(C0535a c0535a, C0535a c0535a2) {
        float c10 = c(c0535a, c0535a2);
        float a10 = (c0535a2.a() - c0535a.a()) / c10;
        float b10 = (c0535a2.b() - c0535a.b()) / c10;
        float a11 = c0535a.a();
        float b11 = c0535a.b();
        boolean e10 = this.f42551a.e(c0535a.a(), c0535a.b());
        int ceil = (int) Math.ceil(c10);
        boolean z10 = false;
        int i10 = 0;
        for (int i11 = 0; i11 < ceil; i11++) {
            a11 += a10;
            b11 += b10;
            if (this.f42551a.e(ie.a.c(a11), ie.a.c(b11)) != e10) {
                i10++;
            }
        }
        float f10 = i10 / c10;
        if (f10 > 0.1f && f10 < 0.9f) {
            return 0;
        }
        if (f10 <= 0.1f) {
            z10 = true;
        }
        if (z10 == e10) {
            return 1;
        }
        return -1;
    }

    private static int h(long j10, boolean z10) {
        int i10;
        int i11;
        if (z10) {
            i10 = 7;
            i11 = 2;
        } else {
            i10 = 10;
            i11 = 4;
        }
        int i12 = i10 - i11;
        int[] iArr = new int[i10];
        for (int i13 = i10 - 1; i13 >= 0; i13--) {
            iArr[i13] = ((int) j10) & 15;
            j10 >>= 4;
        }
        try {
            new c(je.a.f47133k).a(iArr, i12);
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                i14 = (i14 << 4) + iArr[i15];
            }
            return i14;
        } catch (ReedSolomonException unused) {
            throw NotFoundException.a();
        }
    }

    private int i() {
        if (this.f42552b) {
            return (this.f42553c * 4) + 11;
        }
        int i10 = this.f42553c;
        if (i10 <= 4) {
            return (i10 * 4) + 15;
        }
        return (i10 * 4) + ((((i10 - 4) / 8) + 1) * 2) + 15;
    }

    private C0535a j(C0535a c0535a, boolean z10, int i10, int i11) {
        int a10 = c0535a.a() + i10;
        int b10 = c0535a.b();
        while (true) {
            b10 += i11;
            if (!n(a10, b10) || this.f42551a.e(a10, b10) != z10) {
                break;
            }
            a10 += i10;
        }
        int i12 = a10 - i10;
        int i13 = b10 - i11;
        while (n(i12, i13) && this.f42551a.e(i12, i13) == z10) {
            i12 += i10;
        }
        int i14 = i12 - i10;
        while (n(i14, i13) && this.f42551a.e(i14, i13) == z10) {
            i13 += i11;
        }
        return new C0535a(i14, i13 - i11);
    }

    private C0535a k() {
        j c10;
        j jVar;
        j jVar2;
        j jVar3;
        j c11;
        j c12;
        j c13;
        j c14;
        try {
            j[] c15 = new ie.b(this.f42551a).c();
            jVar2 = c15[0];
            jVar3 = c15[1];
            jVar = c15[2];
            c10 = c15[3];
        } catch (NotFoundException unused) {
            int l10 = this.f42551a.l() / 2;
            int i10 = this.f42551a.i() / 2;
            int i11 = l10 + 7;
            int i12 = i10 - 7;
            j c16 = j(new C0535a(i11, i12), false, 1, -1).c();
            int i13 = i10 + 7;
            j c17 = j(new C0535a(i11, i13), false, 1, 1).c();
            int i14 = l10 - 7;
            j c18 = j(new C0535a(i14, i13), false, -1, 1).c();
            c10 = j(new C0535a(i14, i12), false, -1, -1).c();
            jVar = c18;
            jVar2 = c16;
            jVar3 = c17;
        }
        int c19 = ie.a.c((((jVar2.c() + c10.c()) + jVar3.c()) + jVar.c()) / 4.0f);
        int c20 = ie.a.c((((jVar2.d() + c10.d()) + jVar3.d()) + jVar.d()) / 4.0f);
        try {
            j[] c21 = new ie.b(this.f42551a, 15, c19, c20).c();
            c11 = c21[0];
            c12 = c21[1];
            c13 = c21[2];
            c14 = c21[3];
        } catch (NotFoundException unused2) {
            int i15 = c19 + 7;
            int i16 = c20 - 7;
            c11 = j(new C0535a(i15, i16), false, 1, -1).c();
            int i17 = c20 + 7;
            c12 = j(new C0535a(i15, i17), false, 1, 1).c();
            int i18 = c19 - 7;
            c13 = j(new C0535a(i18, i17), false, -1, 1).c();
            c14 = j(new C0535a(i18, i16), false, -1, -1).c();
        }
        return new C0535a(ie.a.c((((c11.c() + c14.c()) + c12.c()) + c13.c()) / 4.0f), ie.a.c((((c11.d() + c14.d()) + c12.d()) + c13.d()) / 4.0f));
    }

    private j[] l(j[] jVarArr) {
        return d(jVarArr, this.f42555e * 2, i());
    }

    private static int m(int[] iArr, int i10) {
        int i11 = 0;
        for (int i12 : iArr) {
            i11 = (i11 << 3) + ((i12 >> (i10 - 2)) << 1) + (i12 & 1);
        }
        int i13 = ((i11 & 1) << 11) + (i11 >> 1);
        for (int i14 = 0; i14 < 4; i14++) {
            if (Integer.bitCount(f42550g[i14] ^ i13) <= 2) {
                return i14;
            }
        }
        throw NotFoundException.a();
    }

    private boolean n(int i10, int i11) {
        if (i10 >= 0 && i10 < this.f42551a.l() && i11 > 0 && i11 < this.f42551a.i()) {
            return true;
        }
        return false;
    }

    private boolean o(j jVar) {
        return n(ie.a.c(jVar.c()), ie.a.c(jVar.d()));
    }

    private boolean p(C0535a c0535a, C0535a c0535a2, C0535a c0535a3, C0535a c0535a4) {
        C0535a c0535a5 = new C0535a(c0535a.a() - 3, c0535a.b() + 3);
        C0535a c0535a6 = new C0535a(c0535a2.a() - 3, c0535a2.b() - 3);
        C0535a c0535a7 = new C0535a(c0535a3.a() + 3, c0535a3.b() - 3);
        C0535a c0535a8 = new C0535a(c0535a4.a() + 3, c0535a4.b() + 3);
        int g10 = g(c0535a8, c0535a5);
        if (g10 == 0 || g(c0535a5, c0535a6) != g10 || g(c0535a6, c0535a7) != g10 || g(c0535a7, c0535a8) != g10) {
            return false;
        }
        return true;
    }

    private b q(b bVar, j jVar, j jVar2, j jVar3, j jVar4) {
        h b10 = h.b();
        int i10 = i();
        float f10 = i10 / 2.0f;
        int i11 = this.f42555e;
        float f11 = f10 - i11;
        float f12 = f10 + i11;
        return b10.c(bVar, i10, i10, f11, f11, f12, f11, f12, f12, f11, f12, jVar.c(), jVar.d(), jVar2.c(), jVar2.d(), jVar3.c(), jVar3.d(), jVar4.c(), jVar4.d());
    }

    private int r(j jVar, j jVar2, int i10) {
        float b10 = b(jVar, jVar2);
        float f10 = b10 / i10;
        float c10 = jVar.c();
        float d10 = jVar.d();
        float c11 = ((jVar2.c() - jVar.c()) * f10) / b10;
        float d11 = (f10 * (jVar2.d() - jVar.d())) / b10;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            float f11 = i12;
            if (this.f42551a.e(ie.a.c((f11 * c11) + c10), ie.a.c((f11 * d11) + d10))) {
                i11 |= 1 << ((i10 - i12) - 1);
            }
        }
        return i11;
    }

    public ee.a a(boolean z10) {
        j[] f10 = f(k());
        if (z10) {
            j jVar = f10[0];
            f10[0] = f10[2];
            f10[2] = jVar;
        }
        e(f10);
        b bVar = this.f42551a;
        int i10 = this.f42556f;
        return new ee.a(q(bVar, f10[i10 % 4], f10[(i10 + 1) % 4], f10[(i10 + 2) % 4], f10[(i10 + 3) % 4]), l(f10), this.f42552b, this.f42554d, this.f42553c);
    }
}
