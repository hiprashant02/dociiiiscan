package qn;
/* loaded from: classes5.dex */
class j extends k {
    public j(int i10) {
        super(i10);
    }

    private short f(short s10, short s11) {
        long[] jArr = {2301339409586323456L, 4494803534348288L, 8778913153024L, 17146314752L, 33423360, 122880};
        long j10 = s10;
        long j11 = s11;
        long j12 = (j11 << 18) * (64 & j10);
        long j13 = j10 ^ (j10 << 21);
        long j14 = ((j11 * (j13 & 8589934624L)) << 15) ^ (((((j12 ^ ((268435457 & j13) * j11)) ^ (((536870914 & j13) * j11) << 3)) ^ (((1073741828 & j13) * j11) << 6)) ^ (((2147483656L & j13) * j11) << 9)) ^ (((4294967312L & j13) * j11) << 12));
        for (int i10 = 0; i10 < 6; i10++) {
            long j15 = jArr[i10] & j14;
            j14 ^= (j15 >> 13) ^ (((j15 >> 9) ^ (j15 >> 10)) ^ (j15 >> 12));
        }
        return (short) (j14 & this.f51243b);
    }

    private short g(short s10, short s11) {
        long[] jArr = {137170518016L, 267911168, 516096};
        long j10 = s10;
        long j11 = s11;
        long j12 = (j11 << 6) * (64 & j10);
        long j13 = j10 ^ (j10 << 7);
        long j14 = ((j11 * (j13 & 524320)) << 5) ^ (((((j12 ^ ((16385 & j13) * j11)) ^ (((32770 & j13) * j11) << 1)) ^ (((65540 & j13) * j11) << 2)) ^ (((131080 & j13) * j11) << 3)) ^ (((262160 & j13) * j11) << 4));
        for (int i10 = 0; i10 < 3; i10++) {
            long j15 = jArr[i10] & j14;
            j14 ^= (j15 >> 13) ^ (((j15 >> 9) ^ (j15 >> 10)) ^ (j15 >> 12));
        }
        return (short) (j14 & this.f51243b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // qn.k
    public short b(short s10) {
        return d(s10, (short) 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // qn.k
    public short c(short s10, short s11) {
        long j10;
        long j11 = s10;
        long j12 = s11;
        long j13 = (1 & j12) * j11;
        for (int i10 = 1; i10 < this.f51242a; i10++) {
            j13 ^= ((1 << i10) & j12) * j11;
        }
        long j14 = 33488896 & j13;
        long j15 = 57344 & (((j14 >> 13) ^ (((j14 >> 9) ^ (j14 >> 10)) ^ (j14 >> 12))) ^ j13);
        return (short) ((j10 ^ ((((j15 >> 10) ^ (j15 >> 9)) ^ (j15 >> 12)) ^ (j15 >> 13))) & this.f51243b);
    }

    protected short d(short s10, short s11) {
        short g10 = g(s10, s10);
        short f10 = f(g10, g10);
        return g(f(e(f(e(f10), f10)), f10), s11);
    }

    protected short e(short s10) {
        long[] jArr = {1229782938247303441L, 217020518514230019L, 4222189076152335L, 1095216660735L};
        long[] jArr2 = {561850441793536L, 1097364144128L, 2143289344, 4186112};
        long j10 = s10;
        long j11 = (j10 | (j10 << 24)) & jArr[3];
        long j12 = (j11 | (j11 << 12)) & jArr[2];
        long j13 = (j12 | (j12 << 6)) & jArr[1];
        long j14 = (j13 | (j13 << 3)) & jArr[0];
        for (int i10 = 0; i10 < 4; i10++) {
            long j15 = jArr2[i10] & j14;
            j14 ^= (j15 >> 13) ^ (((j15 >> 9) ^ (j15 >> 10)) ^ (j15 >> 12));
        }
        return (short) (this.f51243b & j14);
    }
}
