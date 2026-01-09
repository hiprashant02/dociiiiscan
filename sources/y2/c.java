package y2;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
/* compiled from: StrictLineReader.java */
/* loaded from: classes.dex */
class c implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f55026a;

    /* renamed from: b  reason: collision with root package name */
    private final Charset f55027b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f55028c;

    /* renamed from: d  reason: collision with root package name */
    private int f55029d;

    /* renamed from: e  reason: collision with root package name */
    private int f55030e;

    /* compiled from: StrictLineReader.java */
    /* loaded from: classes.dex */
    class a extends ByteArrayOutputStream {
        a(int i10) {
            super(i10);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i10 = ((ByteArrayOutputStream) this).count;
            if (i10 > 0 && ((ByteArrayOutputStream) this).buf[i10 - 1] == 13) {
                i10--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, c.this.f55027b.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public c(InputStream inputStream, Charset charset) {
        this(inputStream, UserMetadata.MAX_INTERNAL_KEY_SIZE, charset);
    }

    private void c() {
        InputStream inputStream = this.f55026a;
        byte[] bArr = this.f55028c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f55029d = 0;
            this.f55030e = read;
            return;
        }
        throw new EOFException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f55026a) {
            if (this.f55028c != null) {
                this.f55028c = null;
                this.f55026a.close();
            }
        }
    }

    public boolean d() {
        if (this.f55030e == -1) {
            return true;
        }
        return false;
    }

    public String f() {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f55026a) {
            if (this.f55028c != null) {
                if (this.f55029d >= this.f55030e) {
                    c();
                }
                for (int i12 = this.f55029d; i12 != this.f55030e; i12++) {
                    byte[] bArr2 = this.f55028c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f55029d;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] == 13) {
                                String str = new String(bArr2, i13, i11 - i13, this.f55027b.name());
                                this.f55029d = i12 + 1;
                                return str;
                            }
                        }
                        i11 = i12;
                        String str2 = new String(bArr2, i13, i11 - i13, this.f55027b.name());
                        this.f55029d = i12 + 1;
                        return str2;
                    }
                }
                a aVar = new a((this.f55030e - this.f55029d) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f55028c;
                    int i14 = this.f55029d;
                    aVar.write(bArr3, i14, this.f55030e - i14);
                    this.f55030e = -1;
                    c();
                    i10 = this.f55029d;
                    while (i10 != this.f55030e) {
                        bArr = this.f55028c;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.f55029d;
                if (i10 != i15) {
                    aVar.write(bArr, i15, i10 - i15);
                }
                this.f55029d = i10 + 1;
                return aVar.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    public c(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i10 >= 0) {
            if (charset.equals(d.f55032a)) {
                this.f55026a = inputStream;
                this.f55027b = charset;
                this.f55028c = new byte[i10];
                return;
            }
            throw new IllegalArgumentException("Unsupported encoding");
        }
        throw new IllegalArgumentException("capacity <= 0");
    }
}
