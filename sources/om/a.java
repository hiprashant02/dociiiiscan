package om;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import km.u;
import oo.g;
/* loaded from: classes5.dex */
class a {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: om.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC0655a {

        /* renamed from: a  reason: collision with root package name */
        private byte[] f49670a = new byte[4];

        /* renamed from: b  reason: collision with root package name */
        private int f49671b = 0;

        /* renamed from: c  reason: collision with root package name */
        private long f49672c;

        protected AbstractC0655a() {
        }

        public void a() {
            long j10 = this.f49672c << 3;
            byte b10 = Byte.MIN_VALUE;
            while (true) {
                f(b10);
                if (this.f49671b != 0) {
                    b10 = 0;
                } else {
                    c(j10);
                    b();
                    return;
                }
            }
        }

        protected abstract void b();

        protected abstract void c(long j10);

        protected abstract void d(byte[] bArr, int i10);

        public void e() {
            this.f49672c = 0L;
            this.f49671b = 0;
            int i10 = 0;
            while (true) {
                byte[] bArr = this.f49670a;
                if (i10 < bArr.length) {
                    bArr[i10] = 0;
                    i10++;
                } else {
                    return;
                }
            }
        }

        public void f(byte b10) {
            byte[] bArr = this.f49670a;
            int i10 = this.f49671b;
            int i11 = i10 + 1;
            this.f49671b = i11;
            bArr[i10] = b10;
            if (i11 == bArr.length) {
                d(bArr, 0);
                this.f49671b = 0;
            }
            this.f49672c++;
        }

        public void g(byte[] bArr, int i10, int i11) {
            while (this.f49671b != 0 && i11 > 0) {
                f(bArr[i10]);
                i10++;
                i11--;
            }
            while (i11 > this.f49670a.length) {
                d(bArr, i10);
                byte[] bArr2 = this.f49670a;
                i10 += bArr2.length;
                i11 -= bArr2.length;
                this.f49672c += bArr2.length;
            }
            while (i11 > 0) {
                f(bArr[i10]);
                i10++;
                i11--;
            }
        }
    }

    /* loaded from: classes5.dex */
    private static class b extends AbstractC0655a {

        /* renamed from: d  reason: collision with root package name */
        private int f49673d;

        /* renamed from: e  reason: collision with root package name */
        private int f49674e;

        /* renamed from: f  reason: collision with root package name */
        private int f49675f;

        /* renamed from: g  reason: collision with root package name */
        private int f49676g;

        /* renamed from: h  reason: collision with root package name */
        private int f49677h;

        /* renamed from: i  reason: collision with root package name */
        private int[] f49678i = new int[80];

        /* renamed from: j  reason: collision with root package name */
        private int f49679j;

        public b() {
            e();
        }

        private int i(int i10, int i11, int i12) {
            return ((~i10) & i12) | (i11 & i10);
        }

        private int j(int i10, int i11, int i12) {
            return (i10 & i12) | (i10 & i11) | (i11 & i12);
        }

        private int l(int i10, int i11, int i12) {
            return (i10 ^ i11) ^ i12;
        }

        @Override // om.a.AbstractC0655a
        protected void b() {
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
                int[] iArr = this.f49678i;
                int i23 = ((iArr[i22 - 3] ^ iArr[i22 - 8]) ^ iArr[i22 - 14]) ^ iArr[i22 - 16];
                iArr[i22] = (i23 >>> 31) | (i23 << 1);
            }
            int i24 = this.f49673d;
            int i25 = this.f49674e;
            int i26 = this.f49675f;
            int i27 = this.f49676g;
            int i28 = this.f49677h;
            int i29 = 0;
            int i30 = 0;
            while (i29 < 4) {
                int i31 = i30 + 1;
                int i32 = i28 + ((i24 << 5) | (i24 >>> 27)) + i(i25, i26, i27) + this.f49678i[i30] + 1518500249;
                int i33 = (i25 >>> 2) | (i25 << 30);
                int i34 = i31 + 1;
                int i35 = i27 + ((i32 << 5) | (i32 >>> 27)) + i(i24, i33, i26) + this.f49678i[i31] + 1518500249;
                int i36 = (i24 >>> 2) | (i24 << 30);
                int i37 = i34 + 1;
                int i38 = i26 + ((i35 << 5) | (i35 >>> 27)) + i(i32, i36, i33) + this.f49678i[i34] + 1518500249;
                i28 = (i32 >>> 2) | (i32 << 30);
                int i39 = i37 + 1;
                i25 = i33 + ((i38 << 5) | (i38 >>> 27)) + i(i35, i28, i36) + this.f49678i[i37] + 1518500249;
                i27 = (i35 >>> 2) | (i35 << 30);
                i24 = i36 + ((i25 << 5) | (i25 >>> 27)) + i(i38, i27, i28) + this.f49678i[i39] + 1518500249;
                i26 = (i38 >>> 2) | (i38 << 30);
                i29++;
                i30 = i39 + 1;
            }
            int i40 = 0;
            while (i40 < 4) {
                int i41 = i30 + 1;
                int l10 = i28 + ((i24 << 5) | (i24 >>> 27)) + l(i25, i26, i27) + this.f49678i[i30] + 1859775393;
                int i42 = (i25 >>> 2) | (i25 << 30);
                int i43 = i41 + 1;
                int l11 = i27 + ((l10 << 5) | (l10 >>> 27)) + l(i24, i42, i26) + this.f49678i[i41] + 1859775393;
                int i44 = (i24 >>> 2) | (i24 << 30);
                int i45 = i43 + 1;
                int l12 = i26 + ((l11 << 5) | (l11 >>> 27)) + l(l10, i44, i42) + this.f49678i[i43] + 1859775393;
                i28 = (l10 >>> 2) | (l10 << 30);
                int i46 = i45 + 1;
                i25 = i42 + ((l12 << 5) | (l12 >>> 27)) + l(l11, i28, i44) + this.f49678i[i45] + 1859775393;
                i27 = (l11 >>> 2) | (l11 << 30);
                i24 = i44 + ((i25 << 5) | (i25 >>> 27)) + l(l12, i27, i28) + this.f49678i[i46] + 1859775393;
                i26 = (l12 >>> 2) | (l12 << 30);
                i40++;
                i30 = i46 + 1;
            }
            int i47 = 0;
            while (i47 < 4) {
                int j10 = i28 + (((((i24 << 5) | (i24 >>> 27)) + j(i25, i26, i27)) + this.f49678i[i30]) - 1894007588);
                int j11 = i27 + (((((j10 << 5) | (j10 >>> 27)) + j(i24, i17, i26)) + this.f49678i[i16]) - 1894007588);
                int j12 = i26 + (((((j11 << 5) | (j11 >>> 27)) + j(j10, i19, i17)) + this.f49678i[i18]) - 1894007588);
                i28 = (j10 >>> 2) | (j10 << 30);
                i25 = ((i25 >>> 2) | (i25 << 30)) + (((((j12 << 5) | (j12 >>> 27)) + j(j11, i28, i19)) + this.f49678i[i20]) - 1894007588);
                i27 = (j11 >>> 2) | (j11 << 30);
                i24 = ((i24 >>> 2) | (i24 << 30)) + (((((i25 << 5) | (i25 >>> 27)) + j(j12, i27, i28)) + this.f49678i[i21]) - 1894007588);
                i26 = (j12 >>> 2) | (j12 << 30);
                i47++;
                i30 = i30 + 1 + 1 + 1 + 1 + 1;
            }
            int i48 = 0;
            while (i48 <= 3) {
                int l13 = i28 + (((((i24 << 5) | (i24 >>> 27)) + l(i25, i26, i27)) + this.f49678i[i30]) - 899497514);
                int l14 = i27 + (((((l13 << 5) | (l13 >>> 27)) + l(i24, i11, i26)) + this.f49678i[i10]) - 899497514);
                int l15 = i26 + (((((l14 << 5) | (l14 >>> 27)) + l(l13, i13, i11)) + this.f49678i[i12]) - 899497514);
                i28 = (l13 >>> 2) | (l13 << 30);
                i25 = ((i25 >>> 2) | (i25 << 30)) + (((((l15 << 5) | (l15 >>> 27)) + l(l14, i28, i13)) + this.f49678i[i14]) - 899497514);
                i27 = (l14 >>> 2) | (l14 << 30);
                i24 = ((i24 >>> 2) | (i24 << 30)) + (((((i25 << 5) | (i25 >>> 27)) + l(l15, i27, i28)) + this.f49678i[i15]) - 899497514);
                i26 = (l15 >>> 2) | (l15 << 30);
                i48++;
                i30 = i30 + 1 + 1 + 1 + 1 + 1;
            }
            this.f49673d += i24;
            this.f49674e += i25;
            this.f49675f += i26;
            this.f49676g += i27;
            this.f49677h += i28;
            this.f49679j = 0;
            for (int i49 = 0; i49 < 16; i49++) {
                this.f49678i[i49] = 0;
            }
        }

        @Override // om.a.AbstractC0655a
        protected void c(long j10) {
            if (this.f49679j > 14) {
                b();
            }
            int[] iArr = this.f49678i;
            iArr[14] = (int) (j10 >>> 32);
            iArr[15] = (int) (j10 & (-1));
        }

        @Override // om.a.AbstractC0655a
        protected void d(byte[] bArr, int i10) {
            int i11 = i10 + 1;
            int i12 = i11 + 1;
            int i13 = (bArr[i12 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (bArr[i10] << 24) | ((bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
            int[] iArr = this.f49678i;
            int i14 = this.f49679j;
            iArr[i14] = i13;
            int i15 = i14 + 1;
            this.f49679j = i15;
            if (i15 == 16) {
                b();
            }
        }

        @Override // om.a.AbstractC0655a
        public void e() {
            super.e();
            this.f49673d = 1732584193;
            this.f49674e = -271733879;
            this.f49675f = -1732584194;
            this.f49676g = 271733878;
            this.f49677h = -1009589776;
            this.f49679j = 0;
            int i10 = 0;
            while (true) {
                int[] iArr = this.f49678i;
                if (i10 != iArr.length) {
                    iArr[i10] = 0;
                    i10++;
                } else {
                    return;
                }
            }
        }

        public int h(byte[] bArr, int i10) {
            a();
            g.d(this.f49673d, bArr, i10);
            g.d(this.f49674e, bArr, i10 + 4);
            g.d(this.f49675f, bArr, i10 + 8);
            g.d(this.f49676g, bArr, i10 + 12);
            g.d(this.f49677h, bArr, i10 + 16);
            e();
            return 20;
        }

        public int k() {
            return 20;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(u uVar) {
        b bVar = new b();
        byte[] bArr = new byte[bVar.k()];
        try {
            byte[] g10 = uVar.g("DER");
            bVar.g(g10, 0, g10.length);
            bVar.h(bArr, 0);
            return bArr;
        } catch (IOException unused) {
            return new byte[0];
        }
    }
}
