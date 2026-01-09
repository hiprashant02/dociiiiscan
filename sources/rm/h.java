package rm;
/* loaded from: classes5.dex */
public class h extends c {
    @Override // org.bouncycastle.crypto.f
    public String a() {
        return "SHA-384";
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
        r();
        return 48;
    }

    @Override // org.bouncycastle.crypto.f
    public int d() {
        return 48;
    }

    @Override // rm.c
    public void r() {
        super.r();
        this.f52040e = -3766243637369397544L;
        this.f52041f = 7105036623409894663L;
        this.f52042g = -7973340178411365097L;
        this.f52043h = 1526699215303891257L;
        this.f52044i = 7436329637833083697L;
        this.f52045j = -8163818279084223215L;
        this.f52046k = -2662702644619276377L;
        this.f52047l = 5167115440072839076L;
    }
}
