package k9;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.InputStream;
/* compiled from: MergedStream.java */
/* loaded from: classes2.dex */
public final class d extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private final b f47529a;

    /* renamed from: b  reason: collision with root package name */
    private final InputStream f47530b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f47531c;

    /* renamed from: d  reason: collision with root package name */
    private int f47532d;

    /* renamed from: e  reason: collision with root package name */
    private final int f47533e;

    public d(b bVar, InputStream inputStream, byte[] bArr, int i10, int i11) {
        this.f47529a = bVar;
        this.f47530b = inputStream;
        this.f47531c = bArr;
        this.f47532d = i10;
        this.f47533e = i11;
    }

    private void b() {
        byte[] bArr = this.f47531c;
        if (bArr != null) {
            this.f47531c = null;
            b bVar = this.f47529a;
            if (bVar != null) {
                bVar.o(bArr);
            }
        }
    }

    @Override // java.io.InputStream
    public int available() {
        if (this.f47531c != null) {
            return this.f47533e - this.f47532d;
        }
        return this.f47530b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b();
        this.f47530b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        if (this.f47531c == null) {
            this.f47530b.mark(i10);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        if (this.f47531c == null && this.f47530b.markSupported()) {
            return true;
        }
        return false;
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.f47531c;
        if (bArr != null) {
            int i10 = this.f47532d;
            int i11 = i10 + 1;
            this.f47532d = i11;
            int i12 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i11 >= this.f47533e) {
                b();
            }
            return i12;
        }
        return this.f47530b.read();
    }

    @Override // java.io.InputStream
    public void reset() {
        if (this.f47531c == null) {
            this.f47530b.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        long j11;
        if (this.f47531c != null) {
            int i10 = this.f47533e;
            int i11 = this.f47532d;
            long j12 = i10 - i11;
            if (j12 > j10) {
                this.f47532d = i11 + ((int) j10);
                return j10;
            }
            b();
            j11 = j12 + 0;
            j10 -= j12;
        } else {
            j11 = 0;
        }
        if (j10 > 0) {
            return j11 + this.f47530b.skip(j10);
        }
        return j11;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = this.f47531c;
        if (bArr2 != null) {
            int i12 = this.f47533e;
            int i13 = this.f47532d;
            int i14 = i12 - i13;
            if (i11 > i14) {
                i11 = i14;
            }
            System.arraycopy(bArr2, i13, bArr, i10, i11);
            int i15 = this.f47532d + i11;
            this.f47532d = i15;
            if (i15 >= this.f47533e) {
                b();
            }
            return i11;
        }
        return this.f47530b.read(bArr, i10, i11);
    }
}
