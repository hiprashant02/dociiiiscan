package pn;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class o extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final int f50588a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50589b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f50590c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f50591d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f50592e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f50593f;

    /* renamed from: g  reason: collision with root package name */
    private final int f50594g;

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f50595h;

    public o(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f50588a = 0;
        this.f50589b = i10;
        this.f50590c = oo.a.e(bArr);
        this.f50591d = oo.a.e(bArr2);
        this.f50592e = oo.a.e(bArr3);
        this.f50593f = oo.a.e(bArr4);
        this.f50595h = oo.a.e(bArr5);
        this.f50594g = -1;
    }

    public static o j(Object obj) {
        if (obj instanceof o) {
            return (o) obj;
        }
        if (obj != null) {
            return new o(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.m mVar;
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        if (this.f50594g >= 0) {
            mVar = new org.bouncycastle.asn1.m(1L);
        } else {
            mVar = new org.bouncycastle.asn1.m(0L);
        }
        eVar.a(mVar);
        org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
        eVar2.a(new org.bouncycastle.asn1.m(this.f50589b));
        eVar2.a(new k1(this.f50590c));
        eVar2.a(new k1(this.f50591d));
        eVar2.a(new k1(this.f50592e));
        eVar2.a(new k1(this.f50593f));
        if (this.f50594g >= 0) {
            eVar2.a(new r1(false, 0, new org.bouncycastle.asn1.m(this.f50594g)));
        }
        eVar.a(new o1(eVar2));
        eVar.a(new r1(true, 0, new k1(this.f50595h)));
        return new o1(eVar);
    }

    public byte[] h() {
        return oo.a.e(this.f50595h);
    }

    public int i() {
        return this.f50589b;
    }

    public int k() {
        return this.f50594g;
    }

    public byte[] l() {
        return oo.a.e(this.f50592e);
    }

    public byte[] m() {
        return oo.a.e(this.f50593f);
    }

    public byte[] n() {
        return oo.a.e(this.f50591d);
    }

    public byte[] o() {
        return oo.a.e(this.f50590c);
    }

    public int p() {
        return this.f50588a;
    }

    public o(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i11) {
        this.f50588a = 1;
        this.f50589b = i10;
        this.f50590c = oo.a.e(bArr);
        this.f50591d = oo.a.e(bArr2);
        this.f50592e = oo.a.e(bArr3);
        this.f50593f = oo.a.e(bArr4);
        this.f50595h = oo.a.e(bArr5);
        this.f50594g = i11;
    }

    private o(w wVar) {
        int i10;
        org.bouncycastle.asn1.m s10 = org.bouncycastle.asn1.m.s(wVar.v(0));
        if (!s10.w(0) && !s10.w(1)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f50588a = s10.z();
        if (wVar.size() != 2 && wVar.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        w t10 = w.t(wVar.v(1));
        this.f50589b = org.bouncycastle.asn1.m.s(t10.v(0)).z();
        this.f50590c = oo.a.e(r.s(t10.v(1)).u());
        this.f50591d = oo.a.e(r.s(t10.v(2)).u());
        this.f50592e = oo.a.e(r.s(t10.v(3)).u());
        this.f50593f = oo.a.e(r.s(t10.v(4)).u());
        if (t10.size() == 6) {
            b0 z10 = b0.z(t10.v(5));
            if (z10.D() != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            i10 = org.bouncycastle.asn1.m.t(z10, false).z();
        } else if (t10.size() != 5) {
            throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
        } else {
            i10 = -1;
        }
        this.f50594g = i10;
        if (wVar.size() == 3) {
            this.f50595h = oo.a.e(r.t(b0.z(wVar.v(2)), true).u());
        } else {
            this.f50595h = null;
        }
    }
}
