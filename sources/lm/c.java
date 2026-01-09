package lm;

import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
/* loaded from: classes5.dex */
public class c extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final r f48582a;

    /* renamed from: b  reason: collision with root package name */
    private gn.c f48583b;

    public c(gn.c cVar, r rVar) {
        this(cVar, rVar.u());
    }

    @Override // ol.d, ol.c
    public t d() {
        return this.f48582a;
    }

    public c(gn.c cVar, byte[] bArr) {
        this.f48583b = cVar;
        this.f48582a = new k1(oo.a.e(bArr));
    }
}
