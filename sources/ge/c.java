package ge;
/* compiled from: Encoder.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f43765a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private static int[] a(he.a aVar, int i10, int i11) {
        int i12;
        int[] iArr = new int[i11];
        int l10 = aVar.l() / i10;
        for (int i13 = 0; i13 < l10; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 < i10; i15++) {
                if (aVar.h((i13 * i10) + i15)) {
                    i12 = 1 << ((i10 - i15) - 1);
                } else {
                    i12 = 0;
                }
                i14 |= i12;
            }
            iArr[i13] = i14;
        }
        return iArr;
    }

    private static void b(he.b bVar, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12 += 2) {
            int i13 = i10 - i12;
            int i14 = i13;
            while (true) {
                int i15 = i10 + i12;
                if (i14 <= i15) {
                    bVar.o(i14, i13);
                    bVar.o(i14, i15);
                    bVar.o(i13, i14);
                    bVar.o(i15, i14);
                    i14++;
                }
            }
        }
        int i16 = i10 - i11;
        bVar.o(i16, i16);
        int i17 = i16 + 1;
        bVar.o(i17, i16);
        bVar.o(i16, i17);
        int i18 = i10 + i11;
        bVar.o(i18, i16);
        bVar.o(i18, i17);
        bVar.o(i18, i18 - 1);
    }

    private static void c(he.b bVar, boolean z10, int i10, he.a aVar) {
        int i11 = i10 / 2;
        int i12 = 0;
        if (z10) {
            while (i12 < 7) {
                int i13 = (i11 - 3) + i12;
                if (aVar.h(i12)) {
                    bVar.o(i13, i11 - 5);
                }
                if (aVar.h(i12 + 7)) {
                    bVar.o(i11 + 5, i13);
                }
                if (aVar.h(20 - i12)) {
                    bVar.o(i13, i11 + 5);
                }
                if (aVar.h(27 - i12)) {
                    bVar.o(i11 - 5, i13);
                }
                i12++;
            }
            return;
        }
        while (i12 < 10) {
            int i14 = (i11 - 5) + i12 + (i12 / 5);
            if (aVar.h(i12)) {
                bVar.o(i14, i11 - 7);
            }
            if (aVar.h(i12 + 10)) {
                bVar.o(i11 + 7, i14);
            }
            if (aVar.h(29 - i12)) {
                bVar.o(i14, i11 + 7);
            }
            if (aVar.h(39 - i12)) {
                bVar.o(i11 - 7, i14);
            }
            i12++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a d(byte[] bArr, int i10, int i11) {
        boolean z10;
        int i12;
        he.a aVar;
        int i13;
        boolean z11;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        he.a a10 = new d(bArr).a();
        int i19 = 11;
        int l10 = ((a10.l() * i10) / 100) + 11;
        int l11 = a10.l() + l10;
        int i20 = 32;
        int i21 = 0;
        int i22 = 1;
        if (i11 != 0) {
            if (i11 < 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            i14 = Math.abs(i11);
            if (z11) {
                i20 = 4;
            }
            if (i14 <= i20) {
                i15 = i(i14, z11);
                i13 = f43765a[i14];
                int i23 = i15 - (i15 % i13);
                aVar = h(a10, i13);
                if (aVar.l() + l10 <= i23) {
                    if (z11 && aVar.l() > (i13 << 6)) {
                        throw new IllegalArgumentException("Data to large for user specified layer");
                    }
                } else {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            } else {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i11)));
            }
        } else {
            he.a aVar2 = null;
            int i24 = 0;
            int i25 = 0;
            while (i24 <= 32) {
                if (i24 <= 3) {
                    z10 = i22;
                } else {
                    z10 = i21;
                }
                if (z10) {
                    i12 = i24 + 1;
                } else {
                    i12 = i24;
                }
                int i26 = i(i12, z10);
                if (l11 <= i26) {
                    if (aVar2 == null || i25 != f43765a[i12]) {
                        int i27 = f43765a[i12];
                        i25 = i27;
                        aVar2 = h(a10, i27);
                    }
                    int i28 = i26 - (i26 % i25);
                    if ((!z10 || aVar2.l() <= (i25 << 6)) && aVar2.l() + l10 <= i28) {
                        aVar = aVar2;
                        i13 = i25;
                        z11 = z10;
                        i14 = i12;
                        i15 = i26;
                        i21 = i21;
                    }
                }
                i24++;
                i22 = i22;
                i21 = 0;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        he.a e10 = e(aVar, i15, i13);
        int l12 = aVar.l() / i13;
        he.a f10 = f(z11, i14, l12);
        if (!z11) {
            i19 = 14;
        }
        int i29 = i19 + (i14 << 2);
        int[] iArr = new int[i29];
        int i30 = 2;
        if (z11) {
            for (int i31 = i21; i31 < i29; i31++) {
                iArr[i31] = i31;
            }
            i16 = i29;
        } else {
            int i32 = i29 / 2;
            i16 = i29 + 1 + (((i32 - 1) / 15) * 2);
            int i33 = i16 / 2;
            for (int i34 = i21; i34 < i32; i34++) {
                iArr[(i32 - i34) - i22] = (i33 - i17) - 1;
                iArr[i32 + i34] = (i34 / 15) + i34 + i33 + i22;
            }
        }
        he.b bVar = new he.b(i16);
        int i35 = i21;
        int i36 = i35;
        while (i35 < i14) {
            int i37 = (i14 - i35) << i30;
            if (z11) {
                i18 = 9;
            } else {
                i18 = 12;
            }
            int i38 = i37 + i18;
            int i39 = i21;
            while (i39 < i38) {
                int i40 = i39 << 1;
                while (i21 < i30) {
                    if (e10.h(i36 + i40 + i21)) {
                        int i41 = i35 << 1;
                        bVar.o(iArr[i41 + i21], iArr[i41 + i39]);
                    }
                    if (e10.h((i38 << 1) + i36 + i40 + i21)) {
                        int i42 = i35 << 1;
                        bVar.o(iArr[i42 + i39], iArr[((i29 - 1) - i42) - i21]);
                    }
                    if (e10.h((i38 << 2) + i36 + i40 + i21)) {
                        int i43 = (i29 - 1) - (i35 << 1);
                        bVar.o(iArr[i43 - i21], iArr[i43 - i39]);
                    }
                    if (e10.h((i38 * 6) + i36 + i40 + i21)) {
                        int i44 = i35 << 1;
                        bVar.o(iArr[((i29 - 1) - i44) - i39], iArr[i44 + i21]);
                    }
                    i21++;
                    i30 = 2;
                }
                i39++;
                i21 = 0;
                i30 = 2;
            }
            i36 += i38 << 3;
            i35++;
            i21 = 0;
            i30 = 2;
        }
        c(bVar, z11, i16, f10);
        if (z11) {
            b(bVar, i16 / 2, 5);
        } else {
            int i45 = i16 / 2;
            b(bVar, i45, 7);
            int i46 = 0;
            int i47 = 0;
            while (i47 < (i29 / 2) - 1) {
                for (int i48 = i45 & 1; i48 < i16; i48 += 2) {
                    int i49 = i45 - i46;
                    bVar.o(i49, i48);
                    int i50 = i45 + i46;
                    bVar.o(i50, i48);
                    bVar.o(i48, i49);
                    bVar.o(i48, i50);
                }
                i47 += 15;
                i46 += 16;
            }
        }
        a aVar3 = new a();
        aVar3.c(z11);
        aVar3.f(i16);
        aVar3.d(i14);
        aVar3.b(l12);
        aVar3.e(bVar);
        return aVar3;
    }

    private static he.a e(he.a aVar, int i10, int i11) {
        je.d dVar = new je.d(g(i11));
        int i12 = i10 / i11;
        int[] a10 = a(aVar, i11, i12);
        dVar.b(a10, i12 - (aVar.l() / i11));
        he.a aVar2 = new he.a();
        aVar2.c(0, i10 % i11);
        for (int i13 : a10) {
            aVar2.c(i13, i11);
        }
        return aVar2;
    }

    static he.a f(boolean z10, int i10, int i11) {
        he.a aVar = new he.a();
        if (z10) {
            aVar.c(i10 - 1, 2);
            aVar.c(i11 - 1, 6);
            return e(aVar, 28, 4);
        }
        aVar.c(i10 - 1, 5);
        aVar.c(i11 - 1, 11);
        return e(aVar, 40, 4);
    }

    private static je.a g(int i10) {
        if (i10 != 4) {
            if (i10 != 6) {
                if (i10 != 8) {
                    if (i10 != 10) {
                        if (i10 == 12) {
                            return je.a.f47130h;
                        }
                        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i10)));
                    }
                    return je.a.f47131i;
                }
                return je.a.f47136n;
            }
            return je.a.f47132j;
        }
        return je.a.f47133k;
    }

    static he.a h(he.a aVar, int i10) {
        he.a aVar2 = new he.a();
        int l10 = aVar.l();
        int i11 = (1 << i10) - 2;
        int i12 = 0;
        while (i12 < l10) {
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                int i15 = i12 + i14;
                if (i15 >= l10 || aVar.h(i15)) {
                    i13 |= 1 << ((i10 - 1) - i14);
                }
            }
            int i16 = i13 & i11;
            if (i16 == i11) {
                aVar2.c(i16, i10);
            } else if (i16 == 0) {
                aVar2.c(i13 | 1, i10);
            } else {
                aVar2.c(i13, i10);
                i12 += i10;
            }
            i12--;
            i12 += i10;
        }
        return aVar2;
    }

    private static int i(int i10, boolean z10) {
        int i11;
        if (z10) {
            i11 = 88;
        } else {
            i11 = 112;
        }
        return (i11 + (i10 << 4)) * i10;
    }
}
