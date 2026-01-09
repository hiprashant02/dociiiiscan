package org.bouncycastle.asn1;

import java.io.IOException;
/* loaded from: classes5.dex */
public abstract class b0 extends t implements ol.h {

    /* renamed from: a  reason: collision with root package name */
    final int f49718a;

    /* renamed from: b  reason: collision with root package name */
    final int f49719b;

    /* renamed from: c  reason: collision with root package name */
    final int f49720c;

    /* renamed from: d  reason: collision with root package name */
    final ol.c f49721d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(int i10, int i11, int i12, ol.c cVar) {
        if (cVar == null) {
            throw new NullPointerException("'obj' cannot be null");
        }
        if (i11 == 0 || (i11 & 192) != i11) {
            throw new IllegalArgumentException("invalid tag class: " + i11);
        }
        this.f49718a = cVar instanceof ol.b ? 1 : i10;
        this.f49719b = i11;
        this.f49720c = i12;
        this.f49721d = cVar;
    }

    public static b0 A(b0 b0Var, boolean z10) {
        if (128 == b0Var.C()) {
            if (z10) {
                return b0Var.y();
            }
            throw new IllegalArgumentException("this method not valid for implicitly tagged tagged objects");
        }
        throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
    }

    private static b0 r(t tVar) {
        if (tVar instanceof b0) {
            return (b0) tVar;
        }
        throw new IllegalStateException("unexpected object: " + tVar.getClass().getName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t s(int i10, int i11, e eVar) {
        g2 g2Var;
        boolean z10 = true;
        if (eVar.f() != 1) {
            z10 = false;
        }
        if (z10) {
            g2Var = new g2(3, i10, i11, eVar.d(0));
        } else {
            g2Var = new g2(4, i10, i11, a2.a(eVar));
        }
        if (i10 != 64) {
            return g2Var;
        }
        return new w1(g2Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t t(int i10, int i11, e eVar) {
        v0 v0Var;
        boolean z10 = true;
        if (eVar.f() != 1) {
            z10 = false;
        }
        if (z10) {
            v0Var = new v0(3, i10, i11, eVar.d(0));
        } else {
            v0Var = new v0(4, i10, i11, o0.a(eVar));
        }
        if (i10 != 64) {
            return v0Var;
        }
        return new k0(v0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t u(int i10, int i11, byte[] bArr) {
        g2 g2Var = new g2(4, i10, i11, new k1(bArr));
        if (i10 != 64) {
            return g2Var;
        }
        return new w1(g2Var);
    }

    public static b0 z(Object obj) {
        if (obj != null && !(obj instanceof b0)) {
            if (obj instanceof ol.c) {
                t d10 = ((ol.c) obj).d();
                if (d10 instanceof b0) {
                    return (b0) d10;
                }
            } else if (obj instanceof byte[]) {
                try {
                    return r(t.o((byte[]) obj));
                } catch (IOException e10) {
                    throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + e10.getMessage());
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
        return (b0) obj;
    }

    public t B() {
        if (128 == C()) {
            return this.f49721d.d();
        }
        throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
    }

    public int C() {
        return this.f49719b;
    }

    public int D() {
        return this.f49720c;
    }

    public boolean E(int i10) {
        if (this.f49719b == 128 && this.f49720c == i10) {
            return true;
        }
        return false;
    }

    public boolean F() {
        int i10 = this.f49718a;
        if (i10 == 1 || i10 == 3) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean G() {
        int i10 = this.f49718a;
        if (i10 != 3 && i10 != 4) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract w H(t tVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean h(t tVar) {
        if (!(tVar instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) tVar;
        if (this.f49720c != b0Var.f49720c || this.f49719b != b0Var.f49719b) {
            return false;
        }
        if (this.f49718a != b0Var.f49718a && F() != b0Var.F()) {
            return false;
        }
        t d10 = this.f49721d.d();
        t d11 = b0Var.f49721d.d();
        if (d10 == d11) {
            return true;
        }
        if (!F()) {
            try {
                return oo.a.a(getEncoded(), b0Var.getEncoded());
            } catch (IOException unused) {
                return false;
            }
        }
        return d10.h(d11);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        int i10;
        int i11 = (this.f49719b * 7919) ^ this.f49720c;
        if (F()) {
            i10 = 15;
        } else {
            i10 = 240;
        }
        return (i11 ^ i10) ^ this.f49721d.d().hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t p() {
        return new r1(this.f49718a, this.f49719b, this.f49720c, this.f49721d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t q() {
        return new g2(this.f49718a, this.f49719b, this.f49720c, this.f49721d);
    }

    public String toString() {
        return ol.g.a(this.f49719b, this.f49720c) + this.f49721d;
    }

    public t v(boolean z10, int i10) {
        g0 a10 = h0.a(i10);
        if (a10 != null) {
            return w(z10, a10);
        }
        throw new IllegalArgumentException("unsupported UNIVERSAL tag number: " + i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t w(boolean z10, g0 g0Var) {
        if (z10) {
            if (F()) {
                return g0Var.a(this.f49721d.d());
            }
            throw new IllegalStateException("object explicit - implicit expected.");
        } else if (1 != this.f49718a) {
            t d10 = this.f49721d.d();
            int i10 = this.f49718a;
            if (i10 != 3) {
                if (i10 != 4) {
                    return g0Var.a(d10);
                }
                if (d10 instanceof w) {
                    return g0Var.c((w) d10);
                }
                return g0Var.d((k1) d10);
            }
            return g0Var.c(H(d10));
        } else {
            throw new IllegalStateException("object explicit - implicit expected.");
        }
    }

    public ol.d x() {
        if (F()) {
            ol.c cVar = this.f49721d;
            if (cVar instanceof ol.d) {
                return (ol.d) cVar;
            }
            return cVar.d();
        }
        throw new IllegalStateException("object implicit - explicit expected.");
    }

    public b0 y() {
        if (F()) {
            return r(this.f49721d.d());
        }
        throw new IllegalStateException("object implicit - explicit expected.");
    }

    protected b0(boolean z10, int i10, int i11, ol.c cVar) {
        this(z10 ? 1 : 2, i10, i11, cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b0(boolean z10, int i10, ol.c cVar) {
        this(z10, 128, i10, cVar);
    }

    @Override // ol.h
    public final t c() {
        return this;
    }
}
