package com.bytedance.sdk.component.QlQ.zJ.Ry.Ry;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
class zJ implements Closeable {
    private int LbE;
    private int QlQ;
    private final InputStream Ry;
    private final Charset tU;
    private byte[] zJ;

    public zJ(InputStream inputStream, Charset charset) {
        this(inputStream, UserMetadata.MAX_INTERNAL_KEY_SIZE, charset);
    }

    private void zJ() {
        InputStream inputStream = this.Ry;
        byte[] bArr = this.zJ;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.LbE = 0;
            this.QlQ = read;
            return;
        }
        throw new EOFException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.Ry) {
            if (this.zJ != null) {
                this.zJ = null;
                this.Ry.close();
            }
        }
    }

    public boolean tU() {
        if (this.QlQ == -1) {
            return true;
        }
        return false;
    }

    public zJ(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i10 >= 0) {
            if (charset.equals(LbE.Ry)) {
                this.Ry = inputStream;
                this.tU = charset;
                this.zJ = new byte[i10];
                return;
            }
            throw new IllegalArgumentException("Unsupported encoding");
        }
        throw new IllegalArgumentException("capacity <= 0");
    }

    public String Ry() {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.Ry) {
            if (this.zJ != null) {
                if (this.LbE >= this.QlQ) {
                    zJ();
                }
                for (int i12 = this.LbE; i12 != this.QlQ; i12++) {
                    byte[] bArr2 = this.zJ;
                    if (bArr2[i12] == 10) {
                        int i13 = this.LbE;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] == 13) {
                                String str = new String(bArr2, i13, i11 - i13, this.tU.name());
                                this.LbE = i12 + 1;
                                return str;
                            }
                        }
                        i11 = i12;
                        String str2 = new String(bArr2, i13, i11 - i13, this.tU.name());
                        this.LbE = i12 + 1;
                        return str2;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.QlQ - this.LbE) + 80) { // from class: com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.zJ.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        int i14 = ((ByteArrayOutputStream) this).count;
                        if (i14 > 0 && ((ByteArrayOutputStream) this).buf[i14 - 1] == 13) {
                            i14--;
                        }
                        try {
                            return new String(((ByteArrayOutputStream) this).buf, 0, i14, zJ.this.tU.name());
                        } catch (UnsupportedEncodingException e10) {
                            throw new AssertionError(e10);
                        }
                    }
                };
                loop1: while (true) {
                    byte[] bArr3 = this.zJ;
                    int i14 = this.LbE;
                    byteArrayOutputStream.write(bArr3, i14, this.QlQ - i14);
                    this.QlQ = -1;
                    zJ();
                    i10 = this.LbE;
                    while (i10 != this.QlQ) {
                        bArr = this.zJ;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.LbE;
                if (i10 != i15) {
                    byteArrayOutputStream.write(bArr, i15, i10 - i15);
                }
                this.LbE = i10 + 1;
                return byteArrayOutputStream.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }
}
