package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.InputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class j2 extends m2 {

    /* renamed from: c  reason: collision with root package name */
    private int f49773c;

    /* renamed from: d  reason: collision with root package name */
    private int f49774d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f49775e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f49776f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j2(InputStream inputStream, int i10) {
        super(inputStream, i10);
        this.f49775e = false;
        this.f49776f = true;
        this.f49773c = inputStream.read();
        int read = inputStream.read();
        this.f49774d = read;
        if (read >= 0) {
            d();
            return;
        }
        throw new EOFException();
    }

    private boolean d() {
        if (!this.f49775e && this.f49776f && this.f49773c == 0 && this.f49774d == 0) {
            this.f49775e = true;
            c(true);
        }
        return this.f49775e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(boolean z10) {
        this.f49776f = z10;
        d();
    }

    @Override // java.io.InputStream
    public int read() {
        if (d()) {
            return -1;
        }
        int read = this.f49791a.read();
        if (read >= 0) {
            int i10 = this.f49773c;
            this.f49773c = this.f49774d;
            this.f49774d = read;
            return i10;
        }
        throw new EOFException();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (this.f49776f || i11 < 3) {
            return super.read(bArr, i10, i11);
        }
        if (this.f49775e) {
            return -1;
        }
        int read = this.f49791a.read(bArr, i10 + 2, i11 - 2);
        if (read >= 0) {
            bArr[i10] = (byte) this.f49773c;
            bArr[i10 + 1] = (byte) this.f49774d;
            this.f49773c = this.f49791a.read();
            int read2 = this.f49791a.read();
            this.f49774d = read2;
            if (read2 >= 0) {
                return read + 2;
            }
            throw new EOFException();
        }
        throw new EOFException();
    }
}
