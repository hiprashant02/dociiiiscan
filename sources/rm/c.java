package rm;
/* loaded from: classes5.dex */
public abstract class c implements org.bouncycastle.crypto.f {

    /* renamed from: o  reason: collision with root package name */
    static final long[] f52035o = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* renamed from: c  reason: collision with root package name */
    private long f52038c;

    /* renamed from: d  reason: collision with root package name */
    private long f52039d;

    /* renamed from: e  reason: collision with root package name */
    protected long f52040e;

    /* renamed from: f  reason: collision with root package name */
    protected long f52041f;

    /* renamed from: g  reason: collision with root package name */
    protected long f52042g;

    /* renamed from: h  reason: collision with root package name */
    protected long f52043h;

    /* renamed from: i  reason: collision with root package name */
    protected long f52044i;

    /* renamed from: j  reason: collision with root package name */
    protected long f52045j;

    /* renamed from: k  reason: collision with root package name */
    protected long f52046k;

    /* renamed from: l  reason: collision with root package name */
    protected long f52047l;

    /* renamed from: n  reason: collision with root package name */
    private int f52049n;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f52036a = new byte[8];

    /* renamed from: m  reason: collision with root package name */
    private long[] f52048m = new long[80];

    /* renamed from: b  reason: collision with root package name */
    private int f52037b = 0;

    /* JADX INFO: Access modifiers changed from: protected */
    public c() {
        r();
    }

    private long g(long j10, long j11, long j12) {
        return ((~j10) & j12) ^ (j11 & j10);
    }

    private long h(long j10, long j11, long j12) {
        return ((j10 & j12) ^ (j10 & j11)) ^ (j11 & j12);
    }

    private long i(long j10) {
        return (j10 >>> 7) ^ (((j10 << 63) | (j10 >>> 1)) ^ ((j10 << 56) | (j10 >>> 8)));
    }

    private long j(long j10) {
        return (j10 >>> 6) ^ (((j10 << 45) | (j10 >>> 19)) ^ ((j10 << 3) | (j10 >>> 61)));
    }

    private long k(long j10) {
        return ((j10 >>> 39) | (j10 << 25)) ^ (((j10 << 36) | (j10 >>> 28)) ^ ((j10 << 30) | (j10 >>> 34)));
    }

    private long l(long j10) {
        return ((j10 >>> 41) | (j10 << 23)) ^ (((j10 << 50) | (j10 >>> 14)) ^ ((j10 << 46) | (j10 >>> 18)));
    }

    private void m() {
        long j10 = this.f52038c;
        if (j10 > 2305843009213693951L) {
            this.f52039d += j10 >>> 61;
            this.f52038c = j10 & 2305843009213693951L;
        }
    }

    @Override // org.bouncycastle.crypto.f
    public void c(byte b10) {
        byte[] bArr = this.f52036a;
        int i10 = this.f52037b;
        int i11 = i10 + 1;
        this.f52037b = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            q(bArr, 0);
            this.f52037b = 0;
        }
        this.f52038c++;
    }

    @Override // org.bouncycastle.crypto.f
    public void e(byte[] bArr, int i10, int i11) {
        while (this.f52037b != 0 && i11 > 0) {
            c(bArr[i10]);
            i10++;
            i11--;
        }
        while (i11 > this.f52036a.length) {
            q(bArr, i10);
            byte[] bArr2 = this.f52036a;
            i10 += bArr2.length;
            i11 -= bArr2.length;
            this.f52038c += bArr2.length;
        }
        while (i11 > 0) {
            c(bArr[i10]);
            i10++;
            i11--;
        }
    }

    public void n() {
        m();
        long j10 = this.f52038c << 3;
        long j11 = this.f52039d;
        byte b10 = Byte.MIN_VALUE;
        while (true) {
            c(b10);
            if (this.f52037b != 0) {
                b10 = 0;
            } else {
                p(j10, j11);
                o();
                return;
            }
        }
    }

    protected void o() {
        m();
        for (int i10 = 16; i10 <= 79; i10++) {
            long[] jArr = this.f52048m;
            long j10 = j(jArr[i10 - 2]);
            long[] jArr2 = this.f52048m;
            jArr[i10] = j10 + jArr2[i10 - 7] + i(jArr2[i10 - 15]) + this.f52048m[i10 - 16];
        }
        long j11 = this.f52040e;
        long j12 = this.f52041f;
        long j13 = this.f52042g;
        long j14 = this.f52043h;
        long j15 = this.f52044i;
        long j16 = this.f52045j;
        long j17 = this.f52046k;
        long j18 = j16;
        long j19 = j14;
        int i11 = 0;
        long j20 = j12;
        long j21 = j13;
        long j22 = j15;
        int i12 = 0;
        long j23 = this.f52047l;
        long j24 = j11;
        long j25 = j17;
        while (i12 < 10) {
            long j26 = j22;
            long[] jArr3 = f52035o;
            int i13 = i11 + 1;
            long l10 = j23 + l(j22) + g(j22, j18, j25) + jArr3[i11] + this.f52048m[i11];
            long j27 = j19 + l10;
            long k10 = l10 + k(j24) + h(j24, j20, j21);
            int i14 = i13 + 1;
            long l11 = j25 + l(j27) + g(j27, j26, j18) + jArr3[i13] + this.f52048m[i13];
            long j28 = j21 + l11;
            long k11 = l11 + k(k10) + h(k10, j24, j20);
            int i15 = i14 + 1;
            long l12 = j18 + l(j28) + g(j28, j27, j26) + jArr3[i14] + this.f52048m[i14];
            long j29 = j20 + l12;
            long k12 = l12 + k(k11) + h(k11, k10, j24);
            int i16 = i15 + 1;
            long l13 = j26 + l(j29) + g(j29, j28, j27) + jArr3[i15] + this.f52048m[i15];
            long j30 = j24 + l13;
            long k13 = l13 + k(k12) + h(k12, k11, k10);
            int i17 = i16 + 1;
            long l14 = j27 + l(j30) + g(j30, j29, j28) + jArr3[i16] + this.f52048m[i16];
            long j31 = k10 + l14;
            long k14 = l14 + k(k13) + h(k13, k12, k11);
            int i18 = i17 + 1;
            long l15 = j28 + l(j31) + g(j31, j30, j29) + jArr3[i17] + this.f52048m[i17];
            long j32 = k11 + l15;
            long k15 = l15 + k(k14) + h(k14, k13, k12);
            j25 = j32;
            int i19 = i18 + 1;
            long l16 = j29 + l(j32) + g(j32, j31, j30) + jArr3[i18] + this.f52048m[i18];
            long j33 = k12 + l16;
            j18 = j33;
            j20 = l16 + k(k15) + h(k15, k14, k13);
            long l17 = j30 + l(j33) + g(j33, j25, j31) + jArr3[i19] + this.f52048m[i19];
            long k16 = l17 + k(j20) + h(j20, k15, k14);
            i12++;
            j22 = k13 + l17;
            j21 = k15;
            j23 = j31;
            j19 = k14;
            i11 = i19 + 1;
            j24 = k16;
        }
        this.f52040e += j24;
        this.f52041f += j20;
        this.f52042g += j21;
        this.f52043h += j19;
        this.f52044i += j22;
        this.f52045j += j18;
        this.f52046k += j25;
        this.f52047l += j23;
        this.f52049n = 0;
        for (int i20 = 0; i20 < 16; i20++) {
            this.f52048m[i20] = 0;
        }
    }

    protected void p(long j10, long j11) {
        if (this.f52049n > 14) {
            o();
        }
        long[] jArr = this.f52048m;
        jArr[14] = j11;
        jArr[15] = j10;
    }

    protected void q(byte[] bArr, int i10) {
        this.f52048m[this.f52049n] = oo.g.b(bArr, i10);
        int i11 = this.f52049n + 1;
        this.f52049n = i11;
        if (i11 == 16) {
            o();
        }
    }

    public void r() {
        this.f52038c = 0L;
        this.f52039d = 0L;
        int i10 = 0;
        this.f52037b = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f52036a;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.f52049n = 0;
        while (true) {
            long[] jArr = this.f52048m;
            if (i10 != jArr.length) {
                jArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }
}
