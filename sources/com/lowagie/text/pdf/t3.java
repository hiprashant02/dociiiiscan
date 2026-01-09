package com.lowagie.text.pdf;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.inmobi.commons.core.configs.AdConfig;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.URL;
/* compiled from: RandomAccessFileOrArray.java */
/* loaded from: classes4.dex */
public class t3 implements DataInput, Closeable {

    /* renamed from: a  reason: collision with root package name */
    c0 f29963a;

    /* renamed from: b  reason: collision with root package name */
    RandomAccessFile f29964b;

    /* renamed from: c  reason: collision with root package name */
    boolean f29965c;

    /* renamed from: d  reason: collision with root package name */
    String f29966d;

    /* renamed from: e  reason: collision with root package name */
    byte[] f29967e;

    /* renamed from: f  reason: collision with root package name */
    int f29968f;

    /* renamed from: g  reason: collision with root package name */
    byte f29969g;

    /* renamed from: h  reason: collision with root package name */
    boolean f29970h;

    /* renamed from: i  reason: collision with root package name */
    private int f29971i;

    public t3(String str) {
        this(str, false, com.lowagie.text.i.f28913t);
    }

    public static byte[] b(InputStream inputStream) {
        byte[] bArr = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = inputStream.read(bArr);
            if (read < 1) {
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    public int c() {
        int i10;
        int i11;
        long g10;
        d();
        boolean z10 = this.f29970h;
        if (this.f29967e == null) {
            if (this.f29965c) {
                g10 = this.f29964b.getFilePointer();
            } else {
                g10 = this.f29963a.g();
            }
            i10 = ((int) g10) - (z10 ? 1 : 0);
            i11 = this.f29971i;
        } else {
            i10 = this.f29968f - (z10 ? 1 : 0);
            i11 = this.f29971i;
        }
        return i10 - i11;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f29970h = false;
        c0 c0Var = this.f29963a;
        if (c0Var != null) {
            c0Var.f();
            this.f29963a = null;
            this.f29965c = true;
            return;
        }
        RandomAccessFile randomAccessFile = this.f29964b;
        if (randomAccessFile != null) {
            randomAccessFile.close();
            this.f29964b = null;
        }
    }

    protected void d() {
        if (this.f29966d != null && this.f29963a == null && this.f29964b == null) {
            n();
        }
    }

    public int f() {
        int length;
        int i10;
        long k10;
        byte[] bArr = this.f29967e;
        if (bArr == null) {
            d();
            if (this.f29965c) {
                k10 = this.f29964b.length();
            } else {
                k10 = this.f29963a.k();
            }
            length = (int) k10;
            i10 = this.f29971i;
        } else {
            length = bArr.length;
            i10 = this.f29971i;
        }
        return length - i10;
    }

    public void k(byte b10) {
        this.f29969g = b10;
        this.f29970h = true;
    }

    public void n() {
        String str = this.f29966d;
        if (str != null && this.f29963a == null && this.f29964b == null) {
            if (this.f29965c) {
                this.f29964b = new RandomAccessFile(this.f29966d, "r");
            } else {
                this.f29963a = new c0(str, "r");
            }
        }
        t(0);
    }

    public final int q() {
        int read = read();
        int read2 = read();
        int read3 = read();
        int read4 = read();
        if ((read | read2 | read3 | read4) >= 0) {
            return (read4 << 24) + (read3 << 16) + (read2 << 8) + (read << 0);
        }
        throw new EOFException();
    }

    public final short r() {
        int read = read();
        int read2 = read();
        if ((read | read2) >= 0) {
            return (short) ((read2 << 8) + (read << 0));
        }
        throw new EOFException();
    }

    public int read() {
        byte b10;
        if (this.f29970h) {
            this.f29970h = false;
            b10 = this.f29969g;
        } else {
            byte[] bArr = this.f29967e;
            if (bArr == null) {
                return this.f29965c ? this.f29964b.read() : this.f29963a.l();
            }
            int i10 = this.f29968f;
            if (i10 >= bArr.length) {
                return -1;
            }
            this.f29968f = i10 + 1;
            b10 = bArr[i10];
        }
        return b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // java.io.DataInput
    public boolean readBoolean() {
        int read = read();
        if (read >= 0) {
            if (read != 0) {
                return true;
            }
            return false;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public byte readByte() {
        int read = read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public char readChar() {
        int read = read();
        int read2 = read();
        if ((read | read2) >= 0) {
            return (char) ((read << 8) + read2);
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) {
        readFully(bArr, 0, bArr.length);
    }

    @Override // java.io.DataInput
    public int readInt() {
        int read = read();
        int read2 = read();
        int read3 = read();
        int read4 = read();
        if ((read | read2 | read3 | read4) >= 0) {
            return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public String readLine() {
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        int i10 = -1;
        while (!z10) {
            i10 = read();
            if (i10 != -1 && i10 != 10) {
                if (i10 != 13) {
                    sb2.append((char) i10);
                } else {
                    int c10 = c();
                    if (read() != 10) {
                        t(c10);
                    }
                }
            }
            z10 = true;
        }
        if (i10 == -1 && sb2.length() == 0) {
            return null;
        }
        return sb2.toString();
    }

    @Override // java.io.DataInput
    public long readLong() {
        return (readInt() << 32) + (readInt() & 4294967295L);
    }

    @Override // java.io.DataInput
    public short readShort() {
        int read = read();
        int read2 = read();
        if ((read | read2) >= 0) {
            return (short) ((read << 8) + read2);
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public String readUTF() {
        return DataInputStream.readUTF(this);
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() {
        int read = read();
        if (read >= 0) {
            return read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() {
        int read = read();
        int read2 = read();
        if ((read | read2) >= 0) {
            return (read << 8) + read2;
        }
        throw new EOFException();
    }

    public final int s() {
        int read = read();
        int read2 = read();
        if ((read | read2) >= 0) {
            return (read2 << 8) + (read << 0);
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public int skipBytes(int i10) {
        int i11 = 0;
        if (i10 <= 0) {
            return 0;
        }
        if (this.f29970h) {
            this.f29970h = false;
            i11 = 1;
            if (i10 == 1) {
                return 1;
            }
            i10--;
        }
        int c10 = c();
        int f10 = f();
        int i12 = i10 + c10;
        if (i12 <= f10) {
            f10 = i12;
        }
        t(f10);
        return (f10 - c10) + i11;
    }

    public void t(int i10) {
        int i11 = i10 + this.f29971i;
        this.f29970h = false;
        if (this.f29967e == null) {
            d();
            if (this.f29965c) {
                this.f29964b.seek(i11);
                return;
            } else {
                this.f29963a.n(i11);
                return;
            }
        }
        this.f29968f = i11;
    }

    public void u(int i10) {
        this.f29971i = i10;
    }

    public t3(String str, boolean z10, boolean z11) {
        InputStream z12;
        this.f29970h = false;
        this.f29971i = 0;
        this.f29965c = z11;
        File file = new File(str);
        if (!file.exists() && com.lowagie.text.m.f(str)) {
            str = (String) com.lowagie.text.m.e().c(str);
            file = new File(str);
        }
        if (file.canRead()) {
            if (z10) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    this.f29967e = b(fileInputStream);
                    fileInputStream.close();
                    return;
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            this.f29966d = str;
            if (z11) {
                this.f29964b = new RandomAccessFile(str, "r");
            } else {
                this.f29963a = new c0(str, "r");
            }
        } else if (!str.startsWith("file:/") && !str.startsWith("http://") && !str.startsWith(AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX) && !str.startsWith("jar:") && !str.startsWith("wsjar:")) {
            if (CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR.equals(str)) {
                z12 = System.in;
            } else {
                z12 = c.z(str);
            }
            if (z12 != null) {
                try {
                    this.f29967e = b(z12);
                    try {
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                } finally {
                    try {
                        z12.close();
                    } catch (IOException unused2) {
                    }
                }
            }
            throw new IOException(p003if.a.c("1.not.found.as.file.or.resource", str));
        } else {
            InputStream openStream = new URL(str).openStream();
            try {
                this.f29967e = b(openStream);
                if (openStream != null) {
                    openStream.close();
                }
            } catch (Throwable th4) {
                if (openStream != null) {
                    try {
                        openStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                }
                throw th4;
            }
        }
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        do {
            int read = read(bArr, i10 + i12, i11 - i12);
            if (read < 0) {
                throw new EOFException();
            }
            i12 += read;
        } while (i12 < i11);
    }

    public int read(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        if (i11 == 0) {
            return 0;
        }
        if (this.f29970h) {
            this.f29970h = false;
            i12 = 1;
            if (i11 == 1) {
                bArr[i10] = this.f29969g;
                return 1;
            }
            bArr[i10] = this.f29969g;
            i11--;
            i10++;
        }
        byte[] bArr2 = this.f29967e;
        if (bArr2 == null) {
            return (this.f29965c ? this.f29964b.read(bArr, i10, i11) : this.f29963a.m(bArr, i10, i11)) + i12;
        }
        int i13 = this.f29968f;
        if (i13 >= bArr2.length) {
            return -1;
        }
        if (i13 + i11 > bArr2.length) {
            i11 = bArr2.length - i13;
        }
        System.arraycopy(bArr2, i13, bArr, i10, i11);
        this.f29968f += i11;
        return i11 + i12;
    }

    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public t3(InputStream inputStream) {
        this.f29970h = false;
        this.f29971i = 0;
        this.f29967e = b(inputStream);
    }

    public t3(byte[] bArr) {
        this.f29970h = false;
        this.f29971i = 0;
        this.f29967e = bArr;
    }

    public t3(t3 t3Var) {
        this.f29970h = false;
        this.f29971i = 0;
        this.f29966d = t3Var.f29966d;
        this.f29967e = t3Var.f29967e;
        this.f29971i = t3Var.f29971i;
        this.f29965c = t3Var.f29965c;
    }
}
