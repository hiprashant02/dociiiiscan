package k9;

import com.facebook.spectrum.image.ImageSize;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
/* compiled from: UTF8Writer.java */
/* loaded from: classes2.dex */
public final class i extends Writer {

    /* renamed from: a  reason: collision with root package name */
    private final b f47561a;

    /* renamed from: b  reason: collision with root package name */
    private OutputStream f47562b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f47563c;

    /* renamed from: d  reason: collision with root package name */
    private final int f47564d;

    /* renamed from: e  reason: collision with root package name */
    private int f47565e;

    /* renamed from: f  reason: collision with root package name */
    private int f47566f;

    public i(b bVar, OutputStream outputStream) {
        this.f47561a = bVar;
        this.f47562b = outputStream;
        byte[] h10 = bVar.h();
        this.f47563c = h10;
        this.f47564d = h10.length - 4;
        this.f47565e = 0;
    }

    protected static void c(int i10) {
        throw new IOException(d(i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String d(int i10) {
        if (i10 > 1114111) {
            return "Illegal character point (0x" + Integer.toHexString(i10) + ") to output; max is 0x10FFFF as per RFC 4627";
        } else if (i10 >= 55296) {
            if (i10 <= 56319) {
                return "Unmatched first part of surrogate pair (0x" + Integer.toHexString(i10) + ")";
            }
            return "Unmatched second part of surrogate pair (0x" + Integer.toHexString(i10) + ")";
        } else {
            return "Illegal character point (0x" + Integer.toHexString(i10) + ") to output";
        }
    }

    protected int b(int i10) {
        int i11 = this.f47566f;
        this.f47566f = 0;
        if (i10 >= 56320 && i10 <= 57343) {
            return ((i11 - 55296) << 10) + ImageSize.MAX_IMAGE_SIDE_DIMENSION + (i10 - 56320);
        }
        throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(i11) + ", second 0x" + Integer.toHexString(i10) + "; illegal combination");
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        OutputStream outputStream = this.f47562b;
        if (outputStream != null) {
            int i10 = this.f47565e;
            if (i10 > 0) {
                outputStream.write(this.f47563c, 0, i10);
                this.f47565e = 0;
            }
            OutputStream outputStream2 = this.f47562b;
            this.f47562b = null;
            byte[] bArr = this.f47563c;
            if (bArr != null) {
                this.f47563c = null;
                this.f47561a.q(bArr);
            }
            outputStream2.close();
            int i11 = this.f47566f;
            this.f47566f = 0;
            if (i11 > 0) {
                c(i11);
            }
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        OutputStream outputStream = this.f47562b;
        if (outputStream != null) {
            int i10 = this.f47565e;
            if (i10 > 0) {
                outputStream.write(this.f47563c, 0, i10);
                this.f47565e = 0;
            }
            this.f47562b.flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c10) {
        write(c10);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0025, code lost:
        continue;
     */
    @Override // java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(char[] r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k9.i.write(char[], int, int):void");
    }

    @Override // java.io.Writer
    public void write(int i10) {
        int i11;
        if (this.f47566f > 0) {
            i10 = b(i10);
        } else if (i10 >= 55296 && i10 <= 57343) {
            if (i10 > 56319) {
                c(i10);
            }
            this.f47566f = i10;
            return;
        }
        int i12 = this.f47565e;
        if (i12 >= this.f47564d) {
            this.f47562b.write(this.f47563c, 0, i12);
            this.f47565e = 0;
        }
        if (i10 < 128) {
            byte[] bArr = this.f47563c;
            int i13 = this.f47565e;
            this.f47565e = i13 + 1;
            bArr[i13] = (byte) i10;
            return;
        }
        int i14 = this.f47565e;
        if (i10 < 2048) {
            byte[] bArr2 = this.f47563c;
            int i15 = i14 + 1;
            bArr2[i14] = (byte) ((i10 >> 6) | 192);
            i11 = i15 + 1;
            bArr2[i15] = (byte) ((i10 & 63) | 128);
        } else if (i10 <= 65535) {
            byte[] bArr3 = this.f47563c;
            int i16 = i14 + 1;
            bArr3[i14] = (byte) ((i10 >> 12) | 224);
            int i17 = i16 + 1;
            bArr3[i16] = (byte) (((i10 >> 6) & 63) | 128);
            bArr3[i17] = (byte) ((i10 & 63) | 128);
            i11 = i17 + 1;
        } else {
            if (i10 > 1114111) {
                c(i10);
            }
            byte[] bArr4 = this.f47563c;
            int i18 = i14 + 1;
            bArr4[i14] = (byte) ((i10 >> 18) | 240);
            int i19 = i18 + 1;
            bArr4[i18] = (byte) (((i10 >> 12) & 63) | 128);
            int i20 = i19 + 1;
            bArr4[i19] = (byte) (((i10 >> 6) & 63) | 128);
            i11 = i20 + 1;
            bArr4[i20] = (byte) ((i10 & 63) | 128);
        }
        this.f47565e = i11;
    }

    @Override // java.io.Writer
    public void write(String str) {
        write(str, 0, str.length());
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0029, code lost:
        continue;
     */
    @Override // java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(java.lang.String r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k9.i.write(java.lang.String, int, int):void");
    }
}
