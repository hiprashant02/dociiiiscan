package mf;

import org.opencv.android.LoaderCallbackInterface;
/* compiled from: ARCFOUREncryption.java */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f48868a = new byte[256];

    /* renamed from: b  reason: collision with root package name */
    private int f48869b;

    /* renamed from: c  reason: collision with root package name */
    private int f48870c;

    public void a(byte[] bArr) {
        c(bArr, 0, bArr.length, bArr, 0);
    }

    public void b(byte[] bArr, int i10, int i11) {
        c(bArr, i10, i11, bArr, i10);
    }

    public void c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13 = i11 + i10;
        for (int i14 = i10; i14 < i13; i14++) {
            int i15 = (this.f48869b + 1) & LoaderCallbackInterface.INIT_FAILED;
            this.f48869b = i15;
            byte[] bArr3 = this.f48868a;
            byte b10 = bArr3[i15];
            int i16 = (this.f48870c + b10) & LoaderCallbackInterface.INIT_FAILED;
            this.f48870c = i16;
            bArr3[i15] = bArr3[i16];
            bArr3[i16] = b10;
            bArr2[(i14 - i10) + i12] = (byte) (bArr3[(bArr3[i15] + b10) & LoaderCallbackInterface.INIT_FAILED] ^ bArr[i14]);
        }
    }

    public void d(byte[] bArr, byte[] bArr2) {
        c(bArr, 0, bArr.length, bArr2, 0);
    }

    public void e(byte[] bArr) {
        f(bArr, 0, bArr.length);
    }

    public void f(byte[] bArr, int i10, int i11) {
        for (int i12 = 0; i12 < 256; i12++) {
            this.f48868a[i12] = (byte) i12;
        }
        this.f48869b = 0;
        this.f48870c = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < 256; i15++) {
            byte b10 = bArr[i13 + i10];
            byte[] bArr2 = this.f48868a;
            byte b11 = bArr2[i15];
            i14 = (b10 + b11 + i14) & LoaderCallbackInterface.INIT_FAILED;
            bArr2[i15] = bArr2[i14];
            bArr2[i14] = b11;
            i13 = (i13 + 1) % i11;
        }
    }
}
