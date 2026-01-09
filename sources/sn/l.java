package sn;
/* loaded from: classes5.dex */
class l {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(e eVar, byte[] bArr, int i10, byte[] bArr2) {
        boolean z10;
        org.bouncycastle.crypto.f a10 = b.a(eVar.b());
        byte[] b10 = a.f().d(bArr).i(i10).h(-32640).g(0, 22).b();
        a10.e(b10, 0, b10.length);
        org.bouncycastle.crypto.f a11 = b.a(eVar.b());
        byte[] b11 = a.f().d(bArr).i(i10).g(0, a11.d() + 23).b();
        n nVar = new n(bArr, bArr2, b.a(eVar.b()));
        nVar.d(i10);
        nVar.c(0);
        int d10 = eVar.d();
        int c10 = eVar.c();
        int g10 = (1 << eVar.g()) - 1;
        for (int i11 = 0; i11 < d10; i11++) {
            if (i11 < d10 - 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            nVar.a(b11, z10, 23);
            oo.g.n((short) i11, b11, 20);
            for (int i12 = 0; i12 < g10; i12++) {
                b11[22] = (byte) i12;
                a11.e(b11, 0, b11.length);
                a11.b(b11, 23);
            }
            a10.e(b11, 23, c10);
        }
        byte[] bArr3 = new byte[a10.d()];
        a10.b(bArr3, 0);
        return bArr3;
    }
}
