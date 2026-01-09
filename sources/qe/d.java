package qe;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.i;
import com.google.zxing.oned.q;
import com.google.zxing.oned.rss.expanded.decoders.j;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.nimbusds.jose.shaded.json.parser.JSONParser;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import pe.f;
/* compiled from: RSSExpandedReader.java */
/* loaded from: classes2.dex */
public final class d extends pe.a {

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f51078k = {7, 5, 4, 3, 1};

    /* renamed from: l  reason: collision with root package name */
    private static final int[] f51079l = {4, 20, 52, 104, 204};

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f51080m = {0, 348, 1388, 2948, 3988};

    /* renamed from: n  reason: collision with root package name */
    private static final int[][] f51081n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: o  reason: collision with root package name */
    private static final int[][] f51082o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, SubsamplingScaleImageView.ORIENTATION_180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, Sdk$SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 197, 169, 85, 44, Sdk$SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE}, new int[]{185, Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, Sdk$SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, Sdk$SDKError.Reason.EMPTY_TPAT_ERROR_VALUE, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, JSONParser.MODE_STRICTEST, 10, 30, 90, 59, 177}, new int[]{109, 116, Sdk$SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 200, 178, 112, 125, 164}, new int[]{70, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, Sdk$SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 202, 184, Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE, 179, 115}, new int[]{Sdk$SDKError.Reason.STORE_REGION_CODE_ERROR_VALUE, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, Sdk$SDKError.Reason.INVALID_CONFIG_RESPONSE_VALUE, 194, 160, 58, 174, 100, 89}};

    /* renamed from: p  reason: collision with root package name */
    private static final int[][] f51083p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* renamed from: g  reason: collision with root package name */
    private final List<b> f51084g = new ArrayList(11);

    /* renamed from: h  reason: collision with root package name */
    private final List<c> f51085h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private final int[] f51086i = new int[2];

    /* renamed from: j  reason: collision with root package name */
    private boolean f51087j;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0043, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean A(java.lang.Iterable<qe.b> r7, java.lang.Iterable<qe.c> r8) {
        /*
            java.util.Iterator r8 = r8.iterator()
        L4:
            boolean r0 = r8.hasNext()
            r1 = 0
            if (r0 == 0) goto L46
            java.lang.Object r0 = r8.next()
            qe.c r0 = (qe.c) r0
            java.util.Iterator r2 = r7.iterator()
        L15:
            boolean r3 = r2.hasNext()
            r4 = 1
            if (r3 == 0) goto L42
            java.lang.Object r3 = r2.next()
            qe.b r3 = (qe.b) r3
            java.util.List r5 = r0.a()
            java.util.Iterator r5 = r5.iterator()
        L2a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L3e
            java.lang.Object r6 = r5.next()
            qe.b r6 = (qe.b) r6
            boolean r6 = r3.equals(r6)
            if (r6 == 0) goto L2a
            r3 = r4
            goto L3f
        L3e:
            r3 = r1
        L3f:
            if (r3 != 0) goto L15
            goto L43
        L42:
            r1 = r4
        L43:
            if (r1 == 0) goto L4
            return r4
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.d.A(java.lang.Iterable, java.lang.Iterable):boolean");
    }

    private static boolean B(List<b> list) {
        int[][] iArr;
        boolean z10;
        for (int[] iArr2 : f51083p) {
            if (list.size() <= iArr2.length) {
                int i10 = 0;
                while (true) {
                    if (i10 < list.size()) {
                        if (list.get(i10).b().c() != iArr2[i10]) {
                            z10 = false;
                            break;
                        }
                        i10++;
                    } else {
                        z10 = true;
                        break;
                    }
                }
                if (z10) {
                    return true;
                }
            }
        }
        return false;
    }

    private pe.c C(he.a aVar, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        if (z10) {
            int i14 = this.f51086i[0] - 1;
            while (i14 >= 0 && !aVar.h(i14)) {
                i14--;
            }
            int i15 = i14 + 1;
            int[] iArr = this.f51086i;
            i13 = iArr[0] - i15;
            i11 = iArr[1];
            i12 = i15;
        } else {
            int[] iArr2 = this.f51086i;
            int i16 = iArr2[0];
            int k10 = aVar.k(iArr2[1] + 1);
            i11 = k10;
            i12 = i16;
            i13 = k10 - this.f51086i[1];
        }
        int[] i17 = i();
        System.arraycopy(i17, 0, i17, 1, i17.length - 1);
        i17[0] = i13;
        try {
            return new pe.c(pe.a.p(i17, f51081n), new int[]{i12, i11}, i12, i11, i10);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void D(java.util.List<qe.b> r6, java.util.List<qe.c> r7) {
        /*
            java.util.Iterator r7 = r7.iterator()
        L4:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r0 = r7.next()
            qe.c r0 = (qe.c) r0
            java.util.List r1 = r0.a()
            int r1 = r1.size()
            int r2 = r6.size()
            if (r1 == r2) goto L4
            java.util.List r0 = r0.a()
            java.util.Iterator r0 = r0.iterator()
        L26:
            boolean r1 = r0.hasNext()
            r2 = 1
            if (r1 == 0) goto L4f
            java.lang.Object r1 = r0.next()
            qe.b r1 = (qe.b) r1
            java.util.Iterator r3 = r6.iterator()
        L37:
            boolean r4 = r3.hasNext()
            r5 = 0
            if (r4 == 0) goto L4b
            java.lang.Object r4 = r3.next()
            qe.b r4 = (qe.b) r4
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L37
            goto L4c
        L4b:
            r2 = r5
        L4c:
            if (r2 != 0) goto L26
            r2 = r5
        L4f:
            if (r2 == 0) goto L4
            r7.remove()
            goto L4
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.d.D(java.util.List, java.util.List):void");
    }

    private static void F(int[] iArr) {
        int length = iArr.length;
        for (int i10 = 0; i10 < length / 2; i10++) {
            int i11 = iArr[i10];
            int i12 = (length - i10) - 1;
            iArr[i10] = iArr[i12];
            iArr[i12] = i11;
        }
    }

    private void G(int i10, boolean z10) {
        boolean z11 = false;
        int i11 = 0;
        boolean z12 = false;
        while (true) {
            if (i11 >= this.f51085h.size()) {
                break;
            }
            c cVar = this.f51085h.get(i11);
            if (cVar.b() > i10) {
                z11 = cVar.c(this.f51084g);
                break;
            } else {
                z12 = cVar.c(this.f51084g);
                i11++;
            }
        }
        if (z11 || z12 || A(this.f51084g, this.f51085h)) {
            return;
        }
        this.f51085h.add(i11, new c(this.f51084g, i10, z10));
        D(this.f51084g, this.f51085h);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void q(int r11) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.d.q(int):void");
    }

    private boolean r() {
        b bVar = this.f51084g.get(0);
        pe.b c10 = bVar.c();
        pe.b d10 = bVar.d();
        if (d10 == null) {
            return false;
        }
        int a10 = d10.a();
        int i10 = 2;
        for (int i11 = 1; i11 < this.f51084g.size(); i11++) {
            b bVar2 = this.f51084g.get(i11);
            a10 += bVar2.c().a();
            i10++;
            pe.b d11 = bVar2.d();
            if (d11 != null) {
                a10 += d11.a();
                i10++;
            }
        }
        if (((i10 - 4) * 211) + (a10 % 211) != c10.b()) {
            return false;
        }
        return true;
    }

    private List<b> s(List<c> list, int i10) {
        while (i10 < this.f51085h.size()) {
            c cVar = this.f51085h.get(i10);
            this.f51084g.clear();
            for (c cVar2 : list) {
                this.f51084g.addAll(cVar2.a());
            }
            this.f51084g.addAll(cVar.a());
            if (B(this.f51084g)) {
                if (r()) {
                    return this.f51084g;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return s(arrayList, i10 + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i10++;
        }
        throw NotFoundException.a();
    }

    private List<b> t(boolean z10) {
        List<b> list = null;
        if (this.f51085h.size() > 25) {
            this.f51085h.clear();
            return null;
        }
        this.f51084g.clear();
        if (z10) {
            Collections.reverse(this.f51085h);
        }
        try {
            list = s(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z10) {
            Collections.reverse(this.f51085h);
        }
        return list;
    }

    static i u(List<b> list) {
        String d10 = j.a(a.a(list)).d();
        com.google.zxing.j[] a10 = list.get(0).b().a();
        com.google.zxing.j[] a11 = list.get(list.size() - 1).b().a();
        return new i(d10, null, new com.google.zxing.j[]{a10[0], a10[1], a11[0], a11[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    private void x(he.a aVar, List<b> list, int i10) {
        boolean z10;
        int[] i11 = i();
        i11[0] = 0;
        i11[1] = 0;
        i11[2] = 0;
        i11[3] = 0;
        int l10 = aVar.l();
        if (i10 < 0) {
            if (list.isEmpty()) {
                i10 = 0;
            } else {
                i10 = list.get(list.size() - 1).b().b()[1];
            }
        }
        if (list.size() % 2 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f51087j) {
            z10 = !z10;
        }
        boolean z11 = false;
        while (i10 < l10) {
            z11 = !aVar.h(i10);
            if (!z11) {
                break;
            }
            i10++;
        }
        int i12 = 0;
        boolean z12 = z11;
        int i13 = i10;
        while (i10 < l10) {
            if (aVar.h(i10) != z12) {
                i11[i12] = i11[i12] + 1;
            } else {
                if (i12 == 3) {
                    if (z10) {
                        F(i11);
                    }
                    if (pe.a.o(i11)) {
                        int[] iArr = this.f51086i;
                        iArr[0] = i13;
                        iArr[1] = i10;
                        return;
                    }
                    if (z10) {
                        F(i11);
                    }
                    i13 += i11[0] + i11[1];
                    i11[0] = i11[2];
                    i11[1] = i11[3];
                    i11[2] = 0;
                    i11[3] = 0;
                    i12--;
                } else {
                    i12++;
                }
                i11[i12] = 1;
                z12 = !z12;
            }
            i10++;
        }
        throw NotFoundException.a();
    }

    private static int y(he.a aVar, int i10) {
        if (aVar.h(i10)) {
            return aVar.j(aVar.k(i10));
        }
        return aVar.k(aVar.j(i10));
    }

    private static boolean z(pe.c cVar, boolean z10, boolean z11) {
        if (cVar.c() == 0 && z10 && z11) {
            return false;
        }
        return true;
    }

    b E(he.a aVar, List<b> list, int i10) {
        boolean z10;
        pe.c C;
        pe.b bVar;
        if (list.size() % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f51087j) {
            z10 = !z10;
        }
        int i11 = -1;
        boolean z11 = true;
        do {
            x(aVar, list, i11);
            C = C(aVar, i10, z10);
            if (C == null) {
                i11 = y(aVar, this.f51086i[0]);
                continue;
            } else {
                z11 = false;
                continue;
            }
        } while (z11);
        pe.b v10 = v(aVar, C, z10, true);
        if (!list.isEmpty() && list.get(list.size() - 1).f()) {
            throw NotFoundException.a();
        }
        try {
            bVar = v(aVar, C, z10, false);
        } catch (NotFoundException unused) {
            bVar = null;
        }
        return new b(v10, bVar, C, true);
    }

    @Override // com.google.zxing.oned.q
    public i b(int i10, he.a aVar, Map<DecodeHintType, ?> map) {
        this.f51084g.clear();
        this.f51087j = false;
        try {
            return u(w(i10, aVar));
        } catch (NotFoundException unused) {
            this.f51084g.clear();
            this.f51087j = true;
            return u(w(i10, aVar));
        }
    }

    @Override // com.google.zxing.oned.q, com.google.zxing.h
    public void reset() {
        this.f51084g.clear();
        this.f51085h.clear();
    }

    pe.b v(he.a aVar, pe.c cVar, boolean z10, boolean z11) {
        int i10;
        int[] h10 = h();
        for (int i11 = 0; i11 < h10.length; i11++) {
            h10[i11] = 0;
        }
        if (z11) {
            q.f(aVar, cVar.b()[0], h10);
        } else {
            q.e(aVar, cVar.b()[1], h10);
            int i12 = 0;
            for (int length = h10.length - 1; i12 < length; length--) {
                int i13 = h10[i12];
                h10[i12] = h10[length];
                h10[length] = i13;
                i12++;
            }
        }
        float d10 = ie.a.d(h10) / 17.0f;
        float f10 = (cVar.b()[1] - cVar.b()[0]) / 15.0f;
        if (Math.abs(d10 - f10) / f10 <= 0.3f) {
            int[] l10 = l();
            int[] j10 = j();
            float[] m10 = m();
            float[] k10 = k();
            for (int i14 = 0; i14 < h10.length; i14++) {
                float f11 = (h10[i14] * 1.0f) / d10;
                int i15 = (int) (0.5f + f11);
                if (i15 <= 0) {
                    if (f11 >= 0.3f) {
                        i15 = 1;
                    } else {
                        throw NotFoundException.a();
                    }
                } else if (i15 > 8) {
                    if (f11 <= 8.7f) {
                        i15 = 8;
                    } else {
                        throw NotFoundException.a();
                    }
                }
                int i16 = i14 / 2;
                if ((i14 & 1) == 0) {
                    l10[i16] = i15;
                    m10[i16] = f11 - i15;
                } else {
                    j10[i16] = i15;
                    k10[i16] = f11 - i15;
                }
            }
            q(17);
            int c10 = cVar.c() * 4;
            if (z10) {
                i10 = 0;
            } else {
                i10 = 2;
            }
            int i17 = ((c10 + i10) + (!z11 ? 1 : 0)) - 1;
            int i18 = 0;
            int i19 = 0;
            for (int length2 = l10.length - 1; length2 >= 0; length2--) {
                if (z(cVar, z10, z11)) {
                    i18 += l10[length2] * f51082o[i17][length2 * 2];
                }
                i19 += l10[length2];
            }
            int i20 = 0;
            for (int length3 = j10.length - 1; length3 >= 0; length3--) {
                if (z(cVar, z10, z11)) {
                    i20 += j10[length3] * f51082o[i17][(length3 * 2) + 1];
                }
            }
            int i21 = i18 + i20;
            if ((i19 & 1) == 0 && i19 <= 13 && i19 >= 4) {
                int i22 = (13 - i19) / 2;
                int i23 = f51078k[i22];
                return new pe.b((f.b(l10, i23, true) * f51079l[i22]) + f.b(j10, 9 - i23, false) + f51080m[i22], i21);
            }
            throw NotFoundException.a();
        }
        throw NotFoundException.a();
    }

    List<b> w(int i10, he.a aVar) {
        boolean z10 = false;
        while (!z10) {
            try {
                List<b> list = this.f51084g;
                list.add(E(aVar, list, i10));
            } catch (NotFoundException e10) {
                if (!this.f51084g.isEmpty()) {
                    z10 = true;
                } else {
                    throw e10;
                }
            }
        }
        if (r()) {
            return this.f51084g;
        }
        boolean z11 = !this.f51085h.isEmpty();
        G(i10, false);
        if (z11) {
            List<b> t10 = t(false);
            if (t10 != null) {
                return t10;
            }
            List<b> t11 = t(true);
            if (t11 != null) {
                return t11;
            }
        }
        throw NotFoundException.a();
    }
}
