package org.bouncycastle.asn1;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* loaded from: classes5.dex */
public class q extends t {

    /* renamed from: c  reason: collision with root package name */
    static final g0 f49807c = new a(q.class, 6);

    /* renamed from: d  reason: collision with root package name */
    private static final ConcurrentMap<b, q> f49808d = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    private final String f49809a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f49810b;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.g0
        t d(k1 k1Var) {
            return q.s(k1Var.u(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f49811a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f49812b;

        b(byte[] bArr) {
            this.f49811a = oo.a.p(bArr);
            this.f49812b = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return oo.a.a(this.f49812b, ((b) obj).f49812b);
            }
            return false;
        }

        public int hashCode() {
            return this.f49811a;
        }
    }

    public q(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (A(str)) {
            this.f49809a = str;
            return;
        }
        throw new IllegalArgumentException("string " + str + " not an OID");
    }

    private static boolean A(String str) {
        char charAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (charAt = str.charAt(0)) < '0' || charAt > '2') {
            return false;
        }
        return v.v(str, 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q s(byte[] bArr, boolean z10) {
        q qVar = f49808d.get(new b(bArr));
        if (qVar == null) {
            return new q(bArr, z10);
        }
        return qVar;
    }

    private void t(ByteArrayOutputStream byteArrayOutputStream) {
        ol.i iVar = new ol.i(this.f49809a);
        int parseInt = Integer.parseInt(iVar.b()) * 40;
        String b10 = iVar.b();
        if (b10.length() <= 18) {
            v.w(byteArrayOutputStream, parseInt + Long.parseLong(b10));
        } else {
            v.x(byteArrayOutputStream, new BigInteger(b10).add(BigInteger.valueOf(parseInt)));
        }
        while (iVar.a()) {
            String b11 = iVar.b();
            if (b11.length() <= 18) {
                v.w(byteArrayOutputStream, Long.parseLong(b11));
            } else {
                v.x(byteArrayOutputStream, new BigInteger(b11));
            }
        }
    }

    public static q u(byte[] bArr) {
        return s(bArr, true);
    }

    private synchronized byte[] v() {
        if (this.f49810b == null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            t(byteArrayOutputStream);
            this.f49810b = byteArrayOutputStream.toByteArray();
        }
        return this.f49810b;
    }

    public static q x(Object obj) {
        if (obj != null && !(obj instanceof q)) {
            if (obj instanceof ol.c) {
                t d10 = ((ol.c) obj).d();
                if (d10 instanceof q) {
                    return (q) d10;
                }
            } else if (obj instanceof byte[]) {
                try {
                    return (q) f49807c.b((byte[]) obj);
                } catch (IOException e10) {
                    throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e10.getMessage());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        return (q) obj;
    }

    public static q y(b0 b0Var, boolean z10) {
        if (!z10 && !b0Var.G()) {
            t B = b0Var.B();
            if (!(B instanceof q)) {
                return u(r.s(B).u());
            }
        }
        return (q) f49807c.e(b0Var, z10);
    }

    public boolean B(q qVar) {
        String w10 = w();
        String w11 = qVar.w();
        if (w10.length() > w11.length() && w10.charAt(w11.length()) == '.' && w10.startsWith(w11)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (tVar == this) {
            return true;
        }
        if (!(tVar instanceof q)) {
            return false;
        }
        return this.f49809a.equals(((q) tVar).f49809a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        return this.f49809a.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.o(z10, 6, v());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, v().length);
    }

    public q r(String str) {
        return new q(this, str);
    }

    public String toString() {
        return w();
    }

    public String w() {
        return this.f49809a;
    }

    public q z() {
        b bVar = new b(v());
        ConcurrentMap<b, q> concurrentMap = f49808d;
        q qVar = concurrentMap.get(bVar);
        if (qVar == null) {
            q putIfAbsent = concurrentMap.putIfAbsent(bVar, this);
            if (putIfAbsent == null) {
                return this;
            }
            return putIfAbsent;
        }
        return qVar;
    }

    q(q qVar, String str) {
        if (!v.v(str, 0)) {
            throw new IllegalArgumentException("string " + str + " not a valid OID branch");
        }
        this.f49809a = qVar.w() + "." + str;
    }

    q(byte[] bArr, boolean z10) {
        int i10;
        byte[] bArr2 = bArr;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z11 = true;
        BigInteger bigInteger = null;
        int i11 = 0;
        long j10 = 0;
        while (i11 != bArr2.length) {
            int i12 = bArr2[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (j10 <= 72057594037927808L) {
                i10 = i11;
                long j11 = j10 + (i12 & 127);
                if ((i12 & 128) == 0) {
                    if (z11) {
                        if (j11 < 40) {
                            stringBuffer.append('0');
                        } else if (j11 < 80) {
                            stringBuffer.append('1');
                            j11 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j11 -= 80;
                        }
                        z11 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(j11);
                    j10 = 0;
                    i11 = i10 + 1;
                } else {
                    j10 = j11 << 7;
                    i11 = i10 + 1;
                }
            } else {
                i10 = i11;
                BigInteger or = (bigInteger == null ? BigInteger.valueOf(j10) : bigInteger).or(BigInteger.valueOf(i12 & 127));
                if ((i12 & 128) == 0) {
                    if (z11) {
                        stringBuffer.append('2');
                        or = or.subtract(BigInteger.valueOf(80L));
                        z11 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(or);
                    bigInteger = null;
                    j10 = 0;
                    i11 = i10 + 1;
                } else {
                    bigInteger = or.shiftLeft(7);
                    i11 = i10 + 1;
                }
            }
        }
        this.f49809a = stringBuffer.toString();
        this.f49810b = z10 ? oo.a.e(bArr) : bArr2;
    }
}
