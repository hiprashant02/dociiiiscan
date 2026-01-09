package lf;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.w0;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.List;
/* compiled from: MetaDo.java */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public w0 f48473a;

    /* renamed from: b  reason: collision with root package name */
    public a f48474b;

    /* renamed from: c  reason: collision with root package name */
    int f48475c;

    /* renamed from: d  reason: collision with root package name */
    int f48476d;

    /* renamed from: e  reason: collision with root package name */
    int f48477e;

    /* renamed from: f  reason: collision with root package name */
    int f48478f;

    /* renamed from: g  reason: collision with root package name */
    int f48479g;

    /* renamed from: h  reason: collision with root package name */
    g f48480h = new g();

    public c(InputStream inputStream, w0 w0Var) {
        this.f48473a = w0Var;
        this.f48474b = new a(inputStream);
    }

    static float a(float f10, float f11, float f12, float f13) {
        double atan2 = Math.atan2(f13 - f11, f12 - f10);
        if (atan2 < 0.0d) {
            atan2 += 6.283185307179586d;
        }
        return (float) ((atan2 / 3.141592653589793d) * 180.0d);
    }

    public boolean b(boolean z10) {
        boolean z11;
        boolean z12;
        f h10 = this.f48480h.h();
        b f10 = this.f48480h.f();
        boolean z13 = true;
        if (h10.d() == 5) {
            z11 = true;
        } else {
            z11 = false;
        }
        int c10 = f10.c();
        if (c10 != 0 && (c10 != 2 || this.f48480h.d() != 2)) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (!z11 || z12) {
            z13 = false;
        }
        if (!z11) {
            if (z10) {
                this.f48480h.x(this.f48473a);
            } else {
                this.f48480h.w(this.f48473a);
            }
        }
        return z13;
    }

    public void c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, String str) {
        float f10;
        d g10 = this.f48480h.g();
        float G = this.f48480h.G(i10);
        float H = this.f48480h.H(i11);
        double F = this.f48480h.F(g10.b());
        float sin = (float) Math.sin(F);
        float cos = (float) Math.cos(F);
        float d10 = g10.d(this.f48480h);
        com.lowagie.text.pdf.c c10 = g10.c();
        int m10 = this.f48480h.m();
        float H2 = c10.H(str, d10);
        float t10 = c10.t(3, d10);
        float t11 = c10.t(8, d10);
        this.f48473a.m0();
        this.f48473a.y(cos, sin, -sin, cos, G, H);
        float f11 = 0.0f;
        if ((m10 & 6) == 6) {
            f10 = (-H2) / 2.0f;
        } else if ((m10 & 2) == 2) {
            f10 = -H2;
        } else {
            f10 = 0.0f;
        }
        if ((m10 & 24) != 24) {
            if ((m10 & 8) == 8) {
                f11 = -t10;
            } else {
                f11 = -t11;
            }
        }
        if (this.f48480h.d() == 2) {
            this.f48473a.r0(this.f48480h.e());
            this.f48473a.Z(f10, f11 + t10, H2, t11 - t10);
            this.f48473a.K();
        }
        this.f48473a.r0(this.f48480h.j());
        this.f48473a.o();
        this.f48473a.u0(c10, d10);
        this.f48473a.Q0(f10, f11);
        this.f48473a.W0(str);
        this.f48473a.F();
        if (g10.g()) {
            this.f48473a.Z(f10, f11 - (d10 / 4.0f), H2, d10 / 15.0f);
            this.f48473a.K();
        }
        if (g10.f()) {
            this.f48473a.Z(f10, f11 + (d10 / 3.0f), H2, d10 / 15.0f);
            this.f48473a.K();
        }
        this.f48473a.h0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public void d() {
        boolean z10;
        String str;
        int i10;
        int i11;
        int i12;
        int i13;
        String str2;
        if (this.f48474b.d() == -1698247209) {
            this.f48474b.f();
            this.f48475c = this.f48474b.e();
            this.f48476d = this.f48474b.e();
            this.f48477e = this.f48474b.e();
            this.f48478f = this.f48474b.e();
            int f10 = this.f48474b.f();
            this.f48479g = f10;
            this.f48480h.C(((this.f48477e - this.f48475c) / f10) * 72.0f);
            this.f48480h.D(((this.f48478f - this.f48476d) / this.f48479g) * 72.0f);
            this.f48480h.z(this.f48475c);
            this.f48480h.A(this.f48476d);
            this.f48480h.u(this.f48477e - this.f48475c);
            this.f48480h.v(this.f48478f - this.f48476d);
            this.f48474b.d();
            this.f48474b.f();
            this.f48474b.g(18);
            boolean z11 = true;
            this.f48473a.z0(1);
            this.f48473a.D0(1);
            while (true) {
                int a10 = this.f48474b.a();
                int d10 = this.f48474b.d();
                if (d10 < 3) {
                    this.f48480h.b(this.f48473a);
                    return;
                }
                switch (this.f48474b.f()) {
                    case 30:
                        z10 = z11;
                        this.f48480h.o(this.f48473a);
                        continue;
                        a aVar = this.f48474b;
                        aVar.g((d10 * 2) - (aVar.a() - a10));
                        z11 = z10;
                    case 247:
                    case 322:
                    case 1791:
                        z10 = z11;
                        this.f48480h.a(new e());
                        continue;
                        a aVar2 = this.f48474b;
                        aVar2.g((d10 * 2) - (aVar2.a() - a10));
                        z11 = z10;
                    case 258:
                        z10 = z11;
                        this.f48480h.q(this.f48474b.f());
                        continue;
                        a aVar22 = this.f48474b;
                        aVar22.g((d10 * 2) - (aVar22.a() - a10));
                        z11 = z10;
                    case 262:
                        z10 = z11;
                        this.f48480h.B(this.f48474b.f());
                        continue;
                        a aVar222 = this.f48474b;
                        aVar222.g((d10 * 2) - (aVar222.a() - a10));
                        z11 = z10;
                    case 295:
                        z10 = z11;
                        this.f48480h.n(this.f48474b.e(), this.f48473a);
                        continue;
                        a aVar2222 = this.f48474b;
                        aVar2222.g((d10 * 2) - (aVar2222.a() - a10));
                        z11 = z10;
                    case 301:
                        z10 = z11;
                        this.f48480h.p(this.f48474b.f(), this.f48473a);
                        continue;
                        a aVar22222 = this.f48474b;
                        aVar22222.g((d10 * 2) - (aVar22222.a() - a10));
                        z11 = z10;
                    case 302:
                        z10 = z11;
                        this.f48480h.E(this.f48474b.f());
                        continue;
                        a aVar222222 = this.f48474b;
                        aVar222222.g((d10 * 2) - (aVar222222.a() - a10));
                        z11 = z10;
                    case 496:
                        z10 = z11;
                        this.f48480h.c(this.f48474b.f());
                        continue;
                        a aVar2222222 = this.f48474b;
                        aVar2222222.g((d10 * 2) - (aVar2222222.a() - a10));
                        z11 = z10;
                    case 513:
                        z10 = z11;
                        this.f48480h.r(this.f48474b.c());
                        continue;
                        a aVar22222222 = this.f48474b;
                        aVar22222222.g((d10 * 2) - (aVar22222222.a() - a10));
                        z11 = z10;
                    case 521:
                        z10 = z11;
                        this.f48480h.t(this.f48474b.c());
                        continue;
                        a aVar222222222 = this.f48474b;
                        aVar222222222.g((d10 * 2) - (aVar222222222.a() - a10));
                        z11 = z10;
                    case 523:
                        z10 = z11;
                        this.f48480h.A(this.f48474b.e());
                        this.f48480h.z(this.f48474b.e());
                        continue;
                        a aVar2222222222 = this.f48474b;
                        aVar2222222222.g((d10 * 2) - (aVar2222222222.a() - a10));
                        z11 = z10;
                    case IronSourceError.ERROR_PLACEMENT_CAPPED /* 524 */:
                        z10 = z11;
                        this.f48480h.v(this.f48474b.e());
                        this.f48480h.u(this.f48474b.e());
                        continue;
                        a aVar22222222222 = this.f48474b;
                        aVar22222222222.g((d10 * 2) - (aVar22222222222.a() - a10));
                        z11 = z10;
                    case 531:
                        z10 = z11;
                        int e10 = this.f48474b.e();
                        int e11 = this.f48474b.e();
                        sj.c i14 = this.f48480h.i();
                        this.f48473a.W(this.f48480h.G(i14.f52518a), this.f48480h.H(i14.f52519b));
                        this.f48473a.T(this.f48480h.G(e11), this.f48480h.H(e10));
                        this.f48473a.a1();
                        this.f48480h.s(new sj.c(e11, e10));
                        continue;
                        a aVar222222222222 = this.f48474b;
                        aVar222222222222.g((d10 * 2) - (aVar222222222222.a() - a10));
                        z11 = z10;
                    case 532:
                        z10 = z11;
                        this.f48480h.s(new sj.c(this.f48474b.e(), this.f48474b.e()));
                        continue;
                        a aVar2222222222222 = this.f48474b;
                        aVar2222222222222.g((d10 * 2) - (aVar2222222222222.a() - a10));
                        z11 = z10;
                    case 762:
                        z10 = z11;
                        f fVar = new f();
                        fVar.e(this.f48474b);
                        this.f48480h.a(fVar);
                        continue;
                        a aVar22222222222222 = this.f48474b;
                        aVar22222222222222.g((d10 * 2) - (aVar22222222222222.a() - a10));
                        z11 = z10;
                    case 763:
                        z10 = z11;
                        d dVar = new d();
                        dVar.e(this.f48474b);
                        this.f48480h.a(dVar);
                        continue;
                        a aVar222222222222222 = this.f48474b;
                        aVar222222222222222.g((d10 * 2) - (aVar222222222222222.a() - a10));
                        z11 = z10;
                    case 764:
                        z10 = z11;
                        b bVar = new b();
                        bVar.d(this.f48474b);
                        this.f48480h.a(bVar);
                        continue;
                        a aVar2222222222222222 = this.f48474b;
                        aVar2222222222222222.g((d10 * 2) - (aVar2222222222222222.a() - a10));
                        z11 = z10;
                    case 804:
                        z10 = z11;
                        if (!b(false)) {
                            int f11 = this.f48474b.f();
                            int e12 = this.f48474b.e();
                            int e13 = this.f48474b.e();
                            this.f48473a.W(this.f48480h.G(e12), this.f48480h.H(e13));
                            for (int i15 = z10; i15 < f11; i15++) {
                                this.f48473a.T(this.f48480h.G(this.f48474b.e()), this.f48480h.H(this.f48474b.e()));
                            }
                            this.f48473a.T(this.f48480h.G(e12), this.f48480h.H(e13));
                            e();
                            continue;
                        }
                        a aVar22222222222222222 = this.f48474b;
                        aVar22222222222222222.g((d10 * 2) - (aVar22222222222222222.a() - a10));
                        z11 = z10;
                    case 805:
                        z10 = z11;
                        this.f48480h.w(this.f48473a);
                        int f12 = this.f48474b.f();
                        this.f48473a.W(this.f48480h.G(this.f48474b.e()), this.f48480h.H(this.f48474b.e()));
                        for (int i16 = z10; i16 < f12; i16++) {
                            this.f48473a.T(this.f48480h.G(this.f48474b.e()), this.f48480h.H(this.f48474b.e()));
                        }
                        this.f48473a.a1();
                        continue;
                        a aVar222222222222222222 = this.f48474b;
                        aVar222222222222222222.g((d10 * 2) - (aVar222222222222222222.a() - a10));
                        z11 = z10;
                    case 1046:
                        z10 = z11;
                        float H = this.f48480h.H(this.f48474b.e());
                        float G = this.f48480h.G(this.f48474b.e());
                        float H2 = this.f48480h.H(this.f48474b.e());
                        float G2 = this.f48480h.G(this.f48474b.e());
                        this.f48473a.Z(G2, H, G - G2, H2 - H);
                        this.f48473a.G();
                        this.f48473a.X();
                        continue;
                        a aVar2222222222222222222 = this.f48474b;
                        aVar2222222222222222222.g((d10 * 2) - (aVar2222222222222222222.a() - a10));
                        z11 = z10;
                    case 1048:
                        z10 = z11;
                        if (!b(this.f48480h.k())) {
                            this.f48473a.l(this.f48480h.G(this.f48474b.e()), this.f48480h.H(this.f48474b.e()), this.f48480h.G(this.f48474b.e()), this.f48480h.H(this.f48474b.e()), 0.0f, 360.0f);
                            e();
                            continue;
                        }
                        a aVar22222222222222222222 = this.f48474b;
                        aVar22222222222222222222.g((d10 * 2) - (aVar22222222222222222222.a() - a10));
                        z11 = z10;
                    case IronSourceError.ERROR_DO_IS_CALL_LOAD_BEFORE_SHOW /* 1051 */:
                        z10 = z11;
                        if (!b(z10)) {
                            float H3 = this.f48480h.H(this.f48474b.e());
                            float G3 = this.f48480h.G(this.f48474b.e());
                            float H4 = this.f48480h.H(this.f48474b.e());
                            float G4 = this.f48480h.G(this.f48474b.e());
                            this.f48473a.Z(G4, H3, G3 - G4, H4 - H3);
                            e();
                            continue;
                        }
                        a aVar222222222222222222222 = this.f48474b;
                        aVar222222222222222222222.g((d10 * 2) - (aVar222222222222222222222.a() - a10));
                        z11 = z10;
                    case 1055:
                        sj.a c10 = this.f48474b.c();
                        int e14 = this.f48474b.e();
                        int e15 = this.f48474b.e();
                        this.f48473a.m0();
                        this.f48473a.r0(c10);
                        this.f48473a.Z(this.f48480h.G(e15), this.f48480h.H(e14), 0.2f, 0.2f);
                        this.f48473a.K();
                        this.f48473a.h0();
                        break;
                    case 1313:
                        int f13 = this.f48474b.f();
                        byte[] bArr = new byte[f13];
                        int i17 = 0;
                        while (i17 < f13) {
                            byte b10 = (byte) this.f48474b.b();
                            if (b10 != 0) {
                                bArr[i17] = b10;
                                i17++;
                            }
                        }
                        try {
                            str = new String(bArr, 0, i17, "Cp1252");
                        } catch (UnsupportedEncodingException unused) {
                            str = new String(bArr, 0, i17);
                        }
                        this.f48474b.g(((f13 + 1) & 65534) - i17);
                        c(this.f48474b.e(), this.f48474b.e(), 0, 0, 0, 0, 0, str);
                        break;
                    case 1336:
                        if (!b(false)) {
                            int f14 = this.f48474b.f();
                            int[] iArr = new int[f14];
                            for (int i18 = 0; i18 < f14; i18++) {
                                iArr[i18] = this.f48474b.f();
                            }
                            for (int i19 = 0; i19 < f14; i19++) {
                                int i20 = iArr[i19];
                                int e16 = this.f48474b.e();
                                int e17 = this.f48474b.e();
                                this.f48473a.W(this.f48480h.G(e16), this.f48480h.H(e17));
                                for (int i21 = 1; i21 < i20; i21++) {
                                    this.f48473a.T(this.f48480h.G(this.f48474b.e()), this.f48480h.H(this.f48474b.e()));
                                }
                                this.f48473a.T(this.f48480h.G(e16), this.f48480h.H(e17));
                            }
                            e();
                            break;
                        }
                        break;
                    case 1564:
                        if (!b(z11)) {
                            float H5 = this.f48480h.H(0) - this.f48480h.H(this.f48474b.e());
                            float G5 = this.f48480h.G(this.f48474b.e()) - this.f48480h.G(0);
                            float H6 = this.f48480h.H(this.f48474b.e());
                            float G6 = this.f48480h.G(this.f48474b.e());
                            float H7 = this.f48480h.H(this.f48474b.e());
                            float G7 = this.f48480h.G(this.f48474b.e());
                            this.f48473a.i0(G7, H6, G6 - G7, H7 - H6, (H5 + G5) / 4.0f);
                            e();
                            break;
                        }
                        break;
                    case 2071:
                        if (!b(this.f48480h.k())) {
                            float H8 = this.f48480h.H(this.f48474b.e());
                            float G8 = this.f48480h.G(this.f48474b.e());
                            float H9 = this.f48480h.H(this.f48474b.e());
                            float G9 = this.f48480h.G(this.f48474b.e());
                            float H10 = this.f48480h.H(this.f48474b.e());
                            float G10 = this.f48480h.G(this.f48474b.e());
                            float H11 = this.f48480h.H(this.f48474b.e());
                            float G11 = this.f48480h.G(this.f48474b.e());
                            float f15 = (G10 + G11) / 2.0f;
                            float f16 = (H11 + H10) / 2.0f;
                            float a11 = a(f15, f16, G9, H9);
                            float a12 = a(f15, f16, G8, H8) - a11;
                            if (a12 <= 0.0f) {
                                a12 += 360.0f;
                            }
                            this.f48473a.l(G11, H10, G10, H11, a11, a12);
                            this.f48473a.a1();
                            break;
                        }
                        break;
                    case 2074:
                        if (!b(this.f48480h.k())) {
                            float H12 = this.f48480h.H(this.f48474b.e());
                            float G12 = this.f48480h.G(this.f48474b.e());
                            float H13 = this.f48480h.H(this.f48474b.e());
                            float G13 = this.f48480h.G(this.f48474b.e());
                            float H14 = this.f48480h.H(this.f48474b.e());
                            float G14 = this.f48480h.G(this.f48474b.e());
                            float H15 = this.f48480h.H(this.f48474b.e());
                            float G15 = this.f48480h.G(this.f48474b.e());
                            float f17 = (G14 + G15) / 2.0f;
                            float f18 = (H15 + H14) / 2.0f;
                            float a13 = a(f17, f18, G13, H13);
                            float a14 = a(f17, f18, G12, H12) - a13;
                            if (a14 <= 0.0f) {
                                a14 += 360.0f;
                            }
                            List<float[]> p10 = w0.p(G15, H14, G14, H15, a13, a14);
                            if (!p10.isEmpty()) {
                                float[] fArr = p10.get(0);
                                this.f48473a.W(f17, f18);
                                this.f48473a.T(fArr[0], fArr[1]);
                                for (float[] fArr2 : p10) {
                                    this.f48473a.D(fArr2[2], fArr2[3], fArr2[4], fArr2[5], fArr2[6], fArr2[7]);
                                }
                                this.f48473a.T(f17, f18);
                                e();
                                break;
                            }
                        }
                        break;
                    case 2096:
                        if (!b(this.f48480h.k())) {
                            float H16 = this.f48480h.H(this.f48474b.e());
                            float G16 = this.f48480h.G(this.f48474b.e());
                            float H17 = this.f48480h.H(this.f48474b.e());
                            float G17 = this.f48480h.G(this.f48474b.e());
                            float H18 = this.f48480h.H(this.f48474b.e());
                            float G18 = this.f48480h.G(this.f48474b.e());
                            float H19 = this.f48480h.H(this.f48474b.e());
                            float G19 = this.f48480h.G(this.f48474b.e());
                            float f19 = (G18 + G19) / 2.0f;
                            float f20 = (H19 + H18) / 2.0f;
                            float a15 = a(f19, f20, G17, H17);
                            float a16 = a(f19, f20, G16, H16) - a15;
                            if (a16 <= 0.0f) {
                                a16 += 360.0f;
                            }
                            List<float[]> p11 = w0.p(G19, H18, G18, H19, a15, a16);
                            if (!p11.isEmpty()) {
                                float[] fArr3 = p11.get(0);
                                float f21 = fArr3[0];
                                float f22 = fArr3[1];
                                this.f48473a.W(f21, f22);
                                for (float[] fArr4 : p11) {
                                    this.f48473a.D(fArr4[2], fArr4[3], fArr4[4], fArr4[5], fArr4[6], fArr4[7]);
                                }
                                this.f48473a.T(f21, f22);
                                e();
                                break;
                            }
                        }
                        break;
                    case 2610:
                        int e18 = this.f48474b.e();
                        int e19 = this.f48474b.e();
                        int f23 = this.f48474b.f();
                        int f24 = this.f48474b.f();
                        if ((f24 & 6) != 0) {
                            i10 = this.f48474b.e();
                            i11 = this.f48474b.e();
                            i12 = this.f48474b.e();
                            i13 = this.f48474b.e();
                        } else {
                            i10 = 0;
                            i11 = 0;
                            i12 = 0;
                            i13 = 0;
                        }
                        byte[] bArr2 = new byte[f23];
                        int i22 = 0;
                        while (i22 < f23) {
                            byte b11 = (byte) this.f48474b.b();
                            if (b11 != 0) {
                                bArr2[i22] = b11;
                                i22++;
                            }
                        }
                        try {
                            str2 = new String(bArr2, 0, i22, "Cp1252");
                        } catch (UnsupportedEncodingException unused2) {
                            str2 = new String(bArr2, 0, i22);
                        }
                        c(e19, e18, f24, i10, i11, i12, i13, str2);
                        break;
                    default:
                        z10 = z11;
                        continue;
                        a aVar2222222222222222222222 = this.f48474b;
                        aVar2222222222222222222222.g((d10 * 2) - (aVar2222222222222222222222.a() - a10));
                        z11 = z10;
                }
                z10 = true;
                a aVar22222222222222222222222 = this.f48474b;
                aVar22222222222222222222222.g((d10 * 2) - (aVar22222222222222222222222.a() - a10));
                z11 = z10;
            }
        } else {
            throw new DocumentException(p003if.a.a("not.a.placeable.windows.metafile"));
        }
    }

    public void e() {
        boolean z10;
        f h10 = this.f48480h.h();
        b f10 = this.f48480h.f();
        int d10 = h10.d();
        int c10 = f10.c();
        if (d10 == 5) {
            this.f48473a.t();
            if (this.f48480h.l() == 1) {
                this.f48473a.H();
                return;
            } else {
                this.f48473a.K();
                return;
            }
        }
        if (c10 != 0 && (c10 != 2 || this.f48480h.d() != 2)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (this.f48480h.l() == 1) {
                this.f48473a.u();
                return;
            } else {
                this.f48473a.v();
                return;
            }
        }
        this.f48473a.w();
    }
}
