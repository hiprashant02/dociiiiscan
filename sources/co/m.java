package co;
/* loaded from: classes5.dex */
final class m {

    /* renamed from: a  reason: collision with root package name */
    private final w f8237a;

    /* renamed from: b  reason: collision with root package name */
    private final int f8238b;

    /* renamed from: c  reason: collision with root package name */
    private final int f8239c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8240d;

    /* renamed from: e  reason: collision with root package name */
    private final int f8241e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8242f;

    /* renamed from: g  reason: collision with root package name */
    private final org.bouncycastle.asn1.q f8243g;

    /* JADX INFO: Access modifiers changed from: protected */
    public m(org.bouncycastle.asn1.q qVar) {
        if (qVar != null) {
            this.f8243g = qVar;
            org.bouncycastle.crypto.f a10 = f.a(qVar);
            int h10 = a0.h(a10);
            this.f8238b = h10;
            this.f8239c = 16;
            int ceil = (int) Math.ceil((h10 * 8) / a0.o(16));
            this.f8241e = ceil;
            int floor = ((int) Math.floor(a0.o((16 - 1) * ceil) / a0.o(16))) + 1;
            this.f8242f = floor;
            int i10 = ceil + floor;
            this.f8240d = i10;
            l c10 = l.c(a10.a(), h10, 16, i10);
            this.f8237a = c10;
            if (c10 != null) {
                return;
            }
            throw new IllegalArgumentException("cannot find OID for digest algorithm: " + a10.a());
        }
        throw new NullPointerException("treeDigest == null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int a() {
        return this.f8240d;
    }

    public org.bouncycastle.asn1.q b() {
        return this.f8243g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int c() {
        return this.f8238b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int d() {
        return this.f8239c;
    }
}
