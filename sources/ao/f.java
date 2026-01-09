package ao;
/* loaded from: classes5.dex */
public class f extends d {

    /* renamed from: c  reason: collision with root package name */
    final b f7418c;

    /* renamed from: d  reason: collision with root package name */
    final a f7419d;

    public f(e eVar, byte[] bArr) {
        super(true, eVar);
        int b10 = eVar.b();
        int i10 = b10 * 4;
        if (bArr.length == i10) {
            int i11 = b10 * 2;
            this.f7418c = new b(oo.a.m(bArr, 0, b10), oo.a.m(bArr, b10, i11));
            int i12 = b10 * 3;
            this.f7419d = new a(oo.a.m(bArr, i11, i12), oo.a.m(bArr, i12, i10));
            return;
        }
        throw new IllegalArgumentException("private key encoding does not match parameters");
    }

    public byte[] b() {
        byte[] e10 = oo.g.e(e.a(a()).intValue());
        a aVar = this.f7419d;
        return oo.a.j(e10, aVar.f7342a, aVar.f7343b);
    }

    public byte[] getEncoded() {
        byte[] e10 = oo.g.e(e.a(a()).intValue());
        b bVar = this.f7418c;
        byte[] bArr = bVar.f7344a;
        byte[] bArr2 = bVar.f7345b;
        a aVar = this.f7419d;
        return oo.a.i(e10, oo.a.k(bArr, bArr2, aVar.f7342a, aVar.f7343b));
    }
}
