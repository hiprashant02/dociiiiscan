package lm;

import gn.c;
import java.math.BigInteger;
import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class a extends ol.d implements g {

    /* renamed from: a  reason: collision with root package name */
    private gn.c f48572a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f48573b;

    /* renamed from: c  reason: collision with root package name */
    private q f48574c;

    public a(gn.c cVar, byte[] bArr) {
        this.f48574c = null;
        this.f48572a = cVar;
        this.f48573b = oo.a.e(bArr);
        j();
    }

    private void j() {
        q qVar;
        if (gn.a.c(this.f48572a)) {
            qVar = g.Y0;
        } else if (gn.a.a(this.f48572a)) {
            qVar = g.Z0;
        } else {
            throw new IllegalArgumentException("This type of ECCurve is not implemented");
        }
        this.f48574c = qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0061  */
    @Override // ol.d, ol.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.bouncycastle.asn1.t d() {
        /*
            r3 = this;
            org.bouncycastle.asn1.e r0 = new org.bouncycastle.asn1.e
            r1 = 3
            r0.<init>(r1)
            org.bouncycastle.asn1.q r1 = r3.f48574c
            org.bouncycastle.asn1.q r2 = lm.g.Y0
            boolean r1 = r1.n(r2)
            if (r1 == 0) goto L35
            lm.d r1 = new lm.d
            gn.c r2 = r3.f48572a
            gn.d r2 = r2.g()
            r1.<init>(r2)
            org.bouncycastle.asn1.t r1 = r1.d()
            r0.a(r1)
            lm.d r1 = new lm.d
            gn.c r2 = r3.f48572a
            gn.d r2 = r2.h()
            r1.<init>(r2)
        L2d:
            org.bouncycastle.asn1.t r1 = r1.d()
            r0.a(r1)
            goto L5d
        L35:
            org.bouncycastle.asn1.q r1 = r3.f48574c
            org.bouncycastle.asn1.q r2 = lm.g.Z0
            boolean r1 = r1.n(r2)
            if (r1 == 0) goto L5d
            lm.d r1 = new lm.d
            gn.c r2 = r3.f48572a
            gn.d r2 = r2.g()
            r1.<init>(r2)
            org.bouncycastle.asn1.t r1 = r1.d()
            r0.a(r1)
            lm.d r1 = new lm.d
            gn.c r2 = r3.f48572a
            gn.d r2 = r2.h()
            r1.<init>(r2)
            goto L2d
        L5d:
            byte[] r1 = r3.f48573b
            if (r1 == 0) goto L6b
            org.bouncycastle.asn1.b1 r1 = new org.bouncycastle.asn1.b1
            byte[] r2 = r3.f48573b
            r1.<init>(r2)
            r0.a(r1)
        L6b:
            org.bouncycastle.asn1.o1 r1 = new org.bouncycastle.asn1.o1
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: lm.a.d():org.bouncycastle.asn1.t");
    }

    public gn.c h() {
        return this.f48572a;
    }

    public byte[] i() {
        return oo.a.e(this.f48573b);
    }

    public a(e eVar, BigInteger bigInteger, BigInteger bigInteger2, w wVar) {
        int z10;
        int i10;
        int i11;
        gn.c c0556c;
        this.f48574c = null;
        q h10 = eVar.h();
        this.f48574c = h10;
        if (h10.n(g.Y0)) {
            c0556c = new c.d(((m) eVar.j()).v(), new BigInteger(1, r.s(wVar.v(0)).u()), new BigInteger(1, r.s(wVar.v(1)).u()), bigInteger, bigInteger2);
        } else if (!this.f48574c.n(g.Z0)) {
            throw new IllegalArgumentException("This type of ECCurve is not implemented");
        } else {
            w t10 = w.t(eVar.j());
            int z11 = ((m) t10.v(0)).z();
            q qVar = (q) t10.v(1);
            if (qVar.n(g.f48590b1)) {
                i10 = m.s(t10.v(2)).z();
                i11 = 0;
                z10 = 0;
            } else if (!qVar.n(g.f48592c1)) {
                throw new IllegalArgumentException("This type of EC basis is not implemented");
            } else {
                w t11 = w.t(t10.v(2));
                int z12 = m.s(t11.v(0)).z();
                int z13 = m.s(t11.v(1)).z();
                z10 = m.s(t11.v(2)).z();
                i10 = z12;
                i11 = z13;
            }
            c0556c = new c.C0556c(z11, i10, i11, z10, new BigInteger(1, r.s(wVar.v(0)).u()), new BigInteger(1, r.s(wVar.v(1)).u()), bigInteger, bigInteger2);
        }
        this.f48572a = c0556c;
        if (wVar.size() == 3) {
            this.f48573b = ((b1) wVar.v(2)).s();
        }
    }
}
