package pe;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.i;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.oned.q;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: RSS14Reader.java */
/* loaded from: classes2.dex */
public final class e extends a {

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f50262i = {1, 10, 34, 70, 126};

    /* renamed from: j  reason: collision with root package name */
    private static final int[] f50263j = {4, 20, 48, 81};

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f50264k = {0, 161, 961, 2015, 2715};

    /* renamed from: l  reason: collision with root package name */
    private static final int[] f50265l = {0, 336, IronSourceError.ERROR_IS_SHOW_CALLED_DURING_SHOW, 1516};

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f50266m = {8, 6, 4, 3, 1};

    /* renamed from: n  reason: collision with root package name */
    private static final int[] f50267n = {2, 4, 6, 8};

    /* renamed from: o  reason: collision with root package name */
    private static final int[][] f50268o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: g  reason: collision with root package name */
    private final List<d> f50269g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final List<d> f50270h = new ArrayList();

    private static void q(Collection<d> collection, d dVar) {
        boolean z10;
        if (dVar == null) {
            return;
        }
        Iterator<d> it2 = collection.iterator();
        while (true) {
            if (it2.hasNext()) {
                d next = it2.next();
                if (next.b() == dVar.b()) {
                    next.e();
                    z10 = true;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            collection.add(dVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
        if (r1 < 4) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003f, code lost:
        if (r1 < 4) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
        r2 = true;
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0044, code lost:
        r2 = false;
        r5 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void r(boolean r10, int r11) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pe.e.r(boolean, int):void");
    }

    private static boolean s(d dVar, d dVar2) {
        int a10 = (dVar.a() + (dVar2.a() * 16)) % 79;
        int c10 = (dVar.d().c() * 9) + dVar2.d().c();
        if (c10 > 72) {
            c10--;
        }
        if (c10 > 8) {
            c10--;
        }
        if (a10 == c10) {
            return true;
        }
        return false;
    }

    private static i t(d dVar, d dVar2) {
        String valueOf = String.valueOf((dVar.b() * 4537077) + dVar2.b());
        StringBuilder sb2 = new StringBuilder(14);
        for (int length = 13 - valueOf.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(valueOf);
        int i10 = 0;
        for (int i11 = 0; i11 < 13; i11++) {
            int charAt = sb2.charAt(i11) - '0';
            if ((i11 & 1) == 0) {
                charAt *= 3;
            }
            i10 += charAt;
        }
        int i12 = 10 - (i10 % 10);
        if (i12 == 10) {
            i12 = 0;
        }
        sb2.append(i12);
        j[] a10 = dVar.d().a();
        j[] a11 = dVar2.d().a();
        return new i(sb2.toString(), null, new j[]{a10[0], a10[1], a11[0], a11[1]}, BarcodeFormat.RSS_14);
    }

    private b u(he.a aVar, c cVar, boolean z10) {
        int i10;
        int[] h10 = h();
        for (int i11 = 0; i11 < h10.length; i11++) {
            h10[i11] = 0;
        }
        if (z10) {
            q.f(aVar, cVar.b()[0], h10);
        } else {
            q.e(aVar, cVar.b()[1] + 1, h10);
            int i12 = 0;
            for (int length = h10.length - 1; i12 < length; length--) {
                int i13 = h10[i12];
                h10[i12] = h10[length];
                h10[length] = i13;
                i12++;
            }
        }
        if (z10) {
            i10 = 16;
        } else {
            i10 = 15;
        }
        float d10 = ie.a.d(h10) / i10;
        int[] l10 = l();
        int[] j10 = j();
        float[] m10 = m();
        float[] k10 = k();
        for (int i14 = 0; i14 < h10.length; i14++) {
            float f10 = h10[i14] / d10;
            int i15 = (int) (0.5f + f10);
            if (i15 <= 0) {
                i15 = 1;
            } else if (i15 > 8) {
                i15 = 8;
            }
            int i16 = i14 / 2;
            if ((i14 & 1) == 0) {
                l10[i16] = i15;
                m10[i16] = f10 - i15;
            } else {
                j10[i16] = i15;
                k10[i16] = f10 - i15;
            }
        }
        r(z10, i10);
        int i17 = 0;
        int i18 = 0;
        for (int length2 = l10.length - 1; length2 >= 0; length2--) {
            int i19 = l10[length2];
            i17 = (i17 * 9) + i19;
            i18 += i19;
        }
        int i20 = 0;
        int i21 = 0;
        for (int length3 = j10.length - 1; length3 >= 0; length3--) {
            int i22 = j10[length3];
            i20 = (i20 * 9) + i22;
            i21 += i22;
        }
        int i23 = i17 + (i20 * 3);
        if (z10) {
            if ((i18 & 1) == 0 && i18 <= 12 && i18 >= 4) {
                int i24 = (12 - i18) / 2;
                int i25 = f50266m[i24];
                int i26 = 9 - i25;
                return new b((f.b(l10, i25, false) * f50262i[i24]) + f.b(j10, i26, true) + f50264k[i24], i23);
            }
            throw NotFoundException.a();
        } else if ((i21 & 1) == 0 && i21 <= 10 && i21 >= 4) {
            int i27 = (10 - i21) / 2;
            int i28 = f50267n[i27];
            return new b((f.b(j10, 9 - i28, false) * f50263j[i27]) + f.b(l10, i28, true) + f50265l[i27], i23);
        } else {
            throw NotFoundException.a();
        }
    }

    private d v(he.a aVar, boolean z10, int i10, Map<DecodeHintType, ?> map) {
        int[] w10;
        k kVar;
        try {
            c x10 = x(aVar, i10, z10, w(aVar, z10));
            if (map == null) {
                kVar = null;
            } else {
                kVar = (k) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            }
            if (kVar != null) {
                float f10 = (w10[0] + w10[1]) / 2.0f;
                if (z10) {
                    f10 = (aVar.l() - 1) - f10;
                }
                kVar.a(new j(f10, i10));
            }
            b u10 = u(aVar, x10, true);
            b u11 = u(aVar, x10, false);
            return new d((u10.b() * 1597) + u11.b(), u10.a() + (u11.a() * 4), x10);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    private int[] w(he.a aVar, boolean z10) {
        int[] i10 = i();
        i10[0] = 0;
        i10[1] = 0;
        i10[2] = 0;
        i10[3] = 0;
        int l10 = aVar.l();
        int i11 = 0;
        boolean z11 = false;
        while (i11 < l10) {
            z11 = !aVar.h(i11);
            if (z10 == z11) {
                break;
            }
            i11++;
        }
        int i12 = 0;
        int i13 = i11;
        while (i11 < l10) {
            if (aVar.h(i11) != z11) {
                i10[i12] = i10[i12] + 1;
            } else {
                if (i12 == 3) {
                    if (a.o(i10)) {
                        return new int[]{i13, i11};
                    }
                    i13 += i10[0] + i10[1];
                    i10[0] = i10[2];
                    i10[1] = i10[3];
                    i10[2] = 0;
                    i10[3] = 0;
                    i12--;
                } else {
                    i12++;
                }
                i10[i12] = 1;
                z11 = !z11;
            }
            i11++;
        }
        throw NotFoundException.a();
    }

    private c x(he.a aVar, int i10, boolean z10, int[] iArr) {
        int i11;
        int i12;
        boolean h10 = aVar.h(iArr[0]);
        int i13 = iArr[0] - 1;
        while (i13 >= 0 && h10 != aVar.h(i13)) {
            i13--;
        }
        int i14 = i13 + 1;
        int[] i15 = i();
        System.arraycopy(i15, 0, i15, 1, i15.length - 1);
        i15[0] = iArr[0] - i14;
        int p10 = a.p(i15, f50268o);
        int i16 = iArr[1];
        if (z10) {
            i11 = (aVar.l() - 1) - i16;
            i12 = (aVar.l() - 1) - i14;
        } else {
            i11 = i16;
            i12 = i14;
        }
        return new c(p10, new int[]{i14, iArr[1]}, i12, i11, i10);
    }

    @Override // com.google.zxing.oned.q
    public i b(int i10, he.a aVar, Map<DecodeHintType, ?> map) {
        q(this.f50269g, v(aVar, false, i10, map));
        aVar.q();
        q(this.f50270h, v(aVar, true, i10, map));
        aVar.q();
        for (d dVar : this.f50269g) {
            if (dVar.c() > 1) {
                for (d dVar2 : this.f50270h) {
                    if (dVar2.c() > 1 && s(dVar, dVar2)) {
                        return t(dVar, dVar2);
                    }
                }
                continue;
            }
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.oned.q, com.google.zxing.h
    public void reset() {
        this.f50269g.clear();
        this.f50270h.clear();
    }
}
