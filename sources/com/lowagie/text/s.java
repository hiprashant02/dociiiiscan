package com.lowagie.text;

import java.net.URL;
/* compiled from: ImgRaw.java */
/* loaded from: classes4.dex */
public class s extends o {
    public s(int i10, int i11, int i12, int i13, byte[] bArr) {
        super((URL) null);
        this.f28974t = 34;
        float f10 = i11;
        this.F = f10;
        W(f10);
        float f11 = i10;
        this.E = f11;
        V(f11);
        if (i12 != 1 && i12 != 3 && i12 != 4) {
            throw new BadElementException(p003if.a.a("components.must.be.1.3.or.4"));
        }
        if (i13 != 1 && i13 != 2 && i13 != 4 && i13 != 8) {
            throw new BadElementException(p003if.a.a("bits.per.component.must.be.1.2.4.or.8"));
        }
        this.Z = i12;
        this.f28977w = i13;
        this.f28976v = bArr;
        this.C = H();
        this.D = y();
    }
}
