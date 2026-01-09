package com.lowagie.text;

import com.lowagie.text.pdf.d1;
import com.lowagie.text.pdf.f2;
import com.lowagie.text.pdf.m3;
import com.lowagie.text.pdf.u1;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
/* compiled from: Image.java */
/* loaded from: classes4.dex */
public abstract class o extends e0 {

    /* renamed from: h0  reason: collision with root package name */
    public static final int[] f28965h0 = {Sdk$SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: i0  reason: collision with root package name */
    static long f28966i0 = 0;
    protected float A;
    protected float B;
    protected float C;
    protected float D;
    protected float E;
    protected float F;
    protected int G;
    protected Long H;
    private u1 I;
    protected float J;
    private float K;
    protected float L;
    protected float M;
    protected float N;
    protected float O;
    private float P;
    protected b Q;
    protected f2 R;
    protected boolean S;
    protected int T;
    protected byte[] U;
    protected boolean V;
    protected int W;
    protected int X;
    private float Y;
    protected int Z;

    /* renamed from: a0  reason: collision with root package name */
    protected boolean f28967a0;

    /* renamed from: b0  reason: collision with root package name */
    protected tj.a f28968b0;

    /* renamed from: c0  reason: collision with root package name */
    private d1 f28969c0;

    /* renamed from: d0  reason: collision with root package name */
    protected boolean f28970d0;

    /* renamed from: e0  reason: collision with root package name */
    protected o f28971e0;

    /* renamed from: f0  reason: collision with root package name */
    private boolean f28972f0;

    /* renamed from: g0  reason: collision with root package name */
    protected int[] f28973g0;

    /* renamed from: t  reason: collision with root package name */
    protected int f28974t;

    /* renamed from: u  reason: collision with root package name */
    protected URL f28975u;

    /* renamed from: v  reason: collision with root package name */
    protected byte[] f28976v;

    /* renamed from: w  reason: collision with root package name */
    protected int f28977w;

    /* renamed from: x  reason: collision with root package name */
    protected m3[] f28978x;

    /* renamed from: y  reason: collision with root package name */
    protected int f28979y;

    /* renamed from: z  reason: collision with root package name */
    protected String f28980z;

    public o(URL url) {
        super(0.0f, 0.0f);
        this.f28977w = 1;
        this.f28978x = new m3[1];
        this.A = Float.NaN;
        this.B = Float.NaN;
        this.G = -1;
        this.H = x0();
        this.L = 0.0f;
        this.M = 0.0f;
        this.P = 100.0f;
        this.Q = null;
        this.T = 0;
        this.V = false;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.f28967a0 = false;
        this.f28968b0 = null;
        this.f28969c0 = null;
        this.f28970d0 = false;
        this.f28975u = url;
        this.f28979y = 0;
        this.J = 0.0f;
    }

    public static o m0(int i10, int i11, int i12, int i13, byte[] bArr) {
        return n0(i10, i11, i12, i13, bArr, null);
    }

    public static o n0(int i10, int i11, int i12, int i13, byte[] bArr, int[] iArr) {
        if (iArr != null && iArr.length != i12 * 2) {
            throw new BadElementException(p003if.a.a("transparency.length.must.be.equal.to.componentes.2"));
        }
        if (i12 == 1 && i13 == 1) {
            return o0(i10, i11, false, 256, 1, kf.a.d(bArr, i10, i11), iArr);
        }
        s sVar = new s(i10, i11, i12, i13, bArr);
        sVar.f28973g0 = iArr;
        return sVar;
    }

    public static o o0(int i10, int i11, boolean z10, int i12, int i13, byte[] bArr, int[] iArr) {
        if (iArr != null && iArr.length != 2) {
            throw new BadElementException(p003if.a.a("transparency.length.must.be.equal.to.2.with.ccitt.images"));
        }
        q qVar = new q(i10, i11, z10, i12, i13, bArr);
        qVar.f28973g0 = iArr;
        return qVar;
    }

    public static o p0(o oVar) {
        if (oVar == null) {
            return null;
        }
        try {
            return (o) oVar.getClass().getDeclaredConstructor(o.class).newInstance(oVar);
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public static o q0(String str) {
        return r0(n0.k(str));
    }

    public static o r0(URL url) {
        InputStream inputStream = null;
        try {
            InputStream openStream = url.openStream();
            try {
                int read = openStream.read();
                int read2 = openStream.read();
                int read3 = openStream.read();
                int read4 = openStream.read();
                int read5 = openStream.read();
                int read6 = openStream.read();
                int read7 = openStream.read();
                int read8 = openStream.read();
                openStream.close();
                if (read == 71 && read2 == 73 && read3 == 70) {
                    o b10 = p.b(url);
                    if (b10 != null) {
                        b10.a1(url);
                    }
                    return b10;
                } else if (read == 255 && read2 == 216) {
                    o d10 = p.d(url);
                    if (d10 != null) {
                        d10.a1(url);
                    }
                    return d10;
                } else if (read == 0 && read2 == 0 && read3 == 0 && read4 == 12) {
                    o c10 = p.c(url);
                    if (c10 != null) {
                        c10.a1(url);
                    }
                    return c10;
                } else if (read == 255 && read2 == 79 && read3 == 255 && read4 == 81) {
                    o c11 = p.c(url);
                    if (c11 != null) {
                        c11.a1(url);
                    }
                    return c11;
                } else {
                    int[] iArr = f28965h0;
                    if (read == iArr[0] && read2 == iArr[1] && read3 == iArr[2] && read4 == iArr[3]) {
                        o e10 = p.e(url);
                        if (e10 != null) {
                            e10.a1(url);
                        }
                        return e10;
                    } else if (read == 215 && read2 == 205) {
                        t tVar = new t(url);
                        tVar.a1(url);
                        return tVar;
                    } else if (read == 66 && read2 == 77) {
                        o a10 = p.a(url);
                        if (a10 != null) {
                            a10.a1(url);
                        }
                        return a10;
                    } else if ((read == 77 && read2 == 77 && read3 == 0 && read4 == 42) || (read == 73 && read2 == 73 && read3 == 42 && read4 == 0)) {
                        o f10 = p.f(url);
                        if (f10 != null) {
                            f10.a1(url);
                        }
                        return f10;
                    } else if (read == 151 && read2 == 74 && read3 == 66 && read4 == 50 && read5 == 13 && read6 == 10 && read7 == 26 && read8 == 10) {
                        throw new IOException(url.toString() + " is not a recognized imageformat. JBIG2 support has been removed.");
                    } else {
                        throw new IOException(url.toString() + " is not a recognized imageformat.");
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = openStream;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    protected static synchronized Long x0() {
        Long valueOf;
        synchronized (o.class) {
            long j10 = f28966i0 + 1;
            f28966i0 = j10;
            valueOf = Long.valueOf(j10);
        }
        return valueOf;
    }

    public m3 A0() {
        return this.f28978x[0];
    }

    public int[] B0() {
        return this.f28973g0;
    }

    public URL C0() {
        return this.f28975u;
    }

    public float D0() {
        return this.P;
    }

    public boolean E0() {
        return !Float.isNaN(this.A);
    }

    public boolean F0() {
        return !Float.isNaN(this.B);
    }

    public boolean G0() {
        if (this.f28968b0 != null) {
            return true;
        }
        return false;
    }

    public boolean H0() {
        return this.V;
    }

    public boolean I0() {
        if (this.f28974t == 34) {
            return true;
        }
        return false;
    }

    public boolean J0() {
        if (this.f28974t == 35) {
            return true;
        }
        return false;
    }

    public boolean K0() {
        return this.S;
    }

    public boolean L0() {
        return this.f28967a0;
    }

    public boolean M0() {
        return this.f28970d0;
    }

    public boolean N0() {
        if ((this.f28974t == 34 && this.f28977w > 255) || this.Z == 1) {
            return true;
        }
        return false;
    }

    public boolean O0() {
        return this.f28972f0;
    }

    public void P0() {
        if (N0()) {
            this.f28970d0 = true;
            return;
        }
        throw new DocumentException(p003if.a.a("this.image.can.not.be.an.image.mask"));
    }

    public float[] Q0() {
        float[] fArr = new float[8];
        float cos = (float) Math.cos(this.J);
        float sin = (float) Math.sin(this.J);
        float f10 = this.C;
        float f11 = f10 * cos;
        fArr[0] = f11;
        float f12 = f10 * sin;
        fArr[1] = f12;
        float f13 = this.D;
        float f14 = (-f13) * sin;
        fArr[2] = f14;
        float f15 = f13 * cos;
        fArr[3] = f15;
        float f16 = this.J;
        if (f16 < 1.5707963267948966d) {
            fArr[4] = f14;
            fArr[5] = 0.0f;
            fArr[6] = f11;
            fArr[7] = f12 + f15;
        } else if (f16 < 3.141592653589793d) {
            fArr[4] = f11 + f14;
            fArr[5] = f15;
            fArr[6] = 0.0f;
            fArr[7] = f12;
        } else if (f16 < 4.71238898038469d) {
            fArr[4] = f11;
            fArr[5] = f12 + f15;
            fArr[6] = f14;
            fArr[7] = 0.0f;
        } else {
            fArr[4] = 0.0f;
            fArr[5] = f12;
            fArr[6] = f11 + f14;
            fArr[7] = f15;
        }
        return fArr;
    }

    public void R0(float f10, float f11) {
        this.C = f10;
        this.D = f11;
        float[] Q0 = Q0();
        this.E = Q0[6] - Q0[4];
        this.F = Q0[7] - Q0[5];
        b1(0.0f);
    }

    public void S0(float f10) {
        T0(f10, f10);
    }

    public void T0(float f10, float f11) {
        this.C = (H() * f10) / 100.0f;
        this.D = (y() * f11) / 100.0f;
        float[] Q0 = Q0();
        this.E = Q0[6] - Q0[4];
        this.F = Q0[7] - Q0[5];
        b1(0.0f);
    }

    public void U0(float f10, float f11) {
        S0(100.0f);
        float w02 = (f10 * 100.0f) / w0();
        float v02 = (f11 * 100.0f) / v0();
        if (w02 >= v02) {
            w02 = v02;
        }
        S0(w02);
        b1(0.0f);
    }

    public void V0(float f10, float f11) {
        this.A = f10;
        this.B = f11;
    }

    public void W0(o oVar) {
        if (!this.f28970d0) {
            if (oVar.f28970d0) {
                this.f28971e0 = oVar;
                int i10 = oVar.f28977w;
                boolean z10 = true;
                this.f28972f0 = (i10 <= 1 || i10 > 8) ? false : false;
                return;
            }
            throw new DocumentException(p003if.a.a("the.image.mask.is.not.a.mask.did.you.do.makemask"));
        }
        throw new DocumentException(p003if.a.a("an.image.mask.cannot.contain.another.image.mask"));
    }

    public void X0(float f10) {
        float f11 = (f10 + this.K) % 6.2831855f;
        this.J = f11;
        if (f11 < 0.0f) {
            this.J = f11 + 6.2831855f;
        }
        float[] Q0 = Q0();
        this.E = Q0[6] - Q0[4];
        this.F = Q0[7] - Q0[5];
    }

    public float Y() {
        return this.A;
    }

    public void Y0(float f10) {
        X0((f10 / 180.0f) * 3.1415927f);
    }

    public float Z() {
        return this.B;
    }

    public void Z0(m3 m3Var) {
        this.f28978x[0] = m3Var;
    }

    public d1 a0() {
        return this.f28969c0;
    }

    public void a1(URL url) {
        this.f28975u = url;
    }

    public int b0() {
        return this.f28979y;
    }

    public void b1(float f10) {
        this.P = f10;
    }

    public b c0() {
        return this.Q;
    }

    public void c1(tj.a aVar) {
        this.f28968b0 = aVar;
    }

    public int d0() {
        return this.f28977w;
    }

    public int e0() {
        return this.Z;
    }

    public int f0() {
        return this.G;
    }

    @Override // com.lowagie.text.e0, com.lowagie.text.j
    public boolean g() {
        return true;
    }

    public u1 g0() {
        return this.I;
    }

    public tj.a h0() {
        return this.f28968b0;
    }

    public o i0() {
        return this.f28971e0;
    }

    public float j0() {
        float f10 = (this.J - this.K) % 6.2831855f;
        if (f10 < 0.0f) {
            return f10 + 6.2831855f;
        }
        return f10;
    }

    public float k0() {
        return this.L;
    }

    public float l0() {
        return this.M;
    }

    public f2 s0() {
        return this.R;
    }

    public Long t0() {
        return this.H;
    }

    @Override // com.lowagie.text.e0, com.lowagie.text.j
    public int type() {
        return this.f28974t;
    }

    public byte[] u0() {
        return this.f28976v;
    }

    public float v0() {
        return this.F;
    }

    public float w0() {
        return this.E;
    }

    public float y0() {
        return this.O;
    }

    public float z0() {
        return this.N;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public o(o oVar) {
        super(oVar);
        this.f28977w = 1;
        this.f28978x = new m3[1];
        this.A = Float.NaN;
        this.B = Float.NaN;
        this.G = -1;
        this.H = x0();
        this.L = 0.0f;
        this.M = 0.0f;
        this.P = 100.0f;
        this.Q = null;
        this.T = 0;
        this.V = false;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.f28967a0 = false;
        this.f28968b0 = null;
        this.f28969c0 = null;
        this.f28970d0 = false;
        this.f28974t = oVar.f28974t;
        this.f28975u = oVar.f28975u;
        this.f28976v = oVar.f28976v;
        this.f28977w = oVar.f28977w;
        this.f28978x = oVar.f28978x;
        this.f28979y = oVar.f28979y;
        this.f28980z = oVar.f28980z;
        this.A = oVar.A;
        this.B = oVar.B;
        this.C = oVar.C;
        this.D = oVar.D;
        this.E = oVar.E;
        this.F = oVar.F;
        this.H = oVar.H;
        this.I = oVar.I;
        this.J = oVar.J;
        this.K = oVar.K;
        this.L = oVar.L;
        this.M = oVar.M;
        this.N = oVar.N;
        this.O = oVar.O;
        this.P = oVar.P;
        this.Q = oVar.Q;
        this.R = oVar.R;
        this.S = oVar.S;
        this.T = oVar.T;
        this.U = oVar.U;
        this.V = oVar.V;
        this.W = oVar.W;
        this.X = oVar.X;
        this.Y = oVar.Y;
        this.Z = oVar.Z;
        this.f28967a0 = oVar.f28967a0;
        this.f28968b0 = oVar.f28968b0;
        this.f28969c0 = oVar.f28969c0;
        this.f28970d0 = oVar.f28970d0;
        this.f28971e0 = oVar.f28971e0;
        this.f28972f0 = oVar.f28972f0;
        this.f28973g0 = oVar.f28973g0;
    }
}
