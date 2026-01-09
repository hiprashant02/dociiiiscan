package ff;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
/* compiled from: StrictLineReader.java */
/* loaded from: classes4.dex */
class b implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f42593a;

    /* renamed from: b  reason: collision with root package name */
    private final Charset f42594b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f42595c;

    /* renamed from: d  reason: collision with root package name */
    private int f42596d;

    /* renamed from: e  reason: collision with root package name */
    private int f42597e;

    /* compiled from: StrictLineReader.java */
    /* loaded from: classes4.dex */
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
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, b.this.f42594b.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public b(InputStream inputStream, Charset charset) {
        this(inputStream, UserMetadata.MAX_INTERNAL_KEY_SIZE, charset);
    }

    private void c() {
        InputStream inputStream = this.f42593a;
        byte[] bArr = this.f42595c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f42596d = 0;
            this.f42597e = read;
            return;
        }
        throw new EOFException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f42593a) {
            if (this.f42595c != null) {
                this.f42595c = null;
                this.f42593a.close();
            }
        }
    }

    public String d() {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f42593a) {
            if (this.f42595c != null) {
                if (this.f42596d >= this.f42597e) {
                    c();
                }
                for (int i12 = this.f42596d; i12 != this.f42597e; i12++) {
                    byte[] bArr2 = this.f42595c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f42596d;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] == 13) {
                                String str = new String(bArr2, i13, i11 - i13, this.f42594b.name());
                                this.f42596d = i12 + 1;
                                return str;
                            }
                        }
                        i11 = i12;
                        String str2 = new String(bArr2, i13, i11 - i13, this.f42594b.name());
                        this.f42596d = i12 + 1;
                        return str2;
                    }
                }
                a aVar = new a((this.f42597e - this.f42596d) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f42595c;
                    int i14 = this.f42596d;
                    aVar.write(bArr3, i14, this.f42597e - i14);
                    this.f42597e = -1;
                    c();
                    i10 = this.f42596d;
                    while (i10 != this.f42597e) {
                        bArr = this.f42595c;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.f42596d;
                if (i10 != i15) {
                    aVar.write(bArr, i15, i10 - i15);
                }
                this.f42596d = i10 + 1;
                return aVar.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    public b(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i10 >= 0) {
            if (charset.equals(c.f42599a)) {
                this.f42593a = inputStream;
                this.f42594b = charset;
                this.f42595c = new byte[i10];
                return;
            }
            throw new IllegalArgumentException("Unsupported encoding");
        }
        throw new IllegalArgumentException("capacity <= 0");
    }
}
