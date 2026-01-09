package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class d0 extends t {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49731b = new a(d0.class, 23);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f49732a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return d0.r(k1Var.u());
        }
    }

    d0(byte[] bArr) {
        if (bArr.length >= 2) {
            this.f49732a = bArr;
            if (u(0) && u(1)) {
                return;
            }
            throw new IllegalArgumentException("illegal characters in UTCTime string");
        }
        throw new IllegalArgumentException("UTCTime string too short");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d0 r(byte[] bArr) {
        return new d0(bArr);
    }

    private boolean u(int i10) {
        byte b10;
        byte[] bArr = this.f49732a;
        if (bArr.length > i10 && (b10 = bArr[i10]) >= 48 && b10 <= 57) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (!(tVar instanceof d0)) {
            return false;
        }
        return oo.a.a(this.f49732a, ((d0) tVar).f49732a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        return oo.a.p(this.f49732a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.o(z10, 23, this.f49732a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, this.f49732a.length);
    }

    public String s() {
        StringBuilder sb2;
        String str;
        String t10 = t();
        if (t10.charAt(0) < '5') {
            sb2 = new StringBuilder();
            str = "20";
        } else {
            sb2 = new StringBuilder();
            str = "19";
        }
        sb2.append(str);
        sb2.append(t10);
        return sb2.toString();
    }

    public String t() {
        StringBuilder sb2;
        String substring;
        String b10 = oo.j.b(this.f49732a);
        if (b10.indexOf(45) < 0 && b10.indexOf(43) < 0) {
            if (b10.length() == 11) {
                sb2 = new StringBuilder();
                sb2.append(b10.substring(0, 10));
                substring = "00GMT+00:00";
            } else {
                sb2 = new StringBuilder();
                sb2.append(b10.substring(0, 12));
                substring = "GMT+00:00";
            }
        } else {
            int indexOf = b10.indexOf(45);
            if (indexOf < 0) {
                indexOf = b10.indexOf(43);
            }
            if (indexOf == b10.length() - 3) {
                b10 = b10 + "00";
            }
            if (indexOf == 10) {
                sb2 = new StringBuilder();
                sb2.append(b10.substring(0, 10));
                sb2.append("00GMT");
                sb2.append(b10.substring(10, 13));
                sb2.append(":");
                substring = b10.substring(13, 15);
            } else {
                sb2 = new StringBuilder();
                sb2.append(b10.substring(0, 12));
                sb2.append("GMT");
                sb2.append(b10.substring(12, 15));
                sb2.append(":");
                substring = b10.substring(15, 17);
            }
        }
        sb2.append(substring);
        return sb2.toString();
    }

    public String toString() {
        return oo.j.b(this.f49732a);
    }
}
