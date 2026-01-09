package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public abstract class n extends t {

    /* renamed from: a  reason: collision with root package name */
    static final g0 f49793a = new a(n.class, 5);

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return n.r(k1Var.u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static n r(byte[] bArr) {
        if (bArr.length == 0) {
            return i1.f49764b;
        }
        throw new IllegalStateException("malformed NULL encoding encountered");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (!(tVar instanceof n)) {
            return false;
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        return -1;
    }

    public String toString() {
        return "NULL";
    }
}
