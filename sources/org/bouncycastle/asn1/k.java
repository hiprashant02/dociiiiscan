package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public abstract class k extends t implements ol.f {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49777b = new a(k.class, 22);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f49778a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return k.r(k1Var.u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(byte[] bArr, boolean z10) {
        this.f49778a = z10 ? oo.a.e(bArr) : bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k r(byte[] bArr) {
        return new h1(bArr, false);
    }

    public static k s(Object obj) {
        if (obj != null && !(obj instanceof k)) {
            if (obj instanceof ol.c) {
                t d10 = ((ol.c) obj).d();
                if (d10 instanceof k) {
                    return (k) d10;
                }
            }
            if (obj instanceof byte[]) {
                try {
                    return (k) f49777b.b((byte[]) obj);
                } catch (Exception e10) {
                    throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        return (k) obj;
    }

    public static k t(b0 b0Var, boolean z10) {
        return (k) f49777b.e(b0Var, z10);
    }

    @Override // ol.f
    public final String e() {
        return oo.j.b(this.f49778a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean h(t tVar) {
        if (!(tVar instanceof k)) {
            return false;
        }
        return oo.a.a(this.f49778a, ((k) tVar).f49778a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public final int hashCode() {
        return oo.a.p(this.f49778a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final void i(s sVar, boolean z10) {
        sVar.o(z10, 22, this.f49778a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final int m(boolean z10) {
        return s.g(z10, this.f49778a.length);
    }

    public String toString() {
        return e();
    }
}
