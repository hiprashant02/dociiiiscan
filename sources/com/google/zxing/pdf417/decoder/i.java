package com.google.zxing.pdf417.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.j;
import java.lang.reflect.Array;
import java.util.ArrayList;
/* compiled from: PDF417ScanningDecoder.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private static final se.a f20503a = new se.a();

    private static c a(g gVar) {
        int[] j10;
        if (gVar == null || (j10 = gVar.j()) == null) {
            return null;
        }
        int p10 = p(j10);
        int i10 = 0;
        int i11 = 0;
        for (int i12 : j10) {
            i11 += p10 - i12;
            if (i12 > 0) {
                break;
            }
        }
        d[] d10 = gVar.d();
        for (int i13 = 0; i11 > 0 && d10[i13] == null; i13++) {
            i11--;
        }
        for (int length = j10.length - 1; length >= 0; length--) {
            int i14 = j10[length];
            i10 += p10 - i14;
            if (i14 > 0) {
                break;
            }
        }
        for (int length2 = d10.length - 1; i10 > 0 && d10[length2] == null; length2--) {
            i10--;
        }
        return gVar.a().a(i11, i10, gVar.k());
    }

    private static void b(e eVar, b[][] bVarArr) {
        b bVar = bVarArr[0][1];
        int[] a10 = bVar.a();
        int j10 = (eVar.j() * eVar.l()) - r(eVar.k());
        if (a10.length == 0) {
            if (j10 > 0 && j10 <= 928) {
                bVar.b(j10);
                return;
            }
            throw NotFoundException.a();
        } else if (a10[0] != j10) {
            bVar.b(j10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0022, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0022, code lost:
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int c(he.b r5, int r6, int r7, boolean r8, int r9, int r10) {
        /*
            if (r8 == 0) goto L4
            r0 = -1
            goto L5
        L4:
            r0 = 1
        L5:
            r1 = 0
            r2 = r9
        L7:
            r3 = 2
            if (r1 >= r3) goto L28
        La:
            if (r8 == 0) goto Lf
            if (r2 < r6) goto L22
            goto L11
        Lf:
            if (r2 >= r7) goto L22
        L11:
            boolean r4 = r5.e(r2, r10)
            if (r8 != r4) goto L22
            int r4 = r9 - r2
            int r4 = java.lang.Math.abs(r4)
            if (r4 <= r3) goto L20
            return r9
        L20:
            int r2 = r2 + r0
            goto La
        L22:
            int r0 = -r0
            r8 = r8 ^ 1
            int r1 = r1 + 1
            goto L7
        L28:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.i.c(he.b, int, int, boolean, int, int):int");
    }

    private static boolean d(int i10, int i11, int i12) {
        if (i11 - 2 <= i10 && i10 <= i12 + 2) {
            return true;
        }
        return false;
    }

    private static int e(int[] iArr, int[] iArr2, int i10) {
        if ((iArr2 == null || iArr2.length <= (i10 / 2) + 3) && i10 >= 0 && i10 <= 512) {
            return f20503a.a(iArr, i10, iArr2);
        }
        throw ChecksumException.a();
    }

    private static b[][] f(e eVar) {
        f[] o10;
        d[] d10;
        int c10;
        b[][] bVarArr = (b[][]) Array.newInstance(b.class, eVar.l(), eVar.j() + 2);
        for (b[] bVarArr2 : bVarArr) {
            int i10 = 0;
            while (true) {
                if (i10 < bVarArr2.length) {
                    bVarArr2[i10] = new b();
                    i10++;
                }
            }
        }
        int i11 = 0;
        for (f fVar : eVar.o()) {
            if (fVar != null) {
                for (d dVar : fVar.d()) {
                    if (dVar != null && (c10 = dVar.c()) >= 0 && c10 < bVarArr.length) {
                        bVarArr[c10][i11].b(dVar.e());
                    }
                }
            }
            i11++;
        }
        return bVarArr;
    }

    private static he.d g(e eVar) {
        b[][] f10 = f(eVar);
        b(eVar, f10);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[eVar.l() * eVar.j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i10 = 0; i10 < eVar.l(); i10++) {
            int i11 = 0;
            while (i11 < eVar.j()) {
                int i12 = i11 + 1;
                int[] a10 = f10[i10][i12].a();
                int j10 = (eVar.j() * i10) + i11;
                if (a10.length == 0) {
                    arrayList.add(Integer.valueOf(j10));
                } else if (a10.length == 1) {
                    iArr[j10] = a10[0];
                } else {
                    arrayList3.add(Integer.valueOf(j10));
                    arrayList2.add(a10);
                }
                i11 = i12;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size];
        for (int i13 = 0; i13 < size; i13++) {
            iArr2[i13] = (int[]) arrayList2.get(i13);
        }
        return h(eVar.k(), iArr, re.a.b(arrayList), re.a.b(arrayList3), iArr2);
    }

    private static he.d h(int i10, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i11 = 100;
        while (true) {
            int i12 = i11 - 1;
            if (i11 > 0) {
                for (int i13 = 0; i13 < length; i13++) {
                    iArr[iArr3[i13]] = iArr4[i13][iArr5[i13]];
                }
                try {
                    return j(iArr, i10, iArr2);
                } catch (ChecksumException unused) {
                    if (length != 0) {
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length) {
                                break;
                            }
                            int i15 = iArr5[i14];
                            if (i15 < iArr4[i14].length - 1) {
                                iArr5[i14] = i15 + 1;
                                break;
                            }
                            iArr5[i14] = 0;
                            if (i14 != length - 1) {
                                i14++;
                            } else {
                                throw ChecksumException.a();
                            }
                        }
                        i11 = i12;
                    } else {
                        throw ChecksumException.a();
                    }
                }
            } else {
                throw ChecksumException.a();
            }
        }
    }

    public static he.d i(he.b bVar, j jVar, j jVar2, j jVar3, j jVar4, int i10, int i11) {
        boolean z10;
        int i12;
        f gVar;
        boolean z11;
        int i13;
        int i14;
        int i15;
        int i16;
        g gVar2 = null;
        g gVar3 = null;
        e eVar = null;
        c cVar = new c(bVar, jVar, jVar2, jVar3, jVar4);
        for (int i17 = 0; i17 < 2; i17++) {
            if (jVar != null) {
                gVar2 = s(bVar, cVar, jVar, true, i10, i11);
            }
            if (jVar3 != null) {
                gVar3 = s(bVar, cVar, jVar3, false, i10, i11);
            }
            eVar = v(gVar2, gVar3);
            if (eVar != null) {
                if (i17 == 0 && eVar.m() != null && (eVar.m().g() < cVar.g() || eVar.m().e() > cVar.e())) {
                    cVar = eVar.m();
                } else {
                    eVar.p(cVar);
                    break;
                }
            } else {
                throw NotFoundException.a();
            }
        }
        int j10 = eVar.j() + 1;
        eVar.q(0, gVar2);
        eVar.q(j10, gVar3);
        if (gVar2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i18 = i10;
        int i19 = i11;
        for (int i20 = 1; i20 <= j10; i20++) {
            if (z10) {
                i12 = i20;
            } else {
                i12 = j10 - i20;
            }
            if (eVar.n(i12) == null) {
                if (i12 != 0 && i12 != j10) {
                    gVar = new f(cVar);
                } else {
                    if (i12 == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    gVar = new g(cVar, z11);
                }
                eVar.q(i12, gVar);
                int i21 = -1;
                int g10 = cVar.g();
                int i22 = -1;
                while (g10 <= cVar.e()) {
                    int t10 = t(eVar, i12, g10, z10);
                    if (t10 >= 0 && t10 <= cVar.d()) {
                        i16 = t10;
                    } else if (i22 != i21) {
                        i16 = i22;
                    } else {
                        i13 = i22;
                        i14 = g10;
                        i15 = i21;
                        i22 = i13;
                        g10 = i14 + 1;
                        i21 = i15;
                    }
                    i13 = i22;
                    int i23 = g10;
                    i15 = i21;
                    d k10 = k(bVar, cVar.f(), cVar.d(), z10, i16, i23, i18, i19);
                    i14 = i23;
                    if (k10 != null) {
                        gVar.f(i14, k10);
                        i18 = Math.min(i18, k10.f());
                        i19 = Math.max(i19, k10.f());
                        i22 = i16;
                        g10 = i14 + 1;
                        i21 = i15;
                    }
                    i22 = i13;
                    g10 = i14 + 1;
                    i21 = i15;
                }
            }
        }
        return g(eVar);
    }

    private static he.d j(int[] iArr, int i10, int[] iArr2) {
        if (iArr.length != 0) {
            int i11 = 1 << (i10 + 1);
            int e10 = e(iArr, iArr2, i11);
            w(iArr, i11);
            he.d b10 = DecodedBitStreamParser.b(iArr, String.valueOf(i10));
            b10.k(Integer.valueOf(e10));
            b10.j(Integer.valueOf(iArr2.length));
            return b10;
        }
        throw FormatException.a();
    }

    private static d k(he.b bVar, int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
        int i16;
        int d10;
        int a10;
        int c10 = c(bVar, i10, i11, z10, i12, i13);
        int[] q10 = q(bVar, i10, i11, z10, c10, i13);
        if (q10 == null) {
            return null;
        }
        int d11 = ie.a.d(q10);
        if (z10) {
            i16 = c10 + d11;
        } else {
            for (int i17 = 0; i17 < q10.length / 2; i17++) {
                int i18 = q10[i17];
                q10[i17] = q10[(q10.length - 1) - i17];
                q10[(q10.length - 1) - i17] = i18;
            }
            c10 -= d11;
            i16 = c10;
        }
        if (!d(d11, i14, i15) || (a10 = re.a.a((d10 = h.d(q10)))) == -1) {
            return null;
        }
        return new d(c10, i16, n(d10), a10);
    }

    private static a l(g gVar, g gVar2) {
        a i10;
        a i11;
        if (gVar != null && (i10 = gVar.i()) != null) {
            if (gVar2 != null && (i11 = gVar2.i()) != null && i10.a() != i11.a() && i10.b() != i11.b() && i10.c() != i11.c()) {
                return null;
            }
            return i10;
        } else if (gVar2 == null) {
            return null;
        } else {
            return gVar2.i();
        }
    }

    private static int[] m(int i10) {
        int[] iArr = new int[8];
        int i11 = 0;
        int i12 = 7;
        while (true) {
            int i13 = i10 & 1;
            if (i13 != i11) {
                i12--;
                if (i12 >= 0) {
                    i11 = i13;
                } else {
                    return iArr;
                }
            }
            iArr[i12] = iArr[i12] + 1;
            i10 >>= 1;
        }
    }

    private static int n(int i10) {
        return o(m(i10));
    }

    private static int o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    private static int p(int[] iArr) {
        int i10 = -1;
        for (int i11 : iArr) {
            i10 = Math.max(i10, i11);
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0027 A[EDGE_INSN: B:27:0x0027->B:16:0x0027 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int[] q(he.b r7, int r8, int r9, boolean r10, int r11, int r12) {
        /*
            r0 = 8
            int[] r1 = new int[r0]
            r2 = 1
            if (r10 == 0) goto L9
            r3 = r2
            goto La
        L9:
            r3 = -1
        La:
            r4 = 0
            r5 = r10
        Lc:
            if (r10 == 0) goto L11
            if (r11 >= r9) goto L27
            goto L13
        L11:
            if (r11 < r8) goto L27
        L13:
            if (r4 >= r0) goto L27
            boolean r6 = r7.e(r11, r12)
            if (r6 != r5) goto L22
            r6 = r1[r4]
            int r6 = r6 + r2
            r1[r4] = r6
            int r11 = r11 + r3
            goto Lc
        L22:
            int r4 = r4 + 1
            r5 = r5 ^ 1
            goto Lc
        L27:
            if (r4 == r0) goto L34
            if (r10 == 0) goto L2c
            r8 = r9
        L2c:
            if (r11 != r8) goto L32
            r7 = 7
            if (r4 != r7) goto L32
            goto L34
        L32:
            r7 = 0
            return r7
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.i.q(he.b, int, int, boolean, int, int):int[]");
    }

    private static int r(int i10) {
        return 2 << i10;
    }

    private static g s(he.b bVar, c cVar, j jVar, boolean z10, int i10, int i11) {
        int i12;
        int b10;
        g gVar = new g(cVar, z10);
        for (int i13 = 0; i13 < 2; i13++) {
            if (i13 == 0) {
                i12 = 1;
            } else {
                i12 = -1;
            }
            int i14 = i12;
            int c10 = (int) jVar.c();
            for (int d10 = (int) jVar.d(); d10 <= cVar.e() && d10 >= cVar.g(); d10 += i14) {
                d k10 = k(bVar, 0, bVar.l(), z10, c10, d10, i10, i11);
                if (k10 != null) {
                    gVar.f(d10, k10);
                    if (z10) {
                        b10 = k10.d();
                    } else {
                        b10 = k10.b();
                    }
                    c10 = b10;
                }
            }
        }
        return gVar;
    }

    private static int t(e eVar, int i10, int i11, boolean z10) {
        int i12;
        d dVar;
        d[] d10;
        int d11;
        if (z10) {
            i12 = 1;
        } else {
            i12 = -1;
        }
        int i13 = i10 - i12;
        if (u(eVar, i13)) {
            dVar = eVar.n(i13).b(i11);
        } else {
            dVar = null;
        }
        if (dVar != null) {
            if (z10) {
                return dVar.b();
            }
            return dVar.d();
        }
        d c10 = eVar.n(i10).c(i11);
        if (c10 != null) {
            if (z10) {
                return c10.d();
            }
            return c10.b();
        }
        if (u(eVar, i13)) {
            c10 = eVar.n(i13).c(i11);
        }
        if (c10 != null) {
            if (z10) {
                return c10.b();
            }
            return c10.d();
        }
        int i14 = 0;
        while (true) {
            i10 -= i12;
            if (u(eVar, i10)) {
                for (d dVar2 : eVar.n(i10).d()) {
                    if (dVar2 != null) {
                        if (z10) {
                            d11 = dVar2.b();
                        } else {
                            d11 = dVar2.d();
                        }
                        return d11 + (i12 * i14 * (dVar2.b() - dVar2.d()));
                    }
                }
                i14++;
            } else {
                c m10 = eVar.m();
                if (z10) {
                    return m10.f();
                }
                return m10.d();
            }
        }
    }

    private static boolean u(e eVar, int i10) {
        if (i10 >= 0 && i10 <= eVar.j() + 1) {
            return true;
        }
        return false;
    }

    private static e v(g gVar, g gVar2) {
        a l10;
        if ((gVar == null && gVar2 == null) || (l10 = l(gVar, gVar2)) == null) {
            return null;
        }
        return new e(l10, c.j(a(gVar), a(gVar2)));
    }

    private static void w(int[] iArr, int i10) {
        if (iArr.length >= 4) {
            int i11 = iArr[0];
            if (i11 <= iArr.length) {
                if (i11 == 0) {
                    if (i10 < iArr.length) {
                        iArr[0] = iArr.length - i10;
                        return;
                    }
                    throw FormatException.a();
                }
                return;
            }
            throw FormatException.a();
        }
        throw FormatException.a();
    }
}
