package eo;
/* loaded from: classes5.dex */
class g {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static org.bouncycastle.crypto.f a(km.a aVar) {
        if (aVar.h().n(dm.a.f41530i)) {
            return xm.a.b();
        }
        if (aVar.h().n(bm.a.f7739f)) {
            return xm.a.c();
        }
        if (aVar.h().n(bm.a.f7733c)) {
            return xm.a.d();
        }
        if (aVar.h().n(bm.a.f7735d)) {
            return xm.a.e();
        }
        if (aVar.h().n(bm.a.f7737e)) {
            return xm.a.j();
        }
        throw new IllegalArgumentException("unrecognised OID in digest algorithm identifier: " + aVar.h());
    }
}
