package wm;

import java.math.BigInteger;
/* loaded from: classes5.dex */
public class c implements org.bouncycastle.crypto.c {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f54424a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f54425b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f54426c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f54427d;

    /* renamed from: e  reason: collision with root package name */
    private int f54428e;

    /* renamed from: f  reason: collision with root package name */
    private int f54429f;

    /* renamed from: g  reason: collision with root package name */
    private d f54430g;

    public c(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, int i11, BigInteger bigInteger4, d dVar) {
        if (i11 != 0) {
            if (i11 <= bigInteger.bitLength()) {
                if (i11 < i10) {
                    throw new IllegalArgumentException("when l value specified, it may not be less than m value");
                }
            } else {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            }
        }
        if (i10 > bigInteger.bitLength() && !oo.h.c("org.bouncycastle.dh.allow_unsafe_p_value")) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        this.f54424a = bigInteger2;
        this.f54425b = bigInteger;
        this.f54426c = bigInteger3;
        this.f54428e = i10;
        this.f54429f = i11;
        this.f54427d = bigInteger4;
        this.f54430g = dVar;
    }

    public BigInteger a() {
        return this.f54424a;
    }

    public BigInteger b() {
        return this.f54425b;
    }

    public BigInteger c() {
        return this.f54426c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (c() != null) {
            if (!c().equals(cVar.c())) {
                return false;
            }
        } else if (cVar.c() != null) {
            return false;
        }
        if (!cVar.b().equals(this.f54425b) || !cVar.a().equals(this.f54424a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i10;
        int hashCode = b().hashCode() ^ a().hashCode();
        if (c() != null) {
            i10 = c().hashCode();
        } else {
            i10 = 0;
        }
        return hashCode ^ i10;
    }
}
