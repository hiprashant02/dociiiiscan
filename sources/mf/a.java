package mf;

import wm.g;
import wm.h;
/* compiled from: AESCipher.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final vm.c f48867a;

    public a(boolean z10, byte[] bArr, byte[] bArr2) {
        vm.c cVar = new vm.c(new tm.a(new sm.a()));
        this.f48867a = cVar;
        cVar.f(z10, new h(new g(bArr), bArr2));
    }

    public byte[] a() {
        int d10 = this.f48867a.d(0);
        byte[] bArr = new byte[d10];
        try {
            int c10 = this.f48867a.c(bArr, 0);
            if (c10 != d10) {
                byte[] bArr2 = new byte[c10];
                System.arraycopy(bArr, 0, bArr2, 0, c10);
                return bArr2;
            }
        } catch (Exception unused) {
        }
        return bArr;
    }

    public byte[] b(byte[] bArr, int i10, int i11) {
        byte[] bArr2;
        int e10 = this.f48867a.e(i11);
        if (e10 > 0) {
            bArr2 = new byte[e10];
        } else {
            bArr2 = null;
        }
        this.f48867a.g(bArr, i10, i11, bArr2, 0);
        return bArr2;
    }
}
