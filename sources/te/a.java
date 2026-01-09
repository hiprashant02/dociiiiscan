package te;

import com.google.zxing.DecodeHintType;
import com.google.zxing.j;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
/* compiled from: Detector.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f53054a = {0, 4, 1, 5};

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f53055b = {6, 2, 7, 3};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f53056c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f53057d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    private static void a(j[] jVarArr, j[] jVarArr2, int[] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            jVarArr[iArr[i10]] = jVarArr2[i10];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
        if (r4 == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        r3 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        if (r3.hasNext() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        r4 = (com.google.zxing.j[]) r3.next();
        r7 = r4[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        if (r7 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        r2 = (int) java.lang.Math.max(r2, r7.d());
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
        r4 = r4[3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
        if (r4 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        r2 = java.lang.Math.max(r2, (int) r4.d());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.List<com.google.zxing.j[]> b(boolean r8, he.b r9) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = r1
            r3 = r2
        L8:
            r4 = r3
        L9:
            int r5 = r9.i()
            if (r2 >= r5) goto L77
            com.google.zxing.j[] r3 = f(r9, r2, r3)
            r5 = r3[r1]
            r6 = 1
            if (r5 != 0) goto L4f
            r5 = 3
            r7 = r3[r5]
            if (r7 != 0) goto L4f
            if (r4 == 0) goto L77
            java.util.Iterator r3 = r0.iterator()
        L23:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4b
            java.lang.Object r4 = r3.next()
            com.google.zxing.j[] r4 = (com.google.zxing.j[]) r4
            r7 = r4[r6]
            if (r7 == 0) goto L3d
            float r2 = (float) r2
            float r7 = r7.d()
            float r2 = java.lang.Math.max(r2, r7)
            int r2 = (int) r2
        L3d:
            r4 = r4[r5]
            if (r4 == 0) goto L23
            float r4 = r4.d()
            int r4 = (int) r4
            int r2 = java.lang.Math.max(r2, r4)
            goto L23
        L4b:
            int r2 = r2 + 5
            r3 = r1
            goto L8
        L4f:
            r0.add(r3)
            if (r8 == 0) goto L77
            r2 = 2
            r4 = r3[r2]
            if (r4 == 0) goto L65
            float r4 = r4.c()
            int r4 = (int) r4
            r2 = r3[r2]
            float r2 = r2.d()
            goto L73
        L65:
            r2 = 4
            r4 = r3[r2]
            float r4 = r4.c()
            int r4 = (int) r4
            r2 = r3[r2]
            float r2 = r2.d()
        L73:
            int r2 = (int) r2
            r3 = r4
            r4 = r6
            goto L9
        L77:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: te.a.b(boolean, he.b):java.util.List");
    }

    public static b c(com.google.zxing.b bVar, Map<DecodeHintType, ?> map, boolean z10) {
        he.b a10 = bVar.a();
        List<j[]> b10 = b(z10, a10);
        if (b10.isEmpty()) {
            a10 = a10.clone();
            a10.m();
            b10 = b(z10, a10);
        }
        return new b(a10, b10);
    }

    private static int[] d(he.b bVar, int i10, int i11, int i12, boolean z10, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i13 = 0;
        while (bVar.e(i10, i11) && i10 > 0) {
            int i14 = i13 + 1;
            if (i13 >= 3) {
                break;
            }
            i10--;
            i13 = i14;
        }
        int length = iArr.length;
        boolean z11 = z10;
        int i15 = 0;
        int i16 = i10;
        while (i10 < i12) {
            if (bVar.e(i10, i11) != z11) {
                iArr2[i15] = iArr2[i15] + 1;
            } else {
                if (i15 == length - 1) {
                    if (g(iArr2, iArr, 0.8f) < 0.42f) {
                        return new int[]{i16, i10};
                    }
                    i16 += iArr2[0] + iArr2[1];
                    int i17 = i15 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i17);
                    iArr2[i17] = 0;
                    iArr2[i15] = 0;
                    i15--;
                } else {
                    i15++;
                }
                iArr2[i15] = 1;
                z11 = !z11;
            }
            i10++;
        }
        if (i15 != length - 1 || g(iArr2, iArr, 0.8f) >= 0.42f) {
            return null;
        }
        return new int[]{i16, i10 - 1};
    }

    private static j[] e(he.b bVar, int i10, int i11, int i12, int i13, int[] iArr) {
        boolean z10;
        int i14;
        int i15;
        int i16;
        j[] jVarArr = new j[4];
        int[] iArr2 = new int[iArr.length];
        int i17 = i12;
        while (true) {
            if (i17 < i10) {
                int[] d10 = d(bVar, i13, i17, i11, false, iArr, iArr2);
                if (d10 != null) {
                    int i18 = i17;
                    int[] iArr3 = d10;
                    int i19 = i18;
                    while (true) {
                        if (i19 > 0) {
                            int i20 = i19 - 1;
                            int[] d11 = d(bVar, i13, i20, i11, false, iArr, iArr2);
                            if (d11 != null) {
                                iArr3 = d11;
                                i19 = i20;
                            } else {
                                i16 = i20 + 1;
                                break;
                            }
                        } else {
                            i16 = i19;
                            break;
                        }
                    }
                    float f10 = i16;
                    jVarArr[0] = new j(iArr3[0], f10);
                    jVarArr[1] = new j(iArr3[1], f10);
                    z10 = true;
                    i17 = i16;
                } else {
                    i17 += 5;
                }
            } else {
                z10 = false;
                break;
            }
        }
        int i21 = i17 + 1;
        if (z10) {
            int[] iArr4 = {(int) jVarArr[0].c(), (int) jVarArr[1].c()};
            int i22 = i21;
            int i23 = 0;
            while (true) {
                if (i22 < i10) {
                    i14 = i23;
                    i15 = i22;
                    int[] d12 = d(bVar, iArr4[0], i22, i11, false, iArr, iArr2);
                    if (d12 != null && Math.abs(iArr4[0] - d12[0]) < 5 && Math.abs(iArr4[1] - d12[1]) < 5) {
                        iArr4 = d12;
                        i23 = 0;
                    } else if (i14 > 25) {
                        break;
                    } else {
                        i23 = i14 + 1;
                    }
                    i22 = i15 + 1;
                } else {
                    i14 = i23;
                    i15 = i22;
                    break;
                }
            }
            i21 = i15 - (i14 + 1);
            float f11 = i21;
            jVarArr[2] = new j(iArr4[0], f11);
            jVarArr[3] = new j(iArr4[1], f11);
        }
        if (i21 - i17 < 10) {
            Arrays.fill(jVarArr, (Object) null);
        }
        return jVarArr;
    }

    private static j[] f(he.b bVar, int i10, int i11) {
        int i12 = bVar.i();
        int l10 = bVar.l();
        j[] jVarArr = new j[8];
        a(jVarArr, e(bVar, i12, l10, i10, i11, f53056c), f53054a);
        j jVar = jVarArr[4];
        if (jVar != null) {
            i11 = (int) jVar.c();
            i10 = (int) jVarArr[4].d();
        }
        a(jVarArr, e(bVar, i12, l10, i10, i11, f53057d), f53055b);
        return jVarArr;
    }

    private static float g(int[] iArr, int[] iArr2, float f10) {
        float f11;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f12 = i10;
        float f13 = f12 / i11;
        float f14 = f10 * f13;
        float f15 = 0.0f;
        for (int i13 = 0; i13 < length; i13++) {
            float f16 = iArr2[i13] * f13;
            float f17 = iArr[i13];
            if (f17 > f16) {
                f11 = f17 - f16;
            } else {
                f11 = f16 - f17;
            }
            if (f11 > f14) {
                return Float.POSITIVE_INFINITY;
            }
            f15 += f11;
        }
        return f15 / f12;
    }
}
