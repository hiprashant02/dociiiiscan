package pn;

import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class h extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.m f50555a;

    /* renamed from: b  reason: collision with root package name */
    private q f50556b;

    /* renamed from: c  reason: collision with root package name */
    private byte[][] f50557c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50558d;

    /* renamed from: e  reason: collision with root package name */
    private byte[][] f50559e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50560f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f50561g;

    /* renamed from: h  reason: collision with root package name */
    private wn.a[] f50562h;

    private h(w wVar) {
        int i10 = 0;
        if (wVar.v(0) instanceof org.bouncycastle.asn1.m) {
            this.f50555a = org.bouncycastle.asn1.m.s(wVar.v(0));
        } else {
            this.f50556b = q.x(wVar.v(0));
        }
        w wVar2 = (w) wVar.v(1);
        this.f50557c = new byte[wVar2.size()];
        for (int i11 = 0; i11 < wVar2.size(); i11++) {
            this.f50557c[i11] = ((r) wVar2.v(i11)).u();
        }
        this.f50558d = ((r) ((w) wVar.v(2)).v(0)).u();
        w wVar3 = (w) wVar.v(3);
        this.f50559e = new byte[wVar3.size()];
        for (int i12 = 0; i12 < wVar3.size(); i12++) {
            this.f50559e[i12] = ((r) wVar3.v(i12)).u();
        }
        this.f50560f = ((r) ((w) wVar.v(4)).v(0)).u();
        this.f50561g = ((r) ((w) wVar.v(5)).v(0)).u();
        w wVar4 = (w) wVar.v(6);
        byte[][][][] bArr = new byte[wVar4.size()][][];
        byte[][][][] bArr2 = new byte[wVar4.size()][][];
        byte[][][] bArr3 = new byte[wVar4.size()][];
        byte[][] bArr4 = new byte[wVar4.size()];
        int i13 = 0;
        while (i13 < wVar4.size()) {
            w wVar5 = (w) wVar4.v(i13);
            w wVar6 = (w) wVar5.v(i10);
            bArr[i13] = new byte[wVar6.size()][];
            for (int i14 = i10; i14 < wVar6.size(); i14++) {
                w wVar7 = (w) wVar6.v(i14);
                bArr[i13][i14] = new byte[wVar7.size()];
                for (int i15 = 0; i15 < wVar7.size(); i15++) {
                    bArr[i13][i14][i15] = ((r) wVar7.v(i15)).u();
                }
            }
            w wVar8 = (w) wVar5.v(1);
            bArr2[i13] = new byte[wVar8.size()][];
            for (int i16 = 0; i16 < wVar8.size(); i16++) {
                w wVar9 = (w) wVar8.v(i16);
                bArr2[i13][i16] = new byte[wVar9.size()];
                for (int i17 = 0; i17 < wVar9.size(); i17++) {
                    bArr2[i13][i16][i17] = ((r) wVar9.v(i17)).u();
                }
            }
            w wVar10 = (w) wVar5.v(2);
            bArr3[i13] = new byte[wVar10.size()];
            for (int i18 = 0; i18 < wVar10.size(); i18++) {
                bArr3[i13][i18] = ((r) wVar10.v(i18)).u();
            }
            bArr4[i13] = ((r) wVar5.v(3)).u();
            i13++;
            i10 = 0;
        }
        int length = this.f50561g.length - 1;
        this.f50562h = new wn.a[length];
        int i19 = 0;
        while (i19 < length) {
            byte[] bArr5 = this.f50561g;
            int i20 = i19 + 1;
            this.f50562h[i19] = new wn.a(bArr5[i19], bArr5[i20], xn.a.f(bArr[i19]), xn.a.f(bArr2[i19]), xn.a.d(bArr3[i19]), xn.a.b(bArr4[i19]));
            i19 = i20;
        }
    }

    public static h j(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        ol.c cVar = this.f50555a;
        if (cVar == null) {
            cVar = this.f50556b;
        }
        eVar.a(cVar);
        org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
        for (int i10 = 0; i10 < this.f50557c.length; i10++) {
            eVar2.a(new k1(this.f50557c[i10]));
        }
        eVar.a(new o1(eVar2));
        org.bouncycastle.asn1.e eVar3 = new org.bouncycastle.asn1.e();
        eVar3.a(new k1(this.f50558d));
        eVar.a(new o1(eVar3));
        org.bouncycastle.asn1.e eVar4 = new org.bouncycastle.asn1.e();
        for (int i11 = 0; i11 < this.f50559e.length; i11++) {
            eVar4.a(new k1(this.f50559e[i11]));
        }
        eVar.a(new o1(eVar4));
        org.bouncycastle.asn1.e eVar5 = new org.bouncycastle.asn1.e();
        eVar5.a(new k1(this.f50560f));
        eVar.a(new o1(eVar5));
        org.bouncycastle.asn1.e eVar6 = new org.bouncycastle.asn1.e();
        eVar6.a(new k1(this.f50561g));
        eVar.a(new o1(eVar6));
        org.bouncycastle.asn1.e eVar7 = new org.bouncycastle.asn1.e();
        for (int i12 = 0; i12 < this.f50562h.length; i12++) {
            org.bouncycastle.asn1.e eVar8 = new org.bouncycastle.asn1.e();
            byte[][][] e10 = xn.a.e(this.f50562h[i12].a());
            org.bouncycastle.asn1.e eVar9 = new org.bouncycastle.asn1.e();
            for (int i13 = 0; i13 < e10.length; i13++) {
                org.bouncycastle.asn1.e eVar10 = new org.bouncycastle.asn1.e();
                for (int i14 = 0; i14 < e10[i13].length; i14++) {
                    eVar10.a(new k1(e10[i13][i14]));
                }
                eVar9.a(new o1(eVar10));
            }
            eVar8.a(new o1(eVar9));
            byte[][][] e11 = xn.a.e(this.f50562h[i12].b());
            org.bouncycastle.asn1.e eVar11 = new org.bouncycastle.asn1.e();
            for (int i15 = 0; i15 < e11.length; i15++) {
                org.bouncycastle.asn1.e eVar12 = new org.bouncycastle.asn1.e();
                for (int i16 = 0; i16 < e11[i15].length; i16++) {
                    eVar12.a(new k1(e11[i15][i16]));
                }
                eVar11.a(new o1(eVar12));
            }
            eVar8.a(new o1(eVar11));
            byte[][] c10 = xn.a.c(this.f50562h[i12].d());
            org.bouncycastle.asn1.e eVar13 = new org.bouncycastle.asn1.e();
            for (byte[] bArr : c10) {
                eVar13.a(new k1(bArr));
            }
            eVar8.a(new o1(eVar13));
            eVar8.a(new k1(xn.a.a(this.f50562h[i12].c())));
            eVar7.a(new o1(eVar8));
        }
        eVar.a(new o1(eVar7));
        return new o1(eVar);
    }

    public short[] h() {
        return xn.a.b(this.f50558d);
    }

    public short[] i() {
        return xn.a.b(this.f50560f);
    }

    public short[][] k() {
        return xn.a.d(this.f50557c);
    }

    public short[][] l() {
        return xn.a.d(this.f50559e);
    }

    public wn.a[] m() {
        return this.f50562h;
    }

    public int[] n() {
        return xn.a.g(this.f50561g);
    }

    public h(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, wn.a[] aVarArr) {
        this.f50555a = new org.bouncycastle.asn1.m(1L);
        this.f50557c = xn.a.c(sArr);
        this.f50558d = xn.a.a(sArr2);
        this.f50559e = xn.a.c(sArr3);
        this.f50560f = xn.a.a(sArr4);
        this.f50561g = xn.a.h(iArr);
        this.f50562h = aVarArr;
    }
}
