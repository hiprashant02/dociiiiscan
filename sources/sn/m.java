package sn;
/* loaded from: classes5.dex */
class m {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(byte[] bArr, org.bouncycastle.crypto.f fVar) {
        fVar.e(bArr, 0, bArr.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(short s10, org.bouncycastle.crypto.f fVar) {
        fVar.c((byte) (s10 >>> 8));
        fVar.c((byte) s10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(int i10, org.bouncycastle.crypto.f fVar) {
        fVar.c((byte) (i10 >>> 24));
        fVar.c((byte) (i10 >>> 16));
        fVar.c((byte) (i10 >>> 8));
        fVar.c((byte) i10);
    }
}
