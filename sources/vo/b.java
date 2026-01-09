package vo;

import org.opencv.core.Mat;
/* compiled from: MatOfByte.java */
/* loaded from: classes5.dex */
public class b extends Mat {
    public b(byte... bArr) {
        A(bArr);
    }

    public void A(byte... bArr) {
        if (bArr != null && bArr.length != 0) {
            z(bArr.length / 1);
            o(0, 0, bArr);
        }
    }

    public void z(int i10) {
        if (i10 > 0) {
            super.e(i10, 1, a.j(0, 1));
        }
    }
}
