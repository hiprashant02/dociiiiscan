package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes5.dex */
public class y1 implements ol.a {

    /* renamed from: a  reason: collision with root package name */
    private final i2 f49849a;

    /* renamed from: b  reason: collision with root package name */
    private int f49850b = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y1(i2 i2Var) {
        this.f49849a = i2Var;
    }

    private InputStream e(boolean z10) {
        int d10 = this.f49849a.d();
        if (d10 >= 1) {
            int read = this.f49849a.read();
            this.f49850b = read;
            if (read > 0) {
                if (d10 >= 2) {
                    if (read <= 7) {
                        if (z10) {
                            throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.f49850b);
                        }
                    } else {
                        throw new IllegalStateException("pad bits cannot be greater than 7 or less than 0");
                    }
                } else {
                    throw new IllegalStateException("zero length data with non-zero pad bits");
                }
            }
            return this.f49849a;
        }
        throw new IllegalStateException("content octets cannot be empty");
    }

    @Override // ol.a
    public int b() {
        return this.f49850b;
    }

    @Override // ol.h
    public t c() {
        return c.r(this.f49849a.k());
    }

    @Override // ol.c
    public t d() {
        try {
            return c();
        } catch (IOException e10) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }

    @Override // ol.a
    public InputStream f() {
        return e(false);
    }
}
