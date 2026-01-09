package com.lowagie.text.pdf;

import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.logging.type.LogSeverity;
import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.c;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Type1Font.java */
/* loaded from: classes4.dex */
public class c4 extends c {
    private static pf.a V;
    private static final int[] W = {1, 2, 1};
    private String D;
    private String K;
    private int P;
    private String T;
    private boolean U;

    /* renamed from: w  reason: collision with root package name */
    protected byte[] f29384w;

    /* renamed from: x  reason: collision with root package name */
    private String f29385x;

    /* renamed from: y  reason: collision with root package name */
    private String f29386y;

    /* renamed from: z  reason: collision with root package name */
    private String f29387z;
    private String A = "";
    private float B = 0.0f;
    private boolean C = false;
    private int E = -50;
    private int F = -200;
    private int G = 1000;
    private int H = 900;
    private int I = -100;
    private int J = 50;
    private int L = 700;
    private int M = 480;
    private int N = LogSeverity.EMERGENCY_VALUE;
    private int O = -200;
    private int Q = 80;
    private Map<Object, Object[]> R = new HashMap();
    private Map<String, Object[]> S = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public c4(String str, String str2, boolean z10, byte[] bArr, byte[] bArr2, boolean z11) {
        InputStream A;
        this.K = "FontSpecific";
        this.U = false;
        if (z10 && bArr != null && bArr2 == null) {
            throw new DocumentException(p003if.a.a("two.byte.arrays.are.needed.if.the.type1.font.is.embedded"));
        }
        if (z10 && bArr != null) {
            this.f29384w = bArr2;
        }
        this.f29365g = str2;
        this.f29366h = z10;
        this.T = str;
        this.f29360b = 0;
        t3 t3Var = null;
        t3 t3Var2 = null;
        InputStream inputStream = null;
        t3 t3Var3 = null;
        try {
            if (c.f29358v.containsKey(str)) {
                this.f29366h = false;
                this.U = true;
                byte[] bArr3 = new byte[1024];
                try {
                    if (V == null) {
                        V = new pf.a();
                    }
                    A = c.A("com/lowagie/text/pdf/fonts/" + str + ".afm", V.getClass().getClassLoader());
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    if (A != null) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            int read = A.read(bArr3);
                            if (read < 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr3, 0, read);
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            A.close();
                        } catch (Exception unused) {
                        }
                        try {
                            t3 t3Var4 = new t3(byteArray);
                            try {
                                Q(t3Var4);
                                t3Var4.close();
                            } catch (Throwable th3) {
                                th = th3;
                                t3Var2 = t3Var4;
                                if (t3Var2 != null) {
                                    try {
                                        t3Var2.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } else {
                        String c10 = p003if.a.c("1.not.found.as.resource", str);
                        System.err.println(c10);
                        throw new DocumentException(c10);
                    }
                } catch (Throwable th5) {
                    th = th5;
                    inputStream = A;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            } else if (str.toLowerCase().endsWith(".afm")) {
                try {
                    if (bArr == null) {
                        t3Var = new t3(str, z11, com.lowagie.text.i.f28913t);
                    } else {
                        t3Var = new t3(bArr);
                    }
                    Q(t3Var);
                    t3Var.close();
                } catch (Throwable th6) {
                    if (t3Var != null) {
                        try {
                            t3Var.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th6;
                }
            } else if (str.toLowerCase().endsWith(".pfm")) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    if (bArr == null) {
                        t3Var3 = new t3(str, z11, com.lowagie.text.i.f28913t);
                    } else {
                        t3Var3 = new t3(bArr);
                    }
                    r3.a(t3Var3, byteArrayOutputStream2);
                    t3Var3.close();
                    t3 t3Var5 = new t3(byteArrayOutputStream2.toByteArray());
                    try {
                        Q(t3Var5);
                        t3Var5.close();
                    } catch (Throwable th7) {
                        t3Var3 = t3Var5;
                        th = th7;
                        if (t3Var3 != null) {
                            try {
                                t3Var3.close();
                            } catch (Exception unused5) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            } else {
                throw new DocumentException(p003if.a.c("1.is.not.an.afm.or.pfm.font.file", str));
            }
        } catch (Exception unused6) {
        }
        String trim = this.K.trim();
        this.K = trim;
        if (trim.equals("AdobeStandardEncoding") || this.K.equals("StandardEncoding")) {
            this.f29368j = false;
        }
        if (!this.f29365g.startsWith("#")) {
            h1.c(TokenAuthenticationScheme.SCHEME_DELIMITER, str2);
        }
        d();
    }

    private d1 N(u1 u1Var, int i10, int i11, byte[] bArr) {
        boolean z10;
        h2 h2Var;
        d1 d1Var = new d1(a2.f29050e5);
        d1Var.D(a2.Xa, a2.Vb);
        d1Var.D(a2.V, new a2(this.f29385x));
        if (!this.f29365g.equals("Cp1252") && !this.f29365g.equals("MacRoman")) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!this.f29368j || this.f29373o != null) {
            int i12 = i10;
            while (true) {
                if (i12 > i11) {
                    break;
                } else if (!this.f29362d[i12].equals(".notdef")) {
                    i10 = i12;
                    break;
                } else {
                    i12++;
                }
            }
            if (z10) {
                a2 a2Var = a2.f29184p4;
                if (this.f29365g.equals("Cp1252")) {
                    h2Var = a2.Lc;
                } else {
                    h2Var = a2.f29115j7;
                }
                d1Var.D(a2Var, h2Var);
            } else {
                d1 d1Var2 = new d1(a2.f29184p4);
                p0 p0Var = new p0();
                boolean z11 = true;
                for (int i13 = i10; i13 <= i11; i13++) {
                    if (bArr[i13] != 0) {
                        if (z11) {
                            p0Var.s(new d2(i13));
                            z11 = false;
                        }
                        p0Var.s(new a2(this.f29362d[i13]));
                    } else {
                        z11 = true;
                    }
                }
                d1Var2.D(a2.L3, p0Var);
                d1Var.D(a2.f29184p4, d1Var2);
            }
        }
        if (this.f29373o != null || this.f29369k || !this.U || (!this.f29368j && !z10)) {
            d1Var.D(a2.P4, new d2(i10));
            d1Var.D(a2.O6, new d2(i11));
            p0 p0Var2 = new p0();
            while (i10 <= i11) {
                if (bArr[i10] == 0) {
                    p0Var2.s(new d2(0));
                } else {
                    p0Var2.s(new d2(this.f29361c[i10]));
                }
                i10++;
            }
            d1Var.D(a2.Jc, p0Var2);
        }
        if (!this.U && u1Var != null) {
            d1Var.D(a2.f29076g5, u1Var);
        }
        return d1Var;
    }

    private d1 O(u1 u1Var) {
        int i10;
        if (this.U) {
            return null;
        }
        d1 d1Var = new d1(a2.f29076g5);
        d1Var.D(a2.K, new d2(this.N));
        d1Var.D(a2.A0, new d2(this.L));
        d1Var.D(a2.D3, new d2(this.O));
        d1Var.D(a2.f29063f5, new y2(this.E, this.F, this.G, this.H));
        d1Var.D(a2.f29137l5, new a2(this.f29385x));
        d1Var.D(a2.f29294y6, new d2(this.B));
        d1Var.D(a2.Ma, new d2(this.Q));
        if (u1Var != null) {
            d1Var.D(a2.f29089h5, u1Var);
        }
        boolean z10 = this.C;
        if (this.f29368j) {
            i10 = 4;
        } else {
            i10 = 32;
        }
        int i11 = (z10 ? 1 : 0) | i10;
        if (this.B < 0.0f) {
            i11 |= 64;
        }
        if (this.f29385x.contains("Caps") || this.f29385x.endsWith("SC")) {
            i11 |= 131072;
        }
        if (this.A.equals("Bold")) {
            i11 |= MediaHttpUploader.MINIMUM_CHUNK_SIZE;
        }
        d1Var.D(a2.Z4, new d2(i11));
        return d1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.c
    public void M(q3 q3Var, u1 u1Var, Object[] objArr) {
        boolean z10;
        u1 u1Var2;
        int i10 = 0;
        int intValue = ((Integer) objArr[0]).intValue();
        int intValue2 = ((Integer) objArr[1]).intValue();
        byte[] bArr = (byte[]) objArr[2];
        if (((Boolean) objArr[3]).booleanValue() && this.f29371m) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            intValue2 = bArr.length - 1;
            for (int i11 = 0; i11 < bArr.length; i11++) {
                bArr[i11] = 1;
            }
        } else {
            i10 = intValue;
        }
        h3 P = P();
        if (P != null) {
            u1Var2 = q3Var.B(P).a();
        } else {
            u1Var2 = null;
        }
        d1 O = O(u1Var2);
        if (O != null) {
            u1Var2 = q3Var.B(O).a();
        }
        q3Var.E(N(u1Var2, i10, intValue2, bArr), u1Var);
    }

    public h3 P() {
        t3 t3Var;
        AutoCloseable autoCloseable = null;
        if (!this.U) {
            try {
                if (this.f29366h) {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        String str = this.T;
                        sb2.append(str.substring(0, str.length() - 3));
                        sb2.append("pfb");
                        String sb3 = sb2.toString();
                        byte[] bArr = this.f29384w;
                        if (bArr == null) {
                            t3Var = new t3(sb3, true, com.lowagie.text.i.f28913t);
                        } else {
                            t3Var = new t3(bArr);
                        }
                        byte[] bArr2 = new byte[t3Var.f() - 18];
                        int[] iArr = new int[3];
                        int i10 = 0;
                        for (int i11 = 0; i11 < 3; i11++) {
                            if (t3Var.read() == 128) {
                                if (t3Var.read() == W[i11]) {
                                    int read = t3Var.read() + (t3Var.read() << 8) + (t3Var.read() << 16) + (t3Var.read() << 24);
                                    iArr[i11] = read;
                                    while (read != 0) {
                                        int read2 = t3Var.read(bArr2, i10, read);
                                        if (read2 >= 0) {
                                            i10 += read2;
                                            read -= read2;
                                        } else {
                                            throw new DocumentException(p003if.a.c("premature.end.in.1", sb3));
                                        }
                                    }
                                } else {
                                    throw new DocumentException(p003if.a.c("incorrect.segment.type.in.1", sb3));
                                }
                            } else {
                                throw new DocumentException(p003if.a.c("start.marker.missing.in.1", sb3));
                            }
                        }
                        c.a aVar = new c.a(bArr2, iArr, this.f29367i);
                        try {
                            t3Var.close();
                        } catch (Exception unused) {
                        }
                        return aVar;
                    } catch (Exception e10) {
                        throw new DocumentException(e10);
                    }
                }
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        autoCloseable.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th2;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0346, code lost:
        if (r1 == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0348, code lost:
        r2 = r17.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x034c, code lost:
        if (r2 == null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x034e, code lost:
        r3 = new java.util.StringTokenizer(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0357, code lost:
        if (r3.hasMoreTokens() != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x035a, code lost:
        r2 = r3.nextToken();
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0364, code lost:
        if (r2.equals("KPX") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0366, code lost:
        r2 = r3.nextToken();
        r4 = r3.nextToken();
        r3 = java.lang.Integer.parseInt(r3.nextToken());
        r8 = r16.S.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x037e, code lost:
        if (r8 != null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0380, code lost:
        r16.S.put(r2, new java.lang.Object[]{r4, java.lang.Integer.valueOf(r3)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0390, code lost:
        r9 = r8.length;
        r10 = new java.lang.Object[r9 + 2];
        java.lang.System.arraycopy(r8, 0, r10, 0, r9);
        r10[r9] = r4;
        r10[r9 + 1] = java.lang.Integer.valueOf(r3);
        r16.S.put(r2, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x03ad, code lost:
        if (r2.equals("EndKernPairs") == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x03b0, code lost:
        r7 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03b1, code lost:
        if (r7 != false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x03b3, code lost:
        r17.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x03b6, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x03c4, code lost:
        throw new com.lowagie.text.DocumentException(p003if.a.c("missing.endkernpairs.in.1", r16.T));
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03d2, code lost:
        throw new com.lowagie.text.DocumentException(p003if.a.c("missing.endfontmetrics.in.1", r16.T));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Q(com.lowagie.text.pdf.t3 r17) {
        /*
            Method dump skipped, instructions count: 1152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.c4.Q(com.lowagie.text.pdf.t3):void");
    }

    @Override // com.lowagie.text.pdf.c
    public String[][] s() {
        return new String[][]{new String[]{"", "", "", this.f29387z}};
    }

    @Override // com.lowagie.text.pdf.c
    public float t(int i10, float f10) {
        int i11;
        switch (i10) {
            case 1:
            case 9:
                i11 = this.N;
                break;
            case 2:
                i11 = this.L;
                break;
            case 3:
            case 10:
                i11 = this.O;
                break;
            case 4:
                return this.B;
            case 5:
                i11 = this.E;
                break;
            case 6:
                i11 = this.F;
                break;
            case 7:
                i11 = this.G;
                break;
            case 8:
                i11 = this.H;
                break;
            case 11:
            default:
                return 0.0f;
            case 12:
                i11 = this.G - this.E;
                break;
            case 13:
                i11 = this.I;
                break;
            case 14:
                i11 = this.J;
                break;
        }
        return (i11 * f10) / 1000.0f;
    }

    @Override // com.lowagie.text.pdf.c
    public String[][] v() {
        return new String[][]{new String[]{"", "", "", this.f29386y}};
    }

    @Override // com.lowagie.text.pdf.c
    public String w() {
        return this.f29385x;
    }

    @Override // com.lowagie.text.pdf.c
    protected int[] x(int i10, String str) {
        Object[] objArr;
        if (str == null) {
            objArr = this.R.get(Integer.valueOf(i10));
        } else if (str.equals(".notdef")) {
            return null;
        } else {
            objArr = this.R.get(str);
        }
        if (objArr == null) {
            return null;
        }
        return (int[]) objArr[3];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.c
    public int y(int i10, String str) {
        Object[] objArr;
        if (str == null) {
            objArr = this.R.get(Integer.valueOf(i10));
        } else if (str.equals(".notdef")) {
            return 0;
        } else {
            objArr = this.R.get(str);
        }
        if (objArr == null) {
            return 0;
        }
        return ((Integer) objArr[1]).intValue();
    }
}
