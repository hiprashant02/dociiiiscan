package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public abstract class e0 extends t implements ol.f {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49739b = new a(e0.class, 12);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f49740a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return e0.r(k1Var.u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e0(byte[] bArr, boolean z10) {
        this.f49740a = z10 ? oo.a.e(bArr) : bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e0 r(byte[] bArr) {
        return new s1(bArr, false);
    }

    public static e0 s(Object obj) {
        if (obj != null && !(obj instanceof e0)) {
            if (obj instanceof ol.c) {
                t d10 = ((ol.c) obj).d();
                if (d10 instanceof e0) {
                    return (e0) d10;
                }
            }
            if (obj instanceof byte[]) {
                try {
                    return (e0) f49739b.b((byte[]) obj);
                } catch (Exception e10) {
                    throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        return (e0) obj;
    }

    @Override // ol.f
    public final String e() {
        return oo.j.c(this.f49740a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean h(t tVar) {
        if (!(tVar instanceof e0)) {
            return false;
        }
        return oo.a.a(this.f49740a, ((e0) tVar).f49740a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public final int hashCode() {
        return oo.a.p(this.f49740a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final void i(s sVar, boolean z10) {
        sVar.o(z10, 12, this.f49740a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final int m(boolean z10) {
        return s.g(z10, this.f49740a.length);
    }

    public String toString() {
        return e();
    }
}
