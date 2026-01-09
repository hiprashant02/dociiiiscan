package org.bouncycastle.asn1;

import java.io.IOException;
/* loaded from: classes5.dex */
public class d extends t {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49727b = new a(d.class, 1);

    /* renamed from: c  reason: collision with root package name */
    public static final d f49728c = new d((byte) 0);

    /* renamed from: d  reason: collision with root package name */
    public static final d f49729d = new d((byte) -1);

    /* renamed from: a  reason: collision with root package name */
    private final byte f49730a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return d.r(k1Var.u());
        }
    }

    private d(byte b10) {
        this.f49730a = b10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d r(byte[] bArr) {
        if (bArr.length == 1) {
            byte b10 = bArr[0];
            if (b10 != -1) {
                if (b10 != 0) {
                    return new d(b10);
                }
                return f49728c;
            }
            return f49729d;
        }
        throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
    }

    public static d s(Object obj) {
        if (obj != null && !(obj instanceof d)) {
            if (obj instanceof byte[]) {
                try {
                    return (d) f49727b.b((byte[]) obj);
                } catch (IOException e10) {
                    throw new IllegalArgumentException("failed to construct boolean from byte[]: " + e10.getMessage());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        return (d) obj;
    }

    public static d t(b0 b0Var, boolean z10) {
        return (d) f49727b.e(b0Var, z10);
    }

    public static d u(boolean z10) {
        if (z10) {
            return f49729d;
        }
        return f49728c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (!(tVar instanceof d) || v() != ((d) tVar).v()) {
            return false;
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        return v() ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.m(z10, 1, this.f49730a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t p() {
        if (v()) {
            return f49729d;
        }
        return f49728c;
    }

    public String toString() {
        if (v()) {
            return "TRUE";
        }
        return "FALSE";
    }

    public boolean v() {
        if (this.f49730a != 0) {
            return true;
        }
        return false;
    }
}
