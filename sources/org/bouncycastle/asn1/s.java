package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;
/* loaded from: classes5.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    private OutputStream f49817a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(OutputStream outputStream) {
        this.f49817a = outputStream;
    }

    public static s a(OutputStream outputStream) {
        return new s(outputStream);
    }

    public static s b(OutputStream outputStream, String str) {
        if (str.equals("DER")) {
            return new m1(outputStream);
        }
        if (str.equals("DL")) {
            return new b2(outputStream);
        }
        return new s(outputStream);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int f(int i10) {
        if (i10 < 128) {
            return 1;
        }
        int i11 = 2;
        while (true) {
            i10 >>>= 8;
            if (i10 != 0) {
                i11++;
            } else {
                return i11;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int g(boolean z10, int i10) {
        return (z10 ? 1 : 0) + f(i10) + i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int h(int i10) {
        if (i10 < 31) {
            return 1;
        }
        int i11 = 2;
        while (true) {
            i10 >>>= 7;
            if (i10 != 0) {
                i11++;
            } else {
                return i11;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m1 d() {
        return new m1(this.f49817a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b2 e() {
        return new b2(this.f49817a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i(int i10) {
        this.f49817a.write(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void j(byte[] bArr, int i10, int i11) {
        this.f49817a.write(bArr, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void k(int i10) {
        if (i10 < 128) {
            i(i10);
            return;
        }
        int i11 = 5;
        byte[] bArr = new byte[5];
        do {
            i11--;
            bArr[i11] = (byte) i10;
            i10 >>>= 8;
        } while (i10 != 0);
        int i12 = 5 - i11;
        int i13 = i11 - 1;
        bArr[i13] = (byte) (i12 | 128);
        j(bArr, i13, i12 + 1);
    }

    void l(ol.c[] cVarArr) {
        for (ol.c cVar : cVarArr) {
            cVar.d().i(this, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void m(boolean z10, int i10, byte b10) {
        s(z10, i10);
        k(1);
        i(b10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void n(boolean z10, int i10, byte b10, byte[] bArr, int i11, int i12) {
        s(z10, i10);
        k(i12 + 1);
        i(b10);
        j(bArr, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void o(boolean z10, int i10, byte[] bArr) {
        s(z10, i10);
        k(bArr.length);
        j(bArr, 0, bArr.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void p(boolean z10, int i10, byte[] bArr, int i11, int i12) {
        s(z10, i10);
        k(i12);
        j(bArr, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void q(boolean z10, int i10, byte[] bArr, int i11, int i12, byte b10) {
        s(z10, i10);
        k(i12 + 1);
        j(bArr, i11, i12);
        i(b10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void r(boolean z10, int i10, ol.c[] cVarArr) {
        s(z10, i10);
        i(128);
        l(cVarArr);
        i(0);
        i(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void s(boolean z10, int i10) {
        if (z10) {
            i(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void t(boolean z10, int i10, int i11) {
        if (z10) {
            if (i11 < 31) {
                i(i10 | i11);
                return;
            }
            byte[] bArr = new byte[6];
            int i12 = 5;
            bArr[5] = (byte) (i11 & 127);
            while (i11 > 127) {
                i11 >>>= 7;
                i12--;
                bArr[i12] = (byte) ((i11 & 127) | 128);
            }
            int i13 = i12 - 1;
            bArr[i13] = (byte) (31 | i10);
            j(bArr, i13, 6 - i13);
        }
    }

    public final void u(t tVar) {
        if (tVar != null) {
            v(tVar, true);
            c();
            return;
        }
        throw new IOException("null object detected");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(t tVar, boolean z10) {
        tVar.i(this, z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(t[] tVarArr) {
        for (t tVar : tVarArr) {
            tVar.i(this, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
    }
}
