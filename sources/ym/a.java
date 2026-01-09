package ym;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import org.bouncycastle.crypto.io.InvalidCipherTextIOException;
/* loaded from: classes5.dex */
public class a extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    private final Cipher f55386a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f55387b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f55388c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f55389d;

    /* renamed from: e  reason: collision with root package name */
    private int f55390e;

    /* renamed from: f  reason: collision with root package name */
    private int f55391f;

    public a(InputStream inputStream, Cipher cipher) {
        super(inputStream);
        this.f55387b = new byte[512];
        this.f55388c = false;
        this.f55386a = cipher;
    }

    private byte[] b() {
        try {
            if (!this.f55388c) {
                this.f55388c = true;
                return this.f55386a.doFinal();
            }
            return null;
        } catch (GeneralSecurityException e10) {
            throw new InvalidCipherTextIOException("Error finalising cipher", e10);
        }
    }

    private int c() {
        if (this.f55388c) {
            return -1;
        }
        this.f55391f = 0;
        this.f55390e = 0;
        while (true) {
            int i10 = this.f55390e;
            if (i10 == 0) {
                int read = ((FilterInputStream) this).in.read(this.f55387b);
                if (read == -1) {
                    byte[] b10 = b();
                    this.f55389d = b10;
                    if (b10 == null || b10.length == 0) {
                        return -1;
                    }
                    int length = b10.length;
                    this.f55390e = length;
                    return length;
                }
                byte[] update = this.f55386a.update(this.f55387b, 0, read);
                this.f55389d = update;
                if (update != null) {
                    this.f55390e = update.length;
                }
            } else {
                return i10;
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return this.f55390e - this.f55391f;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            ((FilterInputStream) this).in.close();
            this.f55391f = 0;
            this.f55390e = 0;
        } finally {
            if (!this.f55388c) {
                b();
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (this.f55391f < this.f55390e || c() >= 0) {
            byte[] bArr = this.f55389d;
            int i10 = this.f55391f;
            this.f55391f = i10 + 1;
            return bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
        return -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) {
        if (j10 <= 0) {
            return 0L;
        }
        int min = (int) Math.min(j10, available());
        this.f55391f += min;
        return min;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (this.f55391f < this.f55390e || c() >= 0) {
            int min = Math.min(i11, available());
            System.arraycopy(this.f55389d, this.f55391f, bArr, i10, min);
            this.f55391f += min;
            return min;
        }
        return -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i10) {
    }
}
