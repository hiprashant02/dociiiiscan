package com.lowagie.text.pdf;
/* compiled from: StandardDecryption.java */
/* loaded from: classes4.dex */
public class y3 {

    /* renamed from: a  reason: collision with root package name */
    protected mf.b f30120a;

    /* renamed from: b  reason: collision with root package name */
    protected mf.a f30121b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f30122c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f30123d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f30124e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f30125f = new byte[16];

    /* renamed from: g  reason: collision with root package name */
    private int f30126g;

    public y3(byte[] bArr, int i10, int i11, int i12) {
        boolean z10;
        if (i12 != 4 && i12 != 6) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f30123d = z10;
        if (z10) {
            byte[] bArr2 = new byte[i11];
            this.f30122c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return;
        }
        mf.b bVar = new mf.b();
        this.f30120a = bVar;
        bVar.f(bArr, i10, i11);
    }

    public byte[] a() {
        mf.a aVar;
        if (this.f30123d && (aVar = this.f30121b) != null) {
            return aVar.a();
        }
        return null;
    }

    public byte[] b(byte[] bArr, int i10, int i11) {
        if (this.f30123d) {
            if (this.f30124e) {
                return this.f30121b.b(bArr, i10, i11);
            }
            int min = Math.min(this.f30125f.length - this.f30126g, i11);
            System.arraycopy(bArr, i10, this.f30125f, this.f30126g, min);
            int i12 = i10 + min;
            int i13 = i11 - min;
            int i14 = this.f30126g + min;
            this.f30126g = i14;
            byte[] bArr2 = this.f30125f;
            if (i14 == bArr2.length) {
                mf.a aVar = new mf.a(false, this.f30122c, bArr2);
                this.f30121b = aVar;
                this.f30124e = true;
                if (i13 > 0) {
                    return aVar.b(bArr, i12, i13);
                }
                return null;
            }
            return null;
        }
        byte[] bArr3 = new byte[i11];
        this.f30120a.c(bArr, i10, i11, bArr3, 0);
        return bArr3;
    }
}
