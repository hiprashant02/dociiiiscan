package um;

import com.inmobi.commons.core.configs.AdConfig;
import java.lang.reflect.Array;
import oo.g;
/* loaded from: classes5.dex */
public class e implements c {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f53826a;

    /* renamed from: b  reason: collision with root package name */
    private long[][] f53827b;

    @Override // um.c
    public void a(byte[] bArr) {
        if (this.f53827b == null) {
            this.f53827b = (long[][]) Array.newInstance(Long.TYPE, 256, 2);
        } else if (d.a(this.f53826a, bArr) != 0) {
            return;
        }
        byte[] bArr2 = new byte[16];
        this.f53826a = bArr2;
        d.e(bArr, bArr2);
        d.c(this.f53826a, this.f53827b[1]);
        long[] jArr = this.f53827b[1];
        d.k(jArr, jArr);
        for (int i10 = 2; i10 < 256; i10 += 2) {
            long[][] jArr2 = this.f53827b;
            d.g(jArr2[i10 >> 1], jArr2[i10]);
            long[][] jArr3 = this.f53827b;
            d.s(jArr3[i10], jArr3[1], jArr3[i10 + 1]);
        }
    }

    @Override // um.c
    public void b(byte[] bArr) {
        long[] jArr = this.f53827b[bArr[15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        long j10 = jArr[0];
        long j11 = jArr[1];
        for (int i10 = 14; i10 >= 0; i10--) {
            long[] jArr2 = this.f53827b[bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
            long j12 = j11 << 56;
            j11 = ((j11 >>> 8) | (j10 << 56)) ^ jArr2[1];
            j10 = (((((j10 >>> 8) ^ jArr2[0]) ^ j12) ^ (j12 >>> 1)) ^ (j12 >>> 2)) ^ (j12 >>> 7);
        }
        g.j(j10, bArr, 0);
        g.j(j11, bArr, 8);
    }
}
