package rm;

import com.inmobi.commons.core.configs.AdConfig;
/* loaded from: classes5.dex */
public class f extends a {

    /* renamed from: n  reason: collision with root package name */
    static final int[] f52063n = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* renamed from: d  reason: collision with root package name */
    private int f52064d;

    /* renamed from: e  reason: collision with root package name */
    private int f52065e;

    /* renamed from: f  reason: collision with root package name */
    private int f52066f;

    /* renamed from: g  reason: collision with root package name */
    private int f52067g;

    /* renamed from: h  reason: collision with root package name */
    private int f52068h;

    /* renamed from: i  reason: collision with root package name */
    private int f52069i;

    /* renamed from: j  reason: collision with root package name */
    private int f52070j;

    /* renamed from: k  reason: collision with root package name */
    private int f52071k;

    /* renamed from: l  reason: collision with root package name */
    private int[] f52072l = new int[64];

    /* renamed from: m  reason: collision with root package name */
    private int f52073m;

    public f() {
        k();
    }

    private int l(int i10, int i11, int i12) {
        return ((~i10) & i12) ^ (i11 & i10);
    }

    private int m(int i10, int i11, int i12) {
        return ((i10 & i12) ^ (i10 & i11)) ^ (i11 & i12);
    }

    private int n(int i10) {
        return ((i10 << 10) | (i10 >>> 22)) ^ (((i10 >>> 2) | (i10 << 30)) ^ ((i10 >>> 13) | (i10 << 19)));
    }

    private int o(int i10) {
        return ((i10 << 7) | (i10 >>> 25)) ^ (((i10 >>> 6) | (i10 << 26)) ^ ((i10 >>> 11) | (i10 << 21)));
    }

    private int p(int i10) {
        return (i10 >>> 3) ^ (((i10 >>> 7) | (i10 << 25)) ^ ((i10 >>> 18) | (i10 << 14)));
    }

    private int q(int i10) {
        return (i10 >>> 10) ^ (((i10 >>> 17) | (i10 << 15)) ^ ((i10 >>> 19) | (i10 << 13)));
    }

    @Override // org.bouncycastle.crypto.f
    public String a() {
        return "SHA-224";
    }

    @Override // org.bouncycastle.crypto.f
    public int b(byte[] bArr, int i10) {
        g();
        oo.g.d(this.f52064d, bArr, i10);
        oo.g.d(this.f52065e, bArr, i10 + 4);
        oo.g.d(this.f52066f, bArr, i10 + 8);
        oo.g.d(this.f52067g, bArr, i10 + 12);
        oo.g.d(this.f52068h, bArr, i10 + 16);
        oo.g.d(this.f52069i, bArr, i10 + 20);
        oo.g.d(this.f52070j, bArr, i10 + 24);
        k();
        return 28;
    }

    @Override // org.bouncycastle.crypto.f
    public int d() {
        return 28;
    }

    @Override // rm.a
    protected void h() {
        for (int i10 = 16; i10 <= 63; i10++) {
            int[] iArr = this.f52072l;
            int q10 = q(iArr[i10 - 2]);
            int[] iArr2 = this.f52072l;
            iArr[i10] = q10 + iArr2[i10 - 7] + p(iArr2[i10 - 15]) + this.f52072l[i10 - 16];
        }
        int i11 = this.f52064d;
        int i12 = this.f52065e;
        int i13 = this.f52066f;
        int i14 = this.f52067g;
        int i15 = this.f52068h;
        int i16 = this.f52069i;
        int i17 = this.f52070j;
        int i18 = this.f52071k;
        int i19 = 0;
        for (int i20 = 0; i20 < 8; i20++) {
            int o10 = o(i15) + l(i15, i16, i17);
            int[] iArr3 = f52063n;
            int i21 = i18 + o10 + iArr3[i19] + this.f52072l[i19];
            int i22 = i14 + i21;
            int n10 = i21 + n(i11) + m(i11, i12, i13);
            int i23 = i19 + 1;
            int o11 = i17 + o(i22) + l(i22, i15, i16) + iArr3[i23] + this.f52072l[i23];
            int i24 = i13 + o11;
            int n11 = o11 + n(n10) + m(n10, i11, i12);
            int i25 = i23 + 1;
            int o12 = i16 + o(i24) + l(i24, i22, i15) + iArr3[i25] + this.f52072l[i25];
            int i26 = i12 + o12;
            int n12 = o12 + n(n11) + m(n11, n10, i11);
            int i27 = i25 + 1;
            int o13 = i15 + o(i26) + l(i26, i24, i22) + iArr3[i27] + this.f52072l[i27];
            int i28 = i11 + o13;
            int n13 = o13 + n(n12) + m(n12, n11, n10);
            int i29 = i27 + 1;
            int o14 = i22 + o(i28) + l(i28, i26, i24) + iArr3[i29] + this.f52072l[i29];
            i18 = n10 + o14;
            i14 = o14 + n(n13) + m(n13, n12, n11);
            int i30 = i29 + 1;
            int o15 = i24 + o(i18) + l(i18, i28, i26) + iArr3[i30] + this.f52072l[i30];
            i17 = n11 + o15;
            i13 = o15 + n(i14) + m(i14, n13, n12);
            int i31 = i30 + 1;
            int o16 = i26 + o(i17) + l(i17, i18, i28) + iArr3[i31] + this.f52072l[i31];
            i16 = n12 + o16;
            i12 = o16 + n(i13) + m(i13, i14, n13);
            int i32 = i31 + 1;
            int o17 = i28 + o(i16) + l(i16, i17, i18) + iArr3[i32] + this.f52072l[i32];
            i15 = n13 + o17;
            i11 = o17 + n(i12) + m(i12, i13, i14);
            i19 = i32 + 1;
        }
        this.f52064d += i11;
        this.f52065e += i12;
        this.f52066f += i13;
        this.f52067g += i14;
        this.f52068h += i15;
        this.f52069i += i16;
        this.f52070j += i17;
        this.f52071k += i18;
        this.f52073m = 0;
        for (int i33 = 0; i33 < 16; i33++) {
            this.f52072l[i33] = 0;
        }
    }

    @Override // rm.a
    protected void i(long j10) {
        if (this.f52073m > 14) {
            h();
        }
        int[] iArr = this.f52072l;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) (j10 & (-1));
    }

    @Override // rm.a
    protected void j(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = (bArr[i12 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (bArr[i10] << 24) | ((bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        int[] iArr = this.f52072l;
        int i14 = this.f52073m;
        iArr[i14] = i13;
        int i15 = i14 + 1;
        this.f52073m = i15;
        if (i15 == 16) {
            h();
        }
    }

    @Override // rm.a
    public void k() {
        super.k();
        this.f52064d = -1056596264;
        this.f52065e = 914150663;
        this.f52066f = 812702999;
        this.f52067g = -150054599;
        this.f52068h = -4191439;
        this.f52069i = 1750603025;
        this.f52070j = 1694076839;
        this.f52071k = -1090891868;
        this.f52073m = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f52072l;
            if (i10 != iArr.length) {
                iArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }
}
