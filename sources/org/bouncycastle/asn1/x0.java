package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class x0 extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private final y f49837a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f49838b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f49839c = true;

    /* renamed from: d  reason: collision with root package name */
    private int f49840d = 0;

    /* renamed from: e  reason: collision with root package name */
    private ol.a f49841e;

    /* renamed from: f  reason: collision with root package name */
    private InputStream f49842f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x0(y yVar, boolean z10) {
        this.f49837a = yVar;
        this.f49838b = z10;
    }

    private ol.a b() {
        ol.c g10 = this.f49837a.g();
        if (g10 == null) {
            if (this.f49838b && this.f49840d != 0) {
                throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.f49840d);
            }
            return null;
        } else if (g10 instanceof ol.a) {
            if (this.f49840d == 0) {
                return (ol.a) g10;
            }
            throw new IOException("only the last nested bitstring can have padding");
        } else {
            throw new IOException("unknown object encountered: " + g10.getClass());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f49840d;
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f49842f == null) {
            if (!this.f49839c) {
                return -1;
            }
            ol.a b10 = b();
            this.f49841e = b10;
            if (b10 == null) {
                return -1;
            }
            this.f49839c = false;
            this.f49842f = b10.f();
        }
        while (true) {
            int read = this.f49842f.read();
            if (read >= 0) {
                return read;
            }
            this.f49840d = this.f49841e.b();
            ol.a b11 = b();
            this.f49841e = b11;
            if (b11 == null) {
                this.f49842f = null;
                return -1;
            }
            this.f49842f = b11.f();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        if (this.f49842f == null) {
            if (!this.f49839c) {
                return -1;
            }
            ol.a b10 = b();
            this.f49841e = b10;
            if (b10 == null) {
                return -1;
            }
            this.f49839c = false;
            this.f49842f = b10.f();
        }
        while (true) {
            int read = this.f49842f.read(bArr, i10 + i12, i11 - i12);
            if (read >= 0) {
                i12 += read;
                if (i12 == i11) {
                    return i12;
                }
            } else {
                this.f49840d = this.f49841e.b();
                ol.a b11 = b();
                this.f49841e = b11;
                if (b11 == null) {
                    this.f49842f = null;
                    if (i12 < 1) {
                        return -1;
                    }
                    return i12;
                }
                this.f49842f = b11.f();
            }
        }
    }
}
