package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes5.dex */
class i2 extends m2 {

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f49766e = new byte[0];

    /* renamed from: c  reason: collision with root package name */
    private final int f49767c;

    /* renamed from: d  reason: collision with root package name */
    private int f49768d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i2(InputStream inputStream, int i10, int i11) {
        super(inputStream, i11);
        if (i10 <= 0) {
            if (i10 >= 0) {
                c(true);
            } else {
                throw new IllegalArgumentException("negative lengths not allowed");
            }
        }
        this.f49767c = i10;
        this.f49768d = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.f49768d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(byte[] bArr) {
        int i10 = this.f49768d;
        if (i10 == bArr.length) {
            if (i10 == 0) {
                return;
            }
            int b10 = b();
            int i11 = this.f49768d;
            if (i11 < b10) {
                int d10 = i11 - qo.a.d(this.f49791a, bArr, 0, bArr.length);
                this.f49768d = d10;
                if (d10 == 0) {
                    c(true);
                    return;
                }
                throw new EOFException("DEF length " + this.f49767c + " object truncated by " + this.f49768d);
            }
            throw new IOException("corrupted stream - out of bounds length found: " + this.f49768d + " >= " + b10);
        }
        throw new IllegalArgumentException("buffer length not right for data");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] k() {
        if (this.f49768d == 0) {
            return f49766e;
        }
        int b10 = b();
        int i10 = this.f49768d;
        if (i10 < b10) {
            byte[] bArr = new byte[i10];
            int d10 = i10 - qo.a.d(this.f49791a, bArr, 0, i10);
            this.f49768d = d10;
            if (d10 == 0) {
                c(true);
                return bArr;
            }
            throw new EOFException("DEF length " + this.f49767c + " object truncated by " + this.f49768d);
        }
        throw new IOException("corrupted stream - out of bounds length found: " + this.f49768d + " >= " + b10);
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f49768d == 0) {
            return -1;
        }
        int read = this.f49791a.read();
        if (read >= 0) {
            int i10 = this.f49768d - 1;
            this.f49768d = i10;
            if (i10 == 0) {
                c(true);
            }
            return read;
        }
        throw new EOFException("DEF length " + this.f49767c + " object truncated by " + this.f49768d);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        int i12 = this.f49768d;
        if (i12 == 0) {
            return -1;
        }
        int read = this.f49791a.read(bArr, i10, Math.min(i11, i12));
        if (read >= 0) {
            int i13 = this.f49768d - read;
            this.f49768d = i13;
            if (i13 == 0) {
                c(true);
            }
            return read;
        }
        throw new EOFException("DEF length " + this.f49767c + " object truncated by " + this.f49768d);
    }
}
