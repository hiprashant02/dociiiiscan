package j9;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.math.BigDecimal;
import java.math.BigInteger;
import k9.e;
import l9.d;
import n9.f;
/* compiled from: ParserBase.java */
/* loaded from: classes2.dex */
public abstract class b extends c {
    static final BigInteger D;
    static final BigInteger E;
    static final BigInteger F;
    static final BigInteger G;
    static final BigDecimal H;
    static final BigDecimal I;
    static final BigDecimal J;
    static final BigDecimal K;
    protected int A;
    protected int B;
    protected int C;

    /* renamed from: c  reason: collision with root package name */
    protected final k9.b f47047c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f47048d;

    /* renamed from: e  reason: collision with root package name */
    protected int f47049e;

    /* renamed from: f  reason: collision with root package name */
    protected int f47050f;

    /* renamed from: g  reason: collision with root package name */
    protected long f47051g;

    /* renamed from: h  reason: collision with root package name */
    protected int f47052h;

    /* renamed from: i  reason: collision with root package name */
    protected int f47053i;

    /* renamed from: j  reason: collision with root package name */
    protected long f47054j;

    /* renamed from: k  reason: collision with root package name */
    protected int f47055k;

    /* renamed from: l  reason: collision with root package name */
    protected int f47056l;

    /* renamed from: m  reason: collision with root package name */
    protected d f47057m;

    /* renamed from: n  reason: collision with root package name */
    protected JsonToken f47058n;

    /* renamed from: o  reason: collision with root package name */
    protected final f f47059o;

    /* renamed from: p  reason: collision with root package name */
    protected char[] f47060p;

    /* renamed from: q  reason: collision with root package name */
    protected boolean f47061q;

    /* renamed from: r  reason: collision with root package name */
    protected n9.b f47062r;

    /* renamed from: s  reason: collision with root package name */
    protected byte[] f47063s;

    /* renamed from: t  reason: collision with root package name */
    protected int f47064t;

    /* renamed from: u  reason: collision with root package name */
    protected int f47065u;

    /* renamed from: v  reason: collision with root package name */
    protected long f47066v;

    /* renamed from: w  reason: collision with root package name */
    protected double f47067w;

    /* renamed from: x  reason: collision with root package name */
    protected BigInteger f47068x;

    /* renamed from: y  reason: collision with root package name */
    protected BigDecimal f47069y;

    /* renamed from: z  reason: collision with root package name */
    protected boolean f47070z;

    static {
        BigInteger valueOf = BigInteger.valueOf(-2147483648L);
        D = valueOf;
        BigInteger valueOf2 = BigInteger.valueOf(2147483647L);
        E = valueOf2;
        BigInteger valueOf3 = BigInteger.valueOf(Long.MIN_VALUE);
        F = valueOf3;
        BigInteger valueOf4 = BigInteger.valueOf(Long.MAX_VALUE);
        G = valueOf4;
        H = new BigDecimal(valueOf3);
        I = new BigDecimal(valueOf4);
        J = new BigDecimal(valueOf);
        K = new BigDecimal(valueOf2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b(k9.b bVar, int i10) {
        super(i10);
        l9.b bVar2;
        this.f47052h = 1;
        this.f47055k = 1;
        this.f47064t = 0;
        this.f47047c = bVar;
        this.f47059o = bVar.i();
        if (JsonParser.Feature.STRICT_DUPLICATE_DETECTION.enabledIn(i10)) {
            bVar2 = l9.b.f(this);
        } else {
            bVar2 = null;
        }
        this.f47057m = d.k(bVar2);
    }

    private void x1(int i10) {
        try {
            if (i10 == 16) {
                this.f47069y = this.f47059o.f();
                this.f47064t = 16;
            } else {
                this.f47067w = this.f47059o.g();
                this.f47064t = 8;
            }
        } catch (NumberFormatException e10) {
            e1("Malformed numeric value '" + this.f47059o.h() + "'", e10);
        }
    }

    private void y1(int i10, char[] cArr, int i11, int i12) {
        String h10 = this.f47059o.h();
        try {
            if (e.b(cArr, i11, i12, this.f47070z)) {
                this.f47066v = Long.parseLong(h10);
                this.f47064t = 2;
            } else {
                this.f47068x = new BigInteger(h10);
                this.f47064t = 4;
            }
        } catch (NumberFormatException e10) {
            e1("Malformed numeric value '" + h10 + "'", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void A1(int i10, char c10) {
        C0("Unexpected close marker '" + ((char) i10) + "': expected '" + c10 + "' (for " + this.f47057m.c() + " starting at " + ("" + this.f47057m.o(this.f47047c.k())) + ")");
    }

    protected void B1() {
        int i10 = this.f47064t;
        if ((i10 & 8) != 0) {
            this.f47069y = e.c(T());
        } else if ((i10 & 4) != 0) {
            this.f47069y = new BigDecimal(this.f47068x);
        } else if ((i10 & 2) != 0) {
            this.f47069y = BigDecimal.valueOf(this.f47066v);
        } else if ((i10 & 1) != 0) {
            this.f47069y = BigDecimal.valueOf(this.f47065u);
        } else {
            Z0();
        }
        this.f47064t |= 16;
    }

    protected void C1() {
        int i10 = this.f47064t;
        if ((i10 & 16) != 0) {
            this.f47068x = this.f47069y.toBigInteger();
        } else if ((i10 & 2) != 0) {
            this.f47068x = BigInteger.valueOf(this.f47066v);
        } else if ((i10 & 1) != 0) {
            this.f47068x = BigInteger.valueOf(this.f47065u);
        } else if ((i10 & 8) != 0) {
            this.f47068x = BigDecimal.valueOf(this.f47067w).toBigInteger();
        } else {
            Z0();
        }
        this.f47064t |= 4;
    }

    protected void D1() {
        int i10 = this.f47064t;
        if ((i10 & 16) != 0) {
            this.f47067w = this.f47069y.doubleValue();
        } else if ((i10 & 4) != 0) {
            this.f47067w = this.f47068x.doubleValue();
        } else if ((i10 & 2) != 0) {
            this.f47067w = this.f47066v;
        } else if ((i10 & 1) != 0) {
            this.f47067w = this.f47065u;
        } else {
            Z0();
        }
        this.f47064t |= 8;
    }

    protected void E1() {
        int i10 = this.f47064t;
        if ((i10 & 2) != 0) {
            long j10 = this.f47066v;
            int i11 = (int) j10;
            if (i11 != j10) {
                C0("Numeric value (" + T() + ") out of range of int");
            }
            this.f47065u = i11;
        } else if ((i10 & 4) != 0) {
            if (D.compareTo(this.f47068x) > 0 || E.compareTo(this.f47068x) < 0) {
                L1();
            }
            this.f47065u = this.f47068x.intValue();
        } else if ((i10 & 8) != 0) {
            double d10 = this.f47067w;
            if (d10 < -2.147483648E9d || d10 > 2.147483647E9d) {
                L1();
            }
            this.f47065u = (int) this.f47067w;
        } else if ((i10 & 16) != 0) {
            if (J.compareTo(this.f47069y) > 0 || K.compareTo(this.f47069y) < 0) {
                L1();
            }
            this.f47065u = this.f47069y.intValue();
        } else {
            Z0();
        }
        this.f47064t |= 1;
    }

    protected void F1() {
        int i10 = this.f47064t;
        if ((i10 & 1) != 0) {
            this.f47066v = this.f47065u;
        } else if ((i10 & 4) != 0) {
            if (F.compareTo(this.f47068x) > 0 || G.compareTo(this.f47068x) < 0) {
                M1();
            }
            this.f47066v = this.f47068x.longValue();
        } else if ((i10 & 8) != 0) {
            double d10 = this.f47067w;
            if (d10 < -9.223372036854776E18d || d10 > 9.223372036854776E18d) {
                M1();
            }
            this.f47066v = (long) this.f47067w;
        } else if ((i10 & 16) != 0) {
            if (H.compareTo(this.f47069y) > 0 || I.compareTo(this.f47069y) < 0) {
                M1();
            }
            this.f47066v = this.f47069y.longValue();
        } else {
            Z0();
        }
        this.f47064t |= 2;
    }

    protected abstract boolean G1();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void H1() {
        if (!G1()) {
            G0();
        }
    }

    protected IllegalArgumentException I1(com.fasterxml.jackson.core.a aVar, int i10, int i11) {
        return J1(aVar, i10, i11, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public IllegalArgumentException J1(com.fasterxml.jackson.core.a aVar, int i10, int i11, String str) {
        String str2;
        if (i10 <= 32) {
            str2 = "Illegal white space character (code 0x" + Integer.toHexString(i10) + ") as character #" + (i11 + 1) + " of 4-char base64 unit: can only used between units";
        } else if (aVar.i(i10)) {
            str2 = "Unexpected padding character ('" + aVar.f() + "') as character #" + (i11 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (Character.isDefined(i10) && !Character.isISOControl(i10)) {
            str2 = "Illegal character '" + ((char) i10) + "' (code 0x" + Integer.toHexString(i10) + ") in base64 content";
        } else {
            str2 = "Illegal character (code 0x" + Integer.toHexString(i10) + ") in base64 content";
        }
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        return new IllegalArgumentException(str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void K1(String str) {
        C0("Invalid numeric value: " + str);
    }

    protected void L1() {
        C0("Numeric value (" + T() + ") out of range of int (-2147483648 - 2147483647)");
    }

    protected void M1() {
        C0("Numeric value (" + T() + ") out of range of long (-9223372036854775808 - 9223372036854775807)");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void N1(int i10, String str) {
        String str2 = "Unexpected character (" + c.s0(i10) + ") in numeric value";
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        C0(str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final JsonToken O1(boolean z10, int i10, int i11, int i12) {
        if (i11 < 1 && i12 < 1) {
            return R1(z10, i10);
        }
        return Q1(z10, i10, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final JsonToken P1(String str, double d10) {
        this.f47059o.u(str);
        this.f47067w = d10;
        this.f47064t = 8;
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final JsonToken Q1(boolean z10, int i10, int i11, int i12) {
        this.f47070z = z10;
        this.A = i10;
        this.B = i11;
        this.C = i12;
        this.f47064t = 0;
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final JsonToken R1(boolean z10, int i10) {
        this.f47070z = z10;
        this.A = i10;
        this.B = 0;
        this.C = 0;
        this.f47064t = 0;
        return JsonToken.VALUE_NUMBER_INT;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public BigInteger c() {
        int i10 = this.f47064t;
        if ((i10 & 4) == 0) {
            if (i10 == 0) {
                w1(4);
            }
            if ((this.f47064t & 4) == 0) {
                C1();
            }
        }
        return this.f47068x;
    }

    @Override // com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f47048d) {
            this.f47048d = true;
            try {
                f1();
            } finally {
                z1();
            }
        }
    }

    protected abstract void f1();

    /* JADX INFO: Access modifiers changed from: protected */
    public final int k1(com.fasterxml.jackson.core.a aVar, char c10, int i10) {
        if (c10 == '\\') {
            char s12 = s1();
            if (s12 <= ' ' && i10 == 0) {
                return -1;
            }
            int d10 = aVar.d(s12);
            if (d10 >= 0) {
                return d10;
            }
            throw I1(aVar, s12, i10);
        }
        throw I1(aVar, c10, i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int m1(com.fasterxml.jackson.core.a aVar, int i10, int i11) {
        if (i10 == 92) {
            char s12 = s1();
            if (s12 <= ' ' && i11 == 0) {
                return -1;
            }
            int e10 = aVar.e(s12);
            if (e10 >= 0) {
                return e10;
            }
            throw I1(aVar, s12, i11);
        }
        throw I1(aVar, i10, i11);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public String r() {
        d n10;
        JsonToken jsonToken = this.f47071b;
        if ((jsonToken == JsonToken.START_OBJECT || jsonToken == JsonToken.START_ARRAY) && (n10 = this.f47057m.n()) != null) {
            return n10.m();
        }
        return this.f47057m.m();
    }

    protected abstract char s1();

    @Override // com.fasterxml.jackson.core.JsonParser
    public BigDecimal t() {
        int i10 = this.f47064t;
        if ((i10 & 16) == 0) {
            if (i10 == 0) {
                w1(16);
            }
            if ((this.f47064t & 16) == 0) {
                B1();
            }
        }
        return this.f47069y;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int t1() {
        u0();
        return -1;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public double u() {
        int i10 = this.f47064t;
        if ((i10 & 8) == 0) {
            if (i10 == 0) {
                w1(8);
            }
            if ((this.f47064t & 8) == 0) {
                D1();
            }
        }
        return this.f47067w;
    }

    @Override // j9.c
    protected void u0() {
        if (!this.f47057m.f()) {
            I0(": expected close marker for " + this.f47057m.c() + " (from " + this.f47057m.o(this.f47047c.k()) + ")");
        }
    }

    public n9.b u1() {
        n9.b bVar = this.f47062r;
        if (bVar == null) {
            this.f47062r = new n9.b();
        } else {
            bVar.reset();
        }
        return this.f47062r;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public float v() {
        return (float) u();
    }

    protected int v1() {
        if (this.f47071b == JsonToken.VALUE_NUMBER_INT) {
            char[] o10 = this.f47059o.o();
            int p10 = this.f47059o.p();
            int i10 = this.A;
            if (this.f47070z) {
                p10++;
            }
            if (i10 <= 9) {
                int g10 = e.g(o10, p10, i10);
                if (this.f47070z) {
                    g10 = -g10;
                }
                this.f47065u = g10;
                this.f47064t = 1;
                return g10;
            }
        }
        w1(1);
        if ((this.f47064t & 1) == 0) {
            E1();
        }
        return this.f47065u;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public int w() {
        int i10 = this.f47064t;
        if ((i10 & 1) == 0) {
            if (i10 == 0) {
                return v1();
            }
            if ((i10 & 1) == 0) {
                E1();
            }
        }
        return this.f47065u;
    }

    protected void w1(int i10) {
        JsonToken jsonToken = this.f47071b;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT) {
            char[] o10 = this.f47059o.o();
            int p10 = this.f47059o.p();
            int i11 = this.A;
            if (this.f47070z) {
                p10++;
            }
            if (i11 <= 9) {
                int g10 = e.g(o10, p10, i11);
                if (this.f47070z) {
                    g10 = -g10;
                }
                this.f47065u = g10;
                this.f47064t = 1;
            } else if (i11 <= 18) {
                long h10 = e.h(o10, p10, i11);
                boolean z10 = this.f47070z;
                if (z10) {
                    h10 = -h10;
                }
                if (i11 == 10) {
                    if (z10) {
                        if (h10 >= -2147483648L) {
                            this.f47065u = (int) h10;
                            this.f47064t = 1;
                            return;
                        }
                    } else if (h10 <= 2147483647L) {
                        this.f47065u = (int) h10;
                        this.f47064t = 1;
                        return;
                    }
                }
                this.f47066v = h10;
                this.f47064t = 2;
            } else {
                y1(i10, o10, p10, i11);
            }
        } else if (jsonToken == JsonToken.VALUE_NUMBER_FLOAT) {
            x1(i10);
        } else {
            C0("Current token (" + this.f47071b + ") not numeric, can not use numeric value accessors");
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public long x() {
        int i10 = this.f47064t;
        if ((i10 & 2) == 0) {
            if (i10 == 0) {
                w1(2);
            }
            if ((this.f47064t & 2) == 0) {
                F1();
            }
        }
        return this.f47066v;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void z1() {
        this.f47059o.q();
        char[] cArr = this.f47060p;
        if (cArr != null) {
            this.f47060p = null;
            this.f47047c.n(cArr);
        }
    }
}
