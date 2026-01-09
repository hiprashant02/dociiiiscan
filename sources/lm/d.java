package lm;

import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.t;
/* loaded from: classes5.dex */
public class d extends ol.d {

    /* renamed from: b  reason: collision with root package name */
    private static f f48584b = new f();

    /* renamed from: a  reason: collision with root package name */
    protected gn.d f48585a;

    public d(gn.d dVar) {
        this.f48585a = dVar;
    }

    @Override // ol.d, ol.c
    public t d() {
        return new k1(f48584b.b(this.f48585a.k(), f48584b.a(this.f48585a)));
    }
}
