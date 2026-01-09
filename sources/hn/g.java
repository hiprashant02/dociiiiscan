package hn;

import java.math.BigInteger;
/* loaded from: classes5.dex */
class g implements a {

    /* renamed from: a  reason: collision with root package name */
    protected final BigInteger f44677a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(BigInteger bigInteger) {
        this.f44677a = bigInteger;
    }

    @Override // hn.a
    public int a() {
        return 1;
    }

    @Override // hn.a
    public BigInteger b() {
        return this.f44677a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        return this.f44677a.equals(((g) obj).f44677a);
    }

    public int hashCode() {
        return this.f44677a.hashCode();
    }
}
