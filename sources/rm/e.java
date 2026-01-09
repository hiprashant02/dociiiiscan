package rm;

import com.inmobi.commons.core.configs.AdConfig;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
/* loaded from: classes5.dex */
public class e extends a {

    /* renamed from: d  reason: collision with root package name */
    private int f52056d;

    /* renamed from: e  reason: collision with root package name */
    private int f52057e;

    /* renamed from: f  reason: collision with root package name */
    private int f52058f;

    /* renamed from: g  reason: collision with root package name */
    private int f52059g;

    /* renamed from: h  reason: collision with root package name */
    private int f52060h;

    /* renamed from: i  reason: collision with root package name */
    private int[] f52061i = new int[80];

    /* renamed from: j  reason: collision with root package name */
    private int f52062j;

    public e() {
        k();
    }

    private int l(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    private int m(int i10, int i11, int i12) {
        return (i10 & i12) | (i10 & i11) | (i11 & i12);
    }

    private int n(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    @Override // org.bouncycastle.crypto.f
    public String a() {
        return IDevicePopManager.SHA_1;
    }

    @Override // org.bouncycastle.crypto.f
    public int b(byte[] bArr, int i10) {
        g();
        oo.g.d(this.f52056d, bArr, i10);
        oo.g.d(this.f52057e, bArr, i10 + 4);
        oo.g.d(this.f52058f, bArr, i10 + 8);
        oo.g.d(this.f52059g, bArr, i10 + 12);
        oo.g.d(this.f52060h, bArr, i10 + 16);
        k();
        return 20;
    }

    @Override // org.bouncycastle.crypto.f
    public int d() {
        return 20;
    }

    @Override // rm.a
    protected void h() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        for (int i22 = 16; i22 < 80; i22++) {
            int[] iArr = this.f52061i;
            int i23 = ((iArr[i22 - 3] ^ iArr[i22 - 8]) ^ iArr[i22 - 14]) ^ iArr[i22 - 16];
            iArr[i22] = (i23 >>> 31) | (i23 << 1);
        }
        int i24 = this.f52056d;
        int i25 = this.f52057e;
        int i26 = this.f52058f;
        int i27 = this.f52059g;
        int i28 = this.f52060h;
        int i29 = 0;
        int i30 = 0;
        while (i29 < 4) {
            int i31 = i30 + 1;
            int l10 = i28 + ((i24 << 5) | (i24 >>> 27)) + l(i25, i26, i27) + this.f52061i[i30] + 1518500249;
            int i32 = (i25 >>> 2) | (i25 << 30);
            int i33 = i31 + 1;
            int l11 = i27 + ((l10 << 5) | (l10 >>> 27)) + l(i24, i32, i26) + this.f52061i[i31] + 1518500249;
            int i34 = (i24 >>> 2) | (i24 << 30);
            int i35 = i33 + 1;
            int l12 = i26 + ((l11 << 5) | (l11 >>> 27)) + l(l10, i34, i32) + this.f52061i[i33] + 1518500249;
            i28 = (l10 >>> 2) | (l10 << 30);
            int i36 = i35 + 1;
            i25 = i32 + ((l12 << 5) | (l12 >>> 27)) + l(l11, i28, i34) + this.f52061i[i35] + 1518500249;
            i27 = (l11 >>> 2) | (l11 << 30);
            i24 = i34 + ((i25 << 5) | (i25 >>> 27)) + l(l12, i27, i28) + this.f52061i[i36] + 1518500249;
            i26 = (l12 >>> 2) | (l12 << 30);
            i29++;
            i30 = i36 + 1;
        }
        int i37 = 0;
        while (i37 < 4) {
            int i38 = i30 + 1;
            int n10 = i28 + ((i24 << 5) | (i24 >>> 27)) + n(i25, i26, i27) + this.f52061i[i30] + 1859775393;
            int i39 = (i25 >>> 2) | (i25 << 30);
            int i40 = i38 + 1;
            int n11 = i27 + ((n10 << 5) | (n10 >>> 27)) + n(i24, i39, i26) + this.f52061i[i38] + 1859775393;
            int i41 = (i24 >>> 2) | (i24 << 30);
            int i42 = i40 + 1;
            int n12 = i26 + ((n11 << 5) | (n11 >>> 27)) + n(n10, i41, i39) + this.f52061i[i40] + 1859775393;
            i28 = (n10 >>> 2) | (n10 << 30);
            int i43 = i42 + 1;
            i25 = i39 + ((n12 << 5) | (n12 >>> 27)) + n(n11, i28, i41) + this.f52061i[i42] + 1859775393;
            i27 = (n11 >>> 2) | (n11 << 30);
            i24 = i41 + ((i25 << 5) | (i25 >>> 27)) + n(n12, i27, i28) + this.f52061i[i43] + 1859775393;
            i26 = (n12 >>> 2) | (n12 << 30);
            i37++;
            i30 = i43 + 1;
        }
        int i44 = 0;
        while (i44 < 4) {
            int m10 = i28 + (((((i24 << 5) | (i24 >>> 27)) + m(i25, i26, i27)) + this.f52061i[i30]) - 1894007588);
            int m11 = i27 + (((((m10 << 5) | (m10 >>> 27)) + m(i24, i17, i26)) + this.f52061i[i16]) - 1894007588);
            int m12 = i26 + (((((m11 << 5) | (m11 >>> 27)) + m(m10, i19, i17)) + this.f52061i[i18]) - 1894007588);
            i28 = (m10 >>> 2) | (m10 << 30);
            i25 = ((i25 >>> 2) | (i25 << 30)) + (((((m12 << 5) | (m12 >>> 27)) + m(m11, i28, i19)) + this.f52061i[i20]) - 1894007588);
            i27 = (m11 >>> 2) | (m11 << 30);
            i24 = ((i24 >>> 2) | (i24 << 30)) + (((((i25 << 5) | (i25 >>> 27)) + m(m12, i27, i28)) + this.f52061i[i21]) - 1894007588);
            i26 = (m12 >>> 2) | (m12 << 30);
            i44++;
            i30 = i30 + 1 + 1 + 1 + 1 + 1;
        }
        int i45 = 0;
        while (i45 <= 3) {
            int n13 = i28 + (((((i24 << 5) | (i24 >>> 27)) + n(i25, i26, i27)) + this.f52061i[i30]) - 899497514);
            int n14 = i27 + (((((n13 << 5) | (n13 >>> 27)) + n(i24, i11, i26)) + this.f52061i[i10]) - 899497514);
            int n15 = i26 + (((((n14 << 5) | (n14 >>> 27)) + n(n13, i13, i11)) + this.f52061i[i12]) - 899497514);
            i28 = (n13 >>> 2) | (n13 << 30);
            i25 = ((i25 >>> 2) | (i25 << 30)) + (((((n15 << 5) | (n15 >>> 27)) + n(n14, i28, i13)) + this.f52061i[i14]) - 899497514);
            i27 = (n14 >>> 2) | (n14 << 30);
            i24 = ((i24 >>> 2) | (i24 << 30)) + (((((i25 << 5) | (i25 >>> 27)) + n(n15, i27, i28)) + this.f52061i[i15]) - 899497514);
            i26 = (n15 >>> 2) | (n15 << 30);
            i45++;
            i30 = i30 + 1 + 1 + 1 + 1 + 1;
        }
        this.f52056d += i24;
        this.f52057e += i25;
        this.f52058f += i26;
        this.f52059g += i27;
        this.f52060h += i28;
        this.f52062j = 0;
        for (int i46 = 0; i46 < 16; i46++) {
            this.f52061i[i46] = 0;
        }
    }

    @Override // rm.a
    protected void i(long j10) {
        if (this.f52062j > 14) {
            h();
        }
        int[] iArr = this.f52061i;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // rm.a
    protected void j(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = (bArr[i12 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (bArr[i10] << 24) | ((bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        int[] iArr = this.f52061i;
        int i14 = this.f52062j;
        iArr[i14] = i13;
        int i15 = i14 + 1;
        this.f52062j = i15;
        if (i15 == 16) {
            h();
        }
    }

    @Override // rm.a
    public void k() {
        super.k();
        this.f52056d = 1732584193;
        this.f52057e = -271733879;
        this.f52058f = -1732584194;
        this.f52059g = 271733878;
        this.f52060h = -1009589776;
        this.f52062j = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f52061i;
            if (i10 != iArr.length) {
                iArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }
}
