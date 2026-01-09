package pm;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;
/* loaded from: classes5.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.asn1.q f50473a;

    /* renamed from: b  reason: collision with root package name */
    protected InputStream f50474b;

    /* loaded from: classes5.dex */
    private static class a extends FilterInputStream {
        a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            if (i11 == 0) {
                return 0;
            }
            int d10 = qo.a.d(((FilterInputStream) this).in, bArr, i10, i11);
            if (d10 <= 0) {
                return -1;
            }
            return d10;
        }
    }

    public i(org.bouncycastle.asn1.q qVar, InputStream inputStream) {
        this(qVar, inputStream, 32768);
    }

    public InputStream a() {
        return this.f50474b;
    }

    public i(org.bouncycastle.asn1.q qVar, InputStream inputStream, int i10) {
        this.f50473a = qVar;
        this.f50474b = new a(new BufferedInputStream(inputStream, i10));
    }
}
