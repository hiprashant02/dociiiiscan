package rm;
/* loaded from: classes5.dex */
public class j extends c {
    @Override // org.bouncycastle.crypto.f
    public String a() {
        return "SHA-512";
    }

    @Override // org.bouncycastle.crypto.f
    public int b(byte[] bArr, int i10) {
        n();
        oo.g.j(this.f52040e, bArr, i10);
        oo.g.j(this.f52041f, bArr, i10 + 8);
        oo.g.j(this.f52042g, bArr, i10 + 16);
        oo.g.j(this.f52043h, bArr, i10 + 24);
        oo.g.j(this.f52044i, bArr, i10 + 32);
        oo.g.j(this.f52045j, bArr, i10 + 40);
        oo.g.j(this.f52046k, bArr, i10 + 48);
        oo.g.j(this.f52047l, bArr, i10 + 56);
        r();
        return 64;
    }

    @Override // org.bouncycastle.crypto.f
    public int d() {
        return 64;
    }

    @Override // rm.c
    public void r() {
        super.r();
        this.f52040e = 7640891576956012808L;
        this.f52041f = -4942790177534073029L;
        this.f52042g = 4354685564936845355L;
        this.f52043h = -6534734903238641935L;
        this.f52044i = 5840696475078001361L;
        this.f52045j = -7276294671716946913L;
        this.f52046k = 2270897969802886507L;
        this.f52047l = 6620516959819538809L;
    }
}
