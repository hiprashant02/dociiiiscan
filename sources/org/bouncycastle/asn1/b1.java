package org.bouncycastle.asn1;

import com.inmobi.commons.core.configs.AdConfig;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes5.dex */
public class b1 extends c {
    public b1(ol.c cVar) {
        super(cVar.d().g("DER"), 0);
    }

    public static b1 w(c cVar) {
        return (b1) cVar.p();
    }

    static b1 x(r rVar) {
        return new b1(rVar.u(), true);
    }

    public static b1 y(Object obj) {
        if (obj != null && !(obj instanceof b1)) {
            if (obj instanceof c) {
                return w((c) obj);
            }
            if (obj instanceof byte[]) {
                try {
                    return w((c) t.o((byte[]) obj));
                } catch (Exception e10) {
                    throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        return (b1) obj;
    }

    public static b1 z(b0 b0Var, boolean z10) {
        t B = b0Var.B();
        if (!z10 && !(B instanceof b1)) {
            return x(r.s(B));
        }
        return y(B);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        byte[] bArr = this.f49724a;
        int i10 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int length = bArr.length - 1;
        byte b10 = bArr[length];
        byte b11 = (byte) ((LoaderCallbackInterface.INIT_FAILED << i10) & b10);
        if (b10 == b11) {
            sVar.o(z10, 3, bArr);
        } else {
            sVar.q(z10, 3, bArr, 0, length, b11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, this.f49724a.length);
    }

    public b1(byte[] bArr) {
        this(bArr, 0);
    }

    public b1(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b1(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    @Override // org.bouncycastle.asn1.c, org.bouncycastle.asn1.t
    t p() {
        return this;
    }

    @Override // org.bouncycastle.asn1.c, org.bouncycastle.asn1.t
    t q() {
        return this;
    }
}
