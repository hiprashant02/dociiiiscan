package com.lowagie.text;

import java.net.URL;
/* compiled from: ImgCCITT.java */
/* loaded from: classes4.dex */
public class q extends o {
    public q(int i10, int i11, boolean z10, int i12, int i13, byte[] bArr) {
        super((URL) null);
        if (i12 != 256 && i12 != 257 && i12 != 258) {
            throw new BadElementException(p003if.a.a("the.ccitt.compression.type.must.be.ccittg4.ccittg3.1d.or.ccittg3.2d"));
        }
        if (!z10) {
            this.f28974t = 34;
            float f10 = i11;
            this.F = f10;
            W(f10);
            float f11 = i10;
            this.E = f11;
            V(f11);
            this.Z = i13;
            this.f28977w = i12;
            this.f28976v = bArr;
            this.C = H();
            this.D = y();
            return;
        }
        throw new BadElementException("Reversing bits is not supported");
    }
}
