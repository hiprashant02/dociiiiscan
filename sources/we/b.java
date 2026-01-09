package we;

import com.google.zxing.NotFoundException;
import com.google.zxing.k;
import java.util.ArrayList;
import java.util.List;
/* compiled from: AlignmentPatternFinder.java */
/* loaded from: classes2.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final he.b f54233a;

    /* renamed from: c  reason: collision with root package name */
    private final int f54235c;

    /* renamed from: d  reason: collision with root package name */
    private final int f54236d;

    /* renamed from: e  reason: collision with root package name */
    private final int f54237e;

    /* renamed from: f  reason: collision with root package name */
    private final int f54238f;

    /* renamed from: g  reason: collision with root package name */
    private final float f54239g;

    /* renamed from: i  reason: collision with root package name */
    private final k f54241i;

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f54234b = new ArrayList(5);

    /* renamed from: h  reason: collision with root package name */
    private final int[] f54240h = new int[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(he.b bVar, int i10, int i11, int i12, int i13, float f10, k kVar) {
        this.f54233a = bVar;
        this.f54235c = i10;
        this.f54236d = i11;
        this.f54237e = i12;
        this.f54238f = i13;
        this.f54239g = f10;
        this.f54241i = kVar;
    }

    private static float a(int[] iArr, int i10) {
        return (i10 - iArr[2]) - (iArr[1] / 2.0f);
    }

    private float b(int i10, int i11, int i12, int i13) {
        he.b bVar = this.f54233a;
        int i14 = bVar.i();
        int[] iArr = this.f54240h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i15 = i10;
        while (i15 >= 0 && bVar.e(i11, i15)) {
            int i16 = iArr[1];
            if (i16 > i12) {
                break;
            }
            iArr[1] = i16 + 1;
            i15--;
        }
        if (i15 >= 0 && iArr[1] <= i12) {
            while (i15 >= 0 && !bVar.e(i11, i15)) {
                int i17 = iArr[0];
                if (i17 > i12) {
                    break;
                }
                iArr[0] = i17 + 1;
                i15--;
            }
            if (iArr[0] > i12) {
                return Float.NaN;
            }
            int i18 = i10 + 1;
            while (i18 < i14 && bVar.e(i11, i18)) {
                int i19 = iArr[1];
                if (i19 > i12) {
                    break;
                }
                iArr[1] = i19 + 1;
                i18++;
            }
            if (i18 != i14 && iArr[1] <= i12) {
                while (i18 < i14 && !bVar.e(i11, i18)) {
                    int i20 = iArr[2];
                    if (i20 > i12) {
                        break;
                    }
                    iArr[2] = i20 + 1;
                    i18++;
                }
                int i21 = iArr[2];
                if (i21 <= i12 && Math.abs(((iArr[0] + iArr[1]) + i21) - i13) * 5 < i13 * 2 && d(iArr)) {
                    return a(iArr, i18);
                }
            }
        }
        return Float.NaN;
    }

    private boolean d(int[] iArr) {
        float f10 = this.f54239g;
        float f11 = f10 / 2.0f;
        for (int i10 = 0; i10 < 3; i10++) {
            if (Math.abs(f10 - iArr[i10]) >= f11) {
                return false;
            }
        }
        return true;
    }

    private a e(int[] iArr, int i10, int i11) {
        int i12 = iArr[0] + iArr[1] + iArr[2];
        float a10 = a(iArr, i11);
        float b10 = b(i10, (int) a10, iArr[1] * 2, i12);
        if (!Float.isNaN(b10)) {
            float f10 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
            for (a aVar : this.f54234b) {
                if (aVar.f(f10, b10, a10)) {
                    return aVar.g(b10, a10, f10);
                }
            }
            a aVar2 = new a(a10, b10, f10);
            this.f54234b.add(aVar2);
            k kVar = this.f54241i;
            if (kVar != null) {
                kVar.a(aVar2);
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a c() {
        int i10;
        a e10;
        a e11;
        int i11 = this.f54235c;
        int i12 = this.f54238f;
        int i13 = this.f54237e + i11;
        int i14 = this.f54236d + (i12 / 2);
        int[] iArr = new int[3];
        for (int i15 = 0; i15 < i12; i15++) {
            if ((i15 & 1) == 0) {
                i10 = (i15 + 1) / 2;
            } else {
                i10 = -((i15 + 1) / 2);
            }
            int i16 = i10 + i14;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i17 = i11;
            while (i17 < i13 && !this.f54233a.e(i17, i16)) {
                i17++;
            }
            int i18 = 0;
            while (i17 < i13) {
                if (this.f54233a.e(i17, i16)) {
                    if (i18 == 1) {
                        iArr[1] = iArr[1] + 1;
                    } else if (i18 == 2) {
                        if (d(iArr) && (e11 = e(iArr, i16, i17)) != null) {
                            return e11;
                        }
                        iArr[0] = iArr[2];
                        iArr[1] = 1;
                        iArr[2] = 0;
                        i18 = 1;
                    } else {
                        i18++;
                        iArr[i18] = iArr[i18] + 1;
                    }
                } else {
                    if (i18 == 1) {
                        i18++;
                    }
                    iArr[i18] = iArr[i18] + 1;
                }
                i17++;
            }
            if (d(iArr) && (e10 = e(iArr, i16, i13)) != null) {
                return e10;
            }
        }
        if (!this.f54234b.isEmpty()) {
            return this.f54234b.get(0);
        }
        throw NotFoundException.a();
    }
}
