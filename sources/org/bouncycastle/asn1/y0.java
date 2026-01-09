package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class y0 extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private final y f49846a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f49847b = true;

    /* renamed from: c  reason: collision with root package name */
    private InputStream f49848c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y0(y yVar) {
        this.f49846a = yVar;
    }

    private ol.e b() {
        ol.c g10 = this.f49846a.g();
        if (g10 == null) {
            return null;
        }
        if (g10 instanceof ol.e) {
            return (ol.e) g10;
        }
        throw new IOException("unknown object encountered: " + g10.getClass());
    }

    @Override // java.io.InputStream
    public int read() {
        ol.e b10;
        if (this.f49848c == null) {
            if (!this.f49847b || (b10 = b()) == null) {
                return -1;
            }
            this.f49847b = false;
            this.f49848c = b10.a();
        }
        while (true) {
            int read = this.f49848c.read();
            if (read >= 0) {
                return read;
            }
            ol.e b11 = b();
            if (b11 == null) {
                this.f49848c = null;
                return -1;
            }
            this.f49848c = b11.a();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        ol.e b10;
        int i12 = 0;
        if (this.f49848c == null) {
            if (!this.f49847b || (b10 = b()) == null) {
                return -1;
            }
            this.f49847b = false;
            this.f49848c = b10.a();
        }
        while (true) {
            int read = this.f49848c.read(bArr, i10 + i12, i11 - i12);
            if (read >= 0) {
                i12 += read;
                if (i12 == i11) {
                    return i12;
                }
            } else {
                ol.e b11 = b();
                if (b11 == null) {
                    this.f49848c = null;
                    if (i12 < 1) {
                        return -1;
                    }
                    return i12;
                }
                this.f49848c = b11.a();
            }
        }
    }
}
