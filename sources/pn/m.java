package pn;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class m extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final int f50578a;

    /* renamed from: b  reason: collision with root package name */
    private final long f50579b;

    /* renamed from: c  reason: collision with root package name */
    private final long f50580c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f50581d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f50582e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f50583f;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f50584g;

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f50585h;

    public m(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f50578a = 0;
        this.f50579b = j10;
        this.f50581d = oo.a.e(bArr);
        this.f50582e = oo.a.e(bArr2);
        this.f50583f = oo.a.e(bArr3);
        this.f50584g = oo.a.e(bArr4);
        this.f50585h = oo.a.e(bArr5);
        this.f50580c = -1L;
    }

    public static m j(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.m mVar;
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        if (this.f50580c >= 0) {
            mVar = new org.bouncycastle.asn1.m(1L);
        } else {
            mVar = new org.bouncycastle.asn1.m(0L);
        }
        eVar.a(mVar);
        org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
        eVar2.a(new org.bouncycastle.asn1.m(this.f50579b));
        eVar2.a(new k1(this.f50581d));
        eVar2.a(new k1(this.f50582e));
        eVar2.a(new k1(this.f50583f));
        eVar2.a(new k1(this.f50584g));
        if (this.f50580c >= 0) {
            eVar2.a(new r1(false, 0, new org.bouncycastle.asn1.m(this.f50580c)));
        }
        eVar.a(new o1(eVar2));
        eVar.a(new r1(true, 0, new k1(this.f50585h)));
        return new o1(eVar);
    }

    public byte[] h() {
        return oo.a.e(this.f50585h);
    }

    public long i() {
        return this.f50579b;
    }

    public long k() {
        return this.f50580c;
    }

    public byte[] l() {
        return oo.a.e(this.f50583f);
    }

    public byte[] m() {
        return oo.a.e(this.f50584g);
    }

    public byte[] n() {
        return oo.a.e(this.f50582e);
    }

    public byte[] o() {
        return oo.a.e(this.f50581d);
    }

    public int p() {
        return this.f50578a;
    }

    public m(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, long j11) {
        this.f50578a = 1;
        this.f50579b = j10;
        this.f50581d = oo.a.e(bArr);
        this.f50582e = oo.a.e(bArr2);
        this.f50583f = oo.a.e(bArr3);
        this.f50584g = oo.a.e(bArr4);
        this.f50585h = oo.a.e(bArr5);
        this.f50580c = j11;
    }

    private m(w wVar) {
        long j10;
        org.bouncycastle.asn1.m s10 = org.bouncycastle.asn1.m.s(wVar.v(0));
        if (!s10.w(0) && !s10.w(1)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f50578a = s10.z();
        if (wVar.size() != 2 && wVar.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        w t10 = w.t(wVar.v(1));
        this.f50579b = org.bouncycastle.asn1.m.s(t10.v(0)).C();
        this.f50581d = oo.a.e(r.s(t10.v(1)).u());
        this.f50582e = oo.a.e(r.s(t10.v(2)).u());
        this.f50583f = oo.a.e(r.s(t10.v(3)).u());
        this.f50584g = oo.a.e(r.s(t10.v(4)).u());
        if (t10.size() == 6) {
            b0 z10 = b0.z(t10.v(5));
            if (z10.D() != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            j10 = org.bouncycastle.asn1.m.t(z10, false).C();
        } else if (t10.size() != 5) {
            throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
        } else {
            j10 = -1;
        }
        this.f50580c = j10;
        if (wVar.size() == 3) {
            this.f50585h = oo.a.e(r.t(b0.z(wVar.v(2)), true).u());
        } else {
            this.f50585h = null;
        }
    }
}
