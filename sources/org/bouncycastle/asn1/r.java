package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes5.dex */
public abstract class r extends t implements ol.e {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49814b = new a(r.class, 4);

    /* renamed from: c  reason: collision with root package name */
    static final byte[] f49815c = new byte[0];

    /* renamed from: a  reason: collision with root package name */
    byte[] f49816a;

    public r(byte[] bArr) {
        if (bArr != null) {
            this.f49816a = bArr;
            return;
        }
        throw new NullPointerException("'string' cannot be null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static r r(byte[] bArr) {
        return new k1(bArr);
    }

    public static r s(Object obj) {
        if (obj != null && !(obj instanceof r)) {
            if (obj instanceof ol.c) {
                t d10 = ((ol.c) obj).d();
                if (d10 instanceof r) {
                    return (r) d10;
                }
            } else if (obj instanceof byte[]) {
                try {
                    return (r) f49814b.b((byte[]) obj);
                } catch (IOException e10) {
                    throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e10.getMessage());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        return (r) obj;
    }

    public static r t(b0 b0Var, boolean z10) {
        return (r) f49814b.e(b0Var, z10);
    }

    @Override // ol.e
    public InputStream a() {
        return new ByteArrayInputStream(this.f49816a);
    }

    @Override // ol.h
    public t c() {
        return d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (!(tVar instanceof r)) {
            return false;
        }
        return oo.a.a(this.f49816a, ((r) tVar).f49816a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        return oo.a.p(u());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t p() {
        return new k1(this.f49816a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t q() {
        return new k1(this.f49816a);
    }

    public String toString() {
        return "#" + oo.j.b(org.bouncycastle.util.encoders.b.d(this.f49816a));
    }

    public byte[] u() {
        return this.f49816a;
    }

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.g0
        t c(w wVar) {
            return wVar.z();
        }

        @Override // org.bouncycastle.asn1.g0
        t d(k1 k1Var) {
            return k1Var;
        }
    }
}
