package ge;
/* compiled from: SimpleToken.java */
/* loaded from: classes2.dex */
final class e extends g {

    /* renamed from: c  reason: collision with root package name */
    private final short f43772c;

    /* renamed from: d  reason: collision with root package name */
    private final short f43773d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(g gVar, int i10, int i11) {
        super(gVar);
        this.f43772c = (short) i10;
        this.f43773d = (short) i11;
    }

    @Override // ge.g
    void c(he.a aVar, byte[] bArr) {
        aVar.c(this.f43772c, this.f43773d);
    }

    public String toString() {
        short s10 = this.f43772c;
        short s11 = this.f43773d;
        int i10 = (s10 & ((1 << s11) - 1)) | (1 << s11);
        return "<" + Integer.toBinaryString(i10 | (1 << this.f43773d)).substring(1) + '>';
    }
}
