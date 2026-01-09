package com.lowagie.text.pdf;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.lowagie.text.ExceptionConverter;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
/* compiled from: DocumentFont.java */
/* loaded from: classes4.dex */
public class n extends c {
    private static String[] M = {"HeiseiMin-W3", "HeiseiKakuGo-W5", "STSong-Light", "MHei-Medium", "MSung-Light", "HYGoThic-Medium", "HYSMyeongJo-Medium", "MSungStd-Light", "STSongStd-Light", "HYSMyeongJoStd-Medium", "KozMinPro-Regular"};
    private static String[] N = {"UniJIS-UCS2-H", "UniJIS-UCS2-H", "UniGB-UCS2-H", "UniCNS-UCS2-H", "UniCNS-UCS2-H", "UniKS-UCS2-H", "UniKS-UCS2-H", "UniCNS-UCS2-H", "UniGB-UCS2-H", "UniKS-UCS2-H", "UniJIS-UCS2-H"};
    private static String[] O = {"MSungStd-Light", "STSongStd-Light", "HYSMyeongJoStd-Medium", "KozMinPro-Regular"};
    private static String[] P = {"UniCNS-UCS2-H", "UniGB-UCS2-H", "UniKS-UCS2-H", "UniJIS-UCS2-H", "UniCNS-UTF16-H", "UniGB-UTF16-H", "UniKS-UTF16-H", "UniJIS-UTF16-H"};
    private static final int[] Q = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32, 33, 34, 35, 36, 37, 38, 8217, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 8216, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 161, 162, 163, 8260, 165, TTAdConstant.AD_ID_IS_NULL_CODE, 167, 164, 39, 8220, 171, 8249, 8250, 64257, 64258, 0, 8211, 8224, 8225, 183, 0, 182, 8226, 8218, 8222, 8221, 187, 8230, 8240, 0, 191, 0, 96, SubsamplingScaleImageView.ORIENTATION_180, 710, 732, 175, 728, 729, 168, 0, 730, 184, 0, 733, 731, IronSourceError.ERROR_NT_INSTANCE_LOAD_EMPTY_ADAPTER, 8212, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 198, 0, 170, 0, 0, 0, 0, 321, Sdk$SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 338, 186, 0, 0, 0, 0, 0, 230, 0, 0, 0, Sdk$SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 0, 0, 322, 248, 339, Sdk$SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 0, 0, 0, 0};
    private x B;
    private boolean K;
    private c L;

    /* renamed from: x  reason: collision with root package name */
    private String f29792x;

    /* renamed from: y  reason: collision with root package name */
    private g0 f29793y;

    /* renamed from: z  reason: collision with root package name */
    private d1 f29794z;

    /* renamed from: w  reason: collision with root package name */
    private HashMap<Integer, int[]> f29791w = new HashMap<>();
    private x A = new x();
    private float C = 800.0f;
    private float D = 700.0f;
    private float E = -200.0f;
    private float F = 0.0f;
    private float G = -50.0f;
    private float H = -200.0f;
    private float I = 100.0f;
    private float J = 900.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(g0 g0Var) {
        this.K = false;
        this.f29365g = "";
        this.f29368j = false;
        this.f29793y = g0Var;
        this.f29360b = 4;
        d1 d1Var = (d1) w2.m1(g0Var);
        this.f29794z = d1Var;
        a2 w10 = d1Var.w(a2.V);
        if (w10 != null) {
            this.f29792x = a2.s(w10.toString());
        } else {
            this.f29792x = "badFontName";
        }
        a2 w11 = this.f29794z.w(a2.Xa);
        if (!a2.Vb.equals(w11) && !a2.Mb.equals(w11)) {
            int i10 = 0;
            while (true) {
                String[] strArr = M;
                if (i10 < strArr.length) {
                    if (this.f29792x.startsWith(strArr[i10])) {
                        String str = M[i10];
                        this.f29792x = str;
                        try {
                            this.L = c.e(str, N[i10], false);
                            return;
                        } catch (Exception e10) {
                            throw new ExceptionConverter(e10);
                        }
                    }
                    i10++;
                } else {
                    a2 w12 = this.f29794z.w(a2.f29184p4);
                    if (w12 != null) {
                        String s10 = a2.s(w12.toString());
                        int i11 = 0;
                        while (true) {
                            String[] strArr2 = P;
                            if (i11 < strArr2.length) {
                                if (s10.startsWith(strArr2[i11])) {
                                    i11 = i11 > 3 ? i11 - 4 : i11;
                                    try {
                                        this.L = c.e(O[i11], P[i11], false);
                                        return;
                                    } catch (Exception e11) {
                                        throw new ExceptionConverter(e11);
                                    }
                                }
                                i11++;
                            } else {
                                this.f29365g = s10;
                                if (a2.Ub.equals(w11) && s10.equals("Identity-H")) {
                                    U(this.f29794z);
                                    this.K = true;
                                    return;
                                }
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
        } else {
            O();
        }
    }

    private String N(i3 i3Var) {
        if (i3Var.u()) {
            return h1.d(i3Var.d(), "UnicodeBigUnmarked");
        }
        return i3Var.x();
    }

    private void O() {
        int[] k10;
        int[] k11;
        h2 m12 = w2.m1(this.f29794z.s(a2.f29184p4));
        if (m12 == null) {
            a2 w10 = this.f29794z.w(a2.V);
            if (!a2.f29019bb.equals(w10) && !a2.f29058ed.equals(w10)) {
                P(null);
            } else {
                P(w10);
            }
        } else if (m12.i()) {
            P((a2) m12);
        } else {
            d1 d1Var = (d1) m12;
            h2 m13 = w2.m1(d1Var.s(a2.U));
            if (m13 == null) {
                P(null);
            } else {
                P((a2) m13);
            }
            p0 t10 = d1Var.t(a2.L3);
            if (t10 != null) {
                this.B = new x();
                int i10 = 0;
                for (int i11 = 0; i11 < t10.I(); i11++) {
                    h2 E = t10.E(i11);
                    if (E.k()) {
                        i10 = ((d2) E).u();
                    } else {
                        int[] a10 = u.a(a2.s(E.toString()));
                        if (a10 != null && a10.length > 0) {
                            this.A.g(a10[0], i10);
                            this.B.g(a10[0], i10);
                        }
                        i10++;
                    }
                }
            }
        }
        p0 t11 = this.f29794z.t(a2.Jc);
        d2 x10 = this.f29794z.x(a2.P4);
        d2 x11 = this.f29794z.x(a2.O6);
        if (c.f29358v.containsKey(this.f29792x)) {
            try {
                c e10 = c.e(this.f29792x, "Cp1252", false);
                for (int i12 : this.A.k()) {
                    int c10 = this.A.c(i12);
                    this.f29361c[c10] = e10.y(c10, u.b(i12));
                }
                x xVar = this.B;
                if (xVar != null) {
                    for (int i13 : xVar.k()) {
                        int c11 = this.B.c(i13);
                        this.f29361c[c11] = e10.y(c11, u.b(i13));
                    }
                    this.B = null;
                }
                this.C = e10.t(1, 1000.0f);
                this.D = e10.t(2, 1000.0f);
                this.E = e10.t(3, 1000.0f);
                this.F = e10.t(4, 1000.0f);
                this.G = e10.t(5, 1000.0f);
                this.H = e10.t(6, 1000.0f);
                this.I = e10.t(7, 1000.0f);
                this.J = e10.t(8, 1000.0f);
            } catch (Exception e11) {
                throw new ExceptionConverter(e11);
            }
        }
        if (x10 != null && x11 != null && t11 != null) {
            int u10 = x10.u();
            for (int i14 = 0; i14 < t11.I(); i14++) {
                this.f29361c[u10 + i14] = t11.A(i14).u();
            }
        }
        Q(this.f29794z.u(a2.f29076g5));
    }

    private void P(a2 a2Var) {
        String str;
        int i10 = 0;
        if (!a2.f29115j7.equals(a2Var) && !a2.Lc.equals(a2Var) && !a2.f29019bb.equals(a2Var) && !a2.f29058ed.equals(a2Var)) {
            while (i10 < 256) {
                this.A.g(Q[i10], i10);
                i10++;
            }
            return;
        }
        byte[] bArr = new byte[256];
        for (int i11 = 0; i11 < 256; i11++) {
            bArr[i11] = (byte) i11;
        }
        if (a2.f29115j7.equals(a2Var)) {
            str = "MacRoman";
        } else if (a2.f29019bb.equals(a2Var)) {
            str = "Symbol";
        } else if (a2.f29058ed.equals(a2Var)) {
            str = "ZapfDingbats";
        } else {
            str = "Cp1252";
        }
        char[] charArray = h1.d(bArr, str).toCharArray();
        while (i10 < 256) {
            this.A.g(charArray[i10], i10);
            i10++;
        }
    }

    private void Q(d1 d1Var) {
        if (d1Var == null) {
            return;
        }
        d2 x10 = d1Var.x(a2.K);
        if (x10 != null) {
            this.C = x10.t();
        }
        d2 x11 = d1Var.x(a2.A0);
        if (x11 != null) {
            this.D = x11.t();
        }
        d2 x12 = d1Var.x(a2.D3);
        if (x12 != null) {
            this.E = x12.t();
        }
        d2 x13 = d1Var.x(a2.f29294y6);
        if (x13 != null) {
            this.F = x13.t();
        }
        p0 t10 = d1Var.t(a2.f29063f5);
        if (t10 != null) {
            this.G = t10.A(0).t();
            this.H = t10.A(1).t();
            this.I = t10.A(2).t();
            float t11 = t10.A(3).t();
            this.J = t11;
            float f10 = this.G;
            float f11 = this.I;
            if (f10 > f11) {
                this.G = f11;
                this.I = f10;
            }
            float f12 = this.H;
            if (f12 > t11) {
                this.H = t11;
                this.J = f12;
            }
        }
    }

    private void R(byte[] bArr, x xVar, int i10) {
        int i11;
        int i12;
        int i13;
        try {
            x0 x0Var = new x0(new i0(bArr));
            d2 d2Var = null;
            while (true) {
                h2 e10 = x0Var.e();
                if (e10 != null) {
                    if (e10.q() == 200) {
                        if (e10.toString().equals("beginbfchar")) {
                            int u10 = d2Var.u();
                            for (int i14 = 0; i14 < u10; i14++) {
                                String N2 = N((i3) x0Var.e());
                                String N3 = N((i3) x0Var.e());
                                if (N3.length() == 1) {
                                    char charAt = N2.charAt(0);
                                    char charAt2 = N3.charAt(N3.length() - 1);
                                    if (xVar.b(charAt)) {
                                        i11 = xVar.c(charAt);
                                    } else {
                                        i11 = i10;
                                    }
                                    this.f29791w.put(Integer.valueOf(charAt2), new int[]{charAt, i11});
                                }
                            }
                        } else if (e10.toString().equals("beginbfrange")) {
                            int u11 = d2Var.u();
                            for (int i15 = 0; i15 < u11; i15++) {
                                String N4 = N((i3) x0Var.e());
                                String N5 = N((i3) x0Var.e());
                                int charAt3 = N4.charAt(0);
                                char charAt4 = N5.charAt(0);
                                h2 e11 = x0Var.e();
                                if (e11.m()) {
                                    String N6 = N((i3) e11);
                                    if (N6.length() == 1) {
                                        int charAt5 = N6.charAt(N6.length() - 1);
                                        while (charAt3 <= charAt4) {
                                            if (xVar.b(charAt3)) {
                                                i13 = xVar.c(charAt3);
                                            } else {
                                                i13 = i10;
                                            }
                                            this.f29791w.put(Integer.valueOf(charAt5), new int[]{charAt3, i13});
                                            charAt3++;
                                            charAt5++;
                                        }
                                    }
                                } else {
                                    p0 p0Var = (p0) e11;
                                    int i16 = 0;
                                    while (i16 < p0Var.I()) {
                                        String N7 = N(p0Var.B(i16));
                                        if (N7.length() == 1) {
                                            char charAt6 = N7.charAt(N7.length() - 1);
                                            if (xVar.b(charAt3)) {
                                                i12 = xVar.c(charAt3);
                                            } else {
                                                i12 = i10;
                                            }
                                            this.f29791w.put(Integer.valueOf(charAt6), new int[]{charAt3, i12});
                                        }
                                        i16++;
                                        charAt3++;
                                    }
                                }
                            }
                        }
                    } else {
                        d2Var = e10;
                    }
                } else {
                    return;
                }
            }
        } catch (Exception e12) {
            throw new ExceptionConverter(e12);
        }
    }

    private void U(d1 d1Var) {
        int i10;
        try {
            h2 v12 = w2.v1(d1Var.s(a2.Cb));
            d1 d1Var2 = (d1) w2.v1(((p0) w2.v1(d1Var.s(a2.C3))).E(0));
            d2 d2Var = (d2) w2.v1(d1Var2.s(a2.f29049e4));
            if (d2Var != null) {
                i10 = d2Var.u();
            } else {
                i10 = 1000;
            }
            x V = V((p0) w2.v1(d1Var2.s(a2.Dc)));
            Q((d1) w2.v1(d1Var2.s(a2.f29076g5)));
            if (v12 != null) {
                R(w2.B1((h0) v12), V, i10);
            }
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    private x V(p0 p0Var) {
        x xVar = new x();
        if (p0Var == null) {
            return xVar;
        }
        int i10 = 0;
        while (i10 < p0Var.I()) {
            int u10 = ((d2) w2.v1(p0Var.E(i10))).u();
            int i11 = i10 + 1;
            h2 v12 = w2.v1(p0Var.E(i11));
            if (v12.f()) {
                p0 p0Var2 = (p0) v12;
                int i12 = 0;
                while (i12 < p0Var2.I()) {
                    xVar.g(u10, ((d2) w2.v1(p0Var2.E(i12))).u());
                    i12++;
                    u10++;
                }
            } else {
                int u11 = ((d2) v12).u();
                i11++;
                int u12 = ((d2) w2.v1(p0Var.E(i11))).u();
                while (u10 <= u11) {
                    xVar.g(u10, u12);
                    u10++;
                }
            }
            i10 = i11 + 1;
        }
        return xVar;
    }

    @Override // com.lowagie.text.pdf.c
    public int E(int i10) {
        c cVar = this.L;
        if (cVar != null) {
            return cVar.E(i10);
        }
        if (this.K) {
            int[] iArr = this.f29791w.get(Integer.valueOf(i10));
            if (iArr != null) {
                return iArr[1];
            }
            return 0;
        }
        return super.E(i10);
    }

    @Override // com.lowagie.text.pdf.c
    public int F(String str) {
        c cVar = this.L;
        if (cVar != null) {
            return cVar.F(str);
        }
        if (this.K) {
            int i10 = 0;
            for (char c10 : str.toCharArray()) {
                int[] iArr = this.f29791w.get(Integer.valueOf(Character.getNumericValue(c10)));
                if (iArr != null) {
                    i10 += iArr[1];
                }
            }
            return i10;
        }
        return super.F(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u1 S() {
        return this.f29793y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x T() {
        return this.A;
    }

    @Override // com.lowagie.text.pdf.c
    public boolean a(int i10) {
        c cVar = this.L;
        if (cVar != null) {
            return cVar.a(i10);
        }
        if (this.K) {
            return this.f29791w.containsKey(Integer.valueOf(i10));
        }
        return super.a(i10);
    }

    @Override // com.lowagie.text.pdf.c
    byte[] b(int i10) {
        if (this.L != null) {
            return h1.b((char) i10, "UnicodeBigUnmarked");
        }
        if (!this.K) {
            return this.A.b(i10) ? new byte[]{(byte) this.A.c(i10)} : new byte[0];
        }
        int[] iArr = this.f29791w.get(Integer.valueOf(i10));
        if (iArr != null) {
            int i11 = iArr[0];
            return new byte[]{(byte) (i11 / 256), (byte) i11};
        }
        return new byte[0];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.c
    public byte[] c(String str) {
        if (this.L != null) {
            return h1.c(str, "UnicodeBigUnmarked");
        }
        if (this.K) {
            char[] charArray = str.toCharArray();
            int length = charArray.length * 2;
            byte[] bArr = new byte[length];
            int i10 = 0;
            for (char c10 : charArray) {
                int[] iArr = this.f29791w.get(Integer.valueOf(Character.getNumericValue(c10)));
                if (iArr != null) {
                    int i11 = iArr[0];
                    int i12 = i10 + 1;
                    bArr[i10] = (byte) (i11 / 256);
                    i10 = i12 + 1;
                    bArr[i12] = (byte) i11;
                }
            }
            if (i10 == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, i10);
            return bArr2;
        }
        char[] charArray2 = str.toCharArray();
        int length2 = charArray2.length;
        byte[] bArr3 = new byte[length2];
        int i13 = 0;
        for (char c11 : charArray2) {
            if (this.A.b(c11)) {
                bArr3[i13] = (byte) this.A.c(c11);
                i13++;
            }
        }
        if (i13 == length2) {
            return bArr3;
        }
        byte[] bArr4 = new byte[i13];
        System.arraycopy(bArr3, 0, bArr4, 0, i13);
        return bArr4;
    }

    @Override // com.lowagie.text.pdf.c
    public int[] o(int i10) {
        return null;
    }

    @Override // com.lowagie.text.pdf.c
    public String[][] s() {
        return v();
    }

    @Override // com.lowagie.text.pdf.c
    public float t(int i10, float f10) {
        float f11;
        c cVar = this.L;
        if (cVar != null) {
            return cVar.t(i10, f10);
        }
        switch (i10) {
            case 1:
            case 9:
                f11 = this.C;
                break;
            case 2:
                f11 = this.D;
                break;
            case 3:
            case 10:
                f11 = this.E;
                break;
            case 4:
                return this.F;
            case 5:
                f11 = this.G;
                break;
            case 6:
                f11 = this.H;
                break;
            case 7:
                f11 = this.I;
                break;
            case 8:
                f11 = this.J;
                break;
            case 11:
            default:
                return 0.0f;
            case 12:
                f11 = this.I - this.G;
                break;
        }
        return (f11 * f10) / 1000.0f;
    }

    @Override // com.lowagie.text.pdf.c
    public String[][] v() {
        return new String[][]{new String[]{"", "", "", this.f29792x}};
    }

    @Override // com.lowagie.text.pdf.c
    public String w() {
        return this.f29792x;
    }

    @Override // com.lowagie.text.pdf.c
    protected int[] x(int i10, String str) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.c
    public int y(int i10, String str) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.c
    public void M(q3 q3Var, u1 u1Var, Object[] objArr) {
    }
}
