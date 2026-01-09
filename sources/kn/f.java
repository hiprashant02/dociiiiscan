package kn;

import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.t;
/* loaded from: classes5.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final mm.d f48026a;

    /* renamed from: b  reason: collision with root package name */
    private final a f48027b;

    public f(byte[] bArr) {
        l lVar = new l(bArr);
        this.f48026a = new mm.d(lVar.t().getEncoded());
        t t10 = lVar.t();
        if (t10 != null) {
            this.f48027b = new a(t10.getEncoded());
        } else {
            this.f48027b = null;
        }
    }
}
