package org.bouncycastle.asn1;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes5.dex */
public abstract class c extends t implements ol.f, ol.a {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49722b = new a(c.class, 3);

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f49723c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a  reason: collision with root package name */
    final byte[] f49724a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t c(w wVar) {
            return wVar.x();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return c.r(k1Var.u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(byte[] bArr, int i10) {
        if (bArr == null) {
            throw new NullPointerException("'data' cannot be null");
        }
        if (bArr.length == 0 && i10 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i10 > 7 || i10 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f49724a = oo.a.x(bArr, (byte) i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c r(byte[] bArr) {
        int length = bArr.length;
        if (length >= 1) {
            int i10 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i10 > 0) {
                if (i10 <= 7 && length >= 2) {
                    byte b10 = bArr[length - 1];
                    if (b10 != ((byte) ((LoaderCallbackInterface.INIT_FAILED << i10) & b10))) {
                        return new x1(bArr, false);
                    }
                } else {
                    throw new IllegalArgumentException("invalid pad bits detected");
                }
            }
            return new b1(bArr, false);
        }
        throw new IllegalArgumentException("truncated BIT STRING detected");
    }

    public static c t(Object obj) {
        if (obj != null && !(obj instanceof c)) {
            if (obj instanceof ol.c) {
                t d10 = ((ol.c) obj).d();
                if (d10 instanceof c) {
                    return (c) d10;
                }
            } else if (obj instanceof byte[]) {
                try {
                    return (c) f49722b.b((byte[]) obj);
                } catch (IOException e10) {
                    throw new IllegalArgumentException("failed to construct BIT STRING from byte[]: " + e10.getMessage());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        return (c) obj;
    }

    public static c u(b0 b0Var, boolean z10) {
        return (c) f49722b.e(b0Var, z10);
    }

    @Override // ol.a
    public int b() {
        return this.f49724a[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // ol.h
    public t c() {
        return d();
    }

    @Override // ol.f
    public String e() {
        try {
            byte[] encoded = getEncoded();
            StringBuffer stringBuffer = new StringBuffer((encoded.length * 2) + 1);
            stringBuffer.append('#');
            for (int i10 = 0; i10 != encoded.length; i10++) {
                byte b10 = encoded[i10];
                char[] cArr = f49723c;
                stringBuffer.append(cArr[(b10 >>> 4) & 15]);
                stringBuffer.append(cArr[b10 & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e10) {
            throw new ASN1ParsingException("Internal error encoding BitString: " + e10.getMessage(), e10);
        }
    }

    @Override // ol.a
    public InputStream f() {
        byte[] bArr = this.f49724a;
        return new ByteArrayInputStream(bArr, 1, bArr.length - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (!(tVar instanceof c)) {
            return false;
        }
        byte[] bArr = this.f49724a;
        byte[] bArr2 = ((c) tVar).f49724a;
        int length = bArr.length;
        if (bArr2.length != length) {
            return false;
        }
        if (length == 1) {
            return true;
        }
        int i10 = length - 1;
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        int i12 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte b10 = bArr[i10];
        int i13 = LoaderCallbackInterface.INIT_FAILED << i12;
        if (((byte) (b10 & i13)) != ((byte) (bArr2[i10] & i13))) {
            return false;
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        byte[] bArr = this.f49724a;
        if (bArr.length < 2) {
            return 1;
        }
        int i10 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int length = bArr.length - 1;
        byte b10 = bArr[length];
        return (oo.a.q(bArr, 0, length) * 257) ^ ((byte) ((LoaderCallbackInterface.INIT_FAILED << i10) & b10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t p() {
        return new b1(this.f49724a, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t q() {
        return new x1(this.f49724a, false);
    }

    public byte[] s() {
        byte[] bArr = this.f49724a;
        if (bArr.length == 1) {
            return r.f49815c;
        }
        int i10 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte[] m10 = oo.a.m(bArr, 1, bArr.length);
        int length = m10.length - 1;
        m10[length] = (byte) (((byte) (LoaderCallbackInterface.INIT_FAILED << i10)) & m10[length]);
        return m10;
    }

    public String toString() {
        return e();
    }

    public byte[] v() {
        byte[] bArr = this.f49724a;
        if (bArr[0] == 0) {
            return oo.a.m(bArr, 1, bArr.length);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(byte[] bArr, boolean z10) {
        if (z10) {
            if (bArr == null) {
                throw new NullPointerException("'contents' cannot be null");
            }
            if (bArr.length < 1) {
                throw new IllegalArgumentException("'contents' cannot be empty");
            }
            int i10 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i10 > 0) {
                if (bArr.length < 2) {
                    throw new IllegalArgumentException("zero length data with non-zero pad bits");
                }
                if (i10 > 7) {
                    throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
                }
            }
        }
        this.f49724a = bArr;
    }
}
