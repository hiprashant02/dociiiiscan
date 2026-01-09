package um;
/* loaded from: classes5.dex */
public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private long[] f53825a;

    @Override // um.b
    public void a(byte[] bArr) {
        this.f53825a = d.d(bArr);
    }

    @Override // um.b
    public void b(long j10, byte[] bArr) {
        long[] l10 = d.l();
        if (j10 > 0) {
            long[] jArr = new long[2];
            d.f(this.f53825a, jArr);
            do {
                if ((1 & j10) != 0) {
                    d.j(l10, jArr);
                }
                d.m(jArr, jArr);
                j10 >>>= 1;
            } while (j10 > 0);
            d.b(l10, bArr);
        }
        d.b(l10, bArr);
    }
}
