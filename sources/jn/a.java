package jn;

import java.math.BigInteger;
import oo.b;
import org.bouncycastle.asn1.f;
/* loaded from: classes5.dex */
public class a extends f {

    /* renamed from: e  reason: collision with root package name */
    public static final a f47300e = new a(BigInteger.ZERO);

    public a(BigInteger bigInteger) {
        super(bigInteger);
        v();
    }

    protected void v() {
        if (b.d(t()) == 0) {
            return;
        }
        throw new IllegalArgumentException("invalid enumeration value " + t());
    }
}
