package ao;
/* loaded from: classes5.dex */
public class g extends d {

    /* renamed from: c  reason: collision with root package name */
    private final a f7420c;

    public g(e eVar, byte[] bArr) {
        super(false, eVar);
        int b10 = eVar.b();
        int i10 = b10 * 2;
        if (bArr.length == i10) {
            this.f7420c = new a(oo.a.m(bArr, 0, b10), oo.a.m(bArr, b10, i10));
            return;
        }
        throw new IllegalArgumentException("public key encoding does not match parameters");
    }

    public byte[] getEncoded() {
        byte[] e10 = oo.g.e(e.a(a()).intValue());
        a aVar = this.f7420c;
        return oo.a.j(e10, aVar.f7342a, aVar.f7343b);
    }
}
