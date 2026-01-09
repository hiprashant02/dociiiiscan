package com.bumptech.glide.load.resource.bitmap;

import com.facebook.spectrum.image.ImageSize;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: RecyclableBufferedInputStream.java */
/* loaded from: classes.dex */
public class e0 extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    private volatile byte[] f9835a;

    /* renamed from: b  reason: collision with root package name */
    private int f9836b;

    /* renamed from: c  reason: collision with root package name */
    private int f9837c;

    /* renamed from: d  reason: collision with root package name */
    private int f9838d;

    /* renamed from: e  reason: collision with root package name */
    private int f9839e;

    /* renamed from: f  reason: collision with root package name */
    private final d3.b f9840f;

    /* compiled from: RecyclableBufferedInputStream.java */
    /* loaded from: classes.dex */
    static class a extends IOException {
        a(String str) {
            super(str);
        }
    }

    public e0(InputStream inputStream, d3.b bVar) {
        this(inputStream, bVar, ImageSize.MAX_IMAGE_SIDE_DIMENSION);
    }

    private int b(InputStream inputStream, byte[] bArr) {
        int i10 = this.f9838d;
        if (i10 != -1) {
            int i11 = this.f9839e - i10;
            int i12 = this.f9837c;
            if (i11 < i12) {
                if (i10 == 0 && i12 > bArr.length && this.f9836b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i12) {
                        i12 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f9840f.c(i12, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f9835a = bArr2;
                    this.f9840f.e(bArr);
                    bArr = bArr2;
                } else if (i10 > 0) {
                    System.arraycopy(bArr, i10, bArr, 0, bArr.length - i10);
                }
                int i13 = this.f9839e - this.f9838d;
                this.f9839e = i13;
                this.f9838d = 0;
                this.f9836b = 0;
                int read = inputStream.read(bArr, i13, bArr.length - i13);
                int i14 = this.f9839e;
                if (read > 0) {
                    i14 += read;
                }
                this.f9836b = i14;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f9838d = -1;
            this.f9839e = 0;
            this.f9836b = read2;
        }
        return read2;
    }

    private static IOException d() {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f9835a != null && inputStream != null) {
        } else {
            throw d();
        }
        return (this.f9836b - this.f9839e) + inputStream.available();
    }

    public synchronized void c() {
        this.f9837c = this.f9835a.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f9835a != null) {
            this.f9840f.e(this.f9835a);
            this.f9835a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        this.f9837c = Math.max(this.f9837c, i10);
        this.f9838d = this.f9839e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f9835a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr != null && inputStream != null) {
            if (this.f9839e < this.f9836b || b(inputStream, bArr) != -1) {
                if (bArr != this.f9835a && (bArr = this.f9835a) == null) {
                    throw d();
                }
                int i10 = this.f9836b;
                int i11 = this.f9839e;
                if (i10 - i11 > 0) {
                    this.f9839e = i11 + 1;
                    return bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                }
                return -1;
            }
            return -1;
        }
        throw d();
    }

    public synchronized void release() {
        if (this.f9835a != null) {
            this.f9840f.e(this.f9835a);
            this.f9835a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f9835a != null) {
            int i10 = this.f9838d;
            if (-1 != i10) {
                this.f9839e = i10;
            } else {
                throw new a("Mark has been invalidated, pos: " + this.f9839e + " markLimit: " + this.f9837c);
            }
        } else {
            throw new IOException("Stream is closed");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) {
        if (j10 < 1) {
            return 0L;
        }
        byte[] bArr = this.f9835a;
        if (bArr != null) {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream != null) {
                int i10 = this.f9836b;
                int i11 = this.f9839e;
                if (i10 - i11 >= j10) {
                    this.f9839e = (int) (i11 + j10);
                    return j10;
                }
                long j11 = i10 - i11;
                this.f9839e = i10;
                if (this.f9838d != -1 && j10 <= this.f9837c) {
                    if (b(inputStream, bArr) == -1) {
                        return j11;
                    }
                    int i12 = this.f9836b;
                    int i13 = this.f9839e;
                    if (i12 - i13 >= j10 - j11) {
                        this.f9839e = (int) ((i13 + j10) - j11);
                        return j10;
                    }
                    long j12 = (j11 + i12) - i13;
                    this.f9839e = i12;
                    return j12;
                }
                long skip = inputStream.skip(j10 - j11);
                if (skip > 0) {
                    this.f9838d = -1;
                }
                return j11 + skip;
            }
            throw d();
        }
        throw d();
    }

    e0(InputStream inputStream, d3.b bVar, int i10) {
        super(inputStream);
        this.f9838d = -1;
        this.f9840f = bVar;
        this.f9835a = (byte[]) bVar.c(i10, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        byte[] bArr2 = this.f9835a;
        if (bArr2 == null) {
            throw d();
        }
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i14 = this.f9839e;
            int i15 = this.f9836b;
            if (i14 < i15) {
                int i16 = i15 - i14 >= i11 ? i11 : i15 - i14;
                System.arraycopy(bArr2, i14, bArr, i10, i16);
                this.f9839e += i16;
                if (i16 == i11 || inputStream.available() == 0) {
                    return i16;
                }
                i10 += i16;
                i12 = i11 - i16;
            } else {
                i12 = i11;
            }
            while (true) {
                if (this.f9838d == -1 && i12 >= bArr2.length) {
                    i13 = inputStream.read(bArr, i10, i12);
                    if (i13 == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                } else if (b(inputStream, bArr2) == -1) {
                    return i12 != i11 ? i11 - i12 : -1;
                } else {
                    if (bArr2 != this.f9835a && (bArr2 = this.f9835a) == null) {
                        throw d();
                    }
                    int i17 = this.f9836b;
                    int i18 = this.f9839e;
                    i13 = i17 - i18 >= i12 ? i12 : i17 - i18;
                    System.arraycopy(bArr2, i18, bArr, i10, i13);
                    this.f9839e += i13;
                }
                i12 -= i13;
                if (i12 == 0) {
                    return i11;
                }
                if (inputStream.available() == 0) {
                    return i11 - i12;
                }
                i10 += i13;
            }
        } else {
            throw d();
        }
    }
}
