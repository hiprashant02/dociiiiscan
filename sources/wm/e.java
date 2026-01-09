package wm;

import java.math.BigInteger;
/* loaded from: classes5.dex */
public class e implements org.bouncycastle.crypto.c {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f54433a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f54434b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f54435c;

    /* renamed from: d  reason: collision with root package name */
    private f f54436d;

    public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, f fVar) {
        this.f54433a = bigInteger3;
        this.f54435c = bigInteger;
        this.f54434b = bigInteger2;
        this.f54436d = fVar;
    }

    public BigInteger a() {
        return this.f54433a;
    }

    public BigInteger b() {
        return this.f54435c;
    }

    public BigInteger c() {
        return this.f54434b;
    }

    public f d() {
        return this.f54436d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!eVar.b().equals(this.f54435c) || !eVar.c().equals(this.f54434b) || !eVar.a().equals(this.f54433a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (b().hashCode() ^ c().hashCode()) ^ a().hashCode();
    }
}
